from flask import Flask, request
import json
import random

app = Flask(__name__)

class Persona:
    def __init__(this,nom: str, cognom: str, edat: int):
        this.nom = nom
        this.cognom = cognom
        this.edat = edat

class GrupClasse:
    def __init__(this, 
                 id: int, 
                 delegat: Persona, 
                 professor: Persona, 
                 alumnes: list[Persona],
                 n_aula: str
                 ):
        this.id = id
        this.delegat = delegat
        this.professor = professor
        this.alumnes = alumnes
        this.n_aula = n_aula

noms = ["Marc", "Júlia", "Pau", "Anna", "Pol", "Laia", "Arnau", "Marta"]
cognoms = ["Garcia", "Martínez", "Soler", "Puig", "Ferrer", "Roca", "Vidal"]

def genera_persones(quantitat: int) -> list[Persona]:
    persones = []

    for _ in range(quantitat):
        persona = Persona(
            random.choice(noms),
            random.choice(cognoms),
            random.randint(16, 60)
        )

        persones.append(persona)

    return persones

def genera_grup_classes(quantitat: int) -> list[GrupClasse]:
    grups = []

    for i in range(quantitat):
        id = i + 1
        delegat = genera_persones(1)[0]
        professor = genera_persones(1)[0]
        alumnes = genera_persones(random.randint(5, 20))
        n_aula = f"Aula {i + 1}"

        grup = GrupClasse(id, delegat, professor, alumnes, n_aula)
        grups.append(grup)

    return grups

institut = genera_grup_classes(5)

@app.route("/classe", methods=["GET"])
def classe():
    id = request.args.get("id")

    if (id is None) or (not id.isdigit()):
        return "Paràmetre 'id' invàlid", 400

    return json.dumps([g for g in institut if g.id == int(id)] ,default=lambda obj: obj.__dict__, ensure_ascii=False)

@app.route("/classes", methods=["GET"])
def classes():
    retornar = []
    for grup in institut:
        retornar.append({ "grup": grup, "nombre_alumnes": len(grup.alumnes) })

    return json.dumps(retornar, default=lambda obj: obj.__dict__, ensure_ascii=False)

@app.route("/alumnes/", methods=["GET"])
def alumne():
    id = request.args.get("classe")

    if (id is None) or (not id.isdigit()):
        return "Paràmetre 'classe' invàlid", 400

    grup = next((g for g in institut if g.id == int(id)), None)

    return json.dumps(grup.alumnes, default=lambda obj: obj.__dict__, ensure_ascii=False)

@app.route("/classe/<int:id>/delegat")
def modificar_delegat(id: int):
    classe = classe(id)

    



if __name__ == "__main__":
    print(app.url_map)
    app.run(debug=True)
    