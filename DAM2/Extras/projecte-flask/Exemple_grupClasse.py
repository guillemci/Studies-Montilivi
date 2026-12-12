from flask import Flask, request
import json

'''
Persona:
    - nom:str
    - cognom:str
    - edat: int


Grup_classe:
    - id: int
    - delegat: Persona
    - professor: Persona
    - alumnes: list[Persona]
    - n_aula: str


GET /classe
    -> Obtenir el llistat de classes i el número d'alumnes

GET /classe?id=1
    -> Obtenir la classe amb l'id 1

GET /alumne?classe=1
    -> Obtenir els alumnes d'una classe

PATCH /classe/[ID]/delegat
    -> Posar un delegat a una classe concreta
'''



app = Flask(__name__)

class Persona():
    nom:str = ""
    cognom:str = ""
    edat:int = 0

    def __init__(self, nom:str, cognom:str, edat:int):
        self.nom = nom
        self.cognom = cognom
        self.edat = edat

class Grup_Classe():
    id:int = -1
    delegat:Persona = None
    professor:Persona = None
    alumnes:list[Persona] = []
    n_aula:str = None

    def __init__(self, id:int, alumnes:list[Persona],n_aula:str, delegat:Persona = None, professor:Persona = None):
        self.id = id
        self.delegat = delegat
        self.professor = professor
        self.alumnes = alumnes
        self.n_aula = n_aula

    def to_dict(self) -> dict:
        return {
            "id":self.id,
            "nom_classe":self.n_aula,
            "numero_alumnes":len(self.alumnes)
            }


institut = [
    Grup_Classe(
        id=1,
        alumnes=[
            Persona(
                nom="Sergio",
                cognom="Rovira",
                edat=29
            ),
            Persona(nom="Dani", cognom="Sala", edat=33)
        ],
        n_aula="3.02"
    ), 
    Grup_Classe(
        id=2,
        alumnes=[
            Persona(
                nom="Pep",
                cognom="Martinez",
                edat=59
            )
        ],
        n_aula="3.03",
        delegat=Persona(nom="Carolina", cognom="Smith", edat=23)
    )
]

def cerca_classe(id:int) -> Grup_Classe|None:
    target = None
    index = 0
    while target == None and index < len(institut):
        if id == institut[index].id:
            target = institut[index]
        else:
            index += 1
    return target



@app.get("/classe")
def get_classe():
    id = request.args.get("id")
    if id:
        target = cerca_classe(int(id))
        if not target:
            return "L'element no s'ha trobat", 404
        else:
            return json.dumps(target.to_dict())
    else:
        return json.dumps(institut, default=vars)

@app.get("/classe/<int:id>")
def get_classe_id(id:int):
    target = cerca_classe(id)
    if not target:
        return "L'element no s'ha trobat", 404
    else:
        return json.dumps(target.to_dict())


@app.get("/alumne")
def get_alumne_classe():
    target = request.args.get("classe")
    if target:
        obj_classe = cerca_classe(int(target))
        if obj_classe:
            return json.dumps(obj_classe.alumnes, default=vars)
        else:
            return "La classe indicada no existeix", 404

    else:
        return "No s'ha especificat cap classe", 400

"""@app.patch("/classe/<int:id>/delegat")
def patch_classe_delegat(id:int):
    request_nom = request.form.get("nom")
    request_cognom = request.form.get("cognom")
    request_edat = request.form.get("edat")

    target = cerca_classe(id)

    if target:
        if request_nom and request_cognom and request_edat:
            target.delegat = """

@app.route("/classe/<int:id>/alumne", methods=["POST"])
def afegir_persona(id: int):
    request_nom = request.form.get("nom")
    request_cognom = request.form.get("cognom")
    request_edat = request.form.get("edat")

    grup_Classe = [gc for gc in institut if gc.id == id]
    
    if grup_Classe:
        if request_nom and request_cognom and request_edat:
            grup_Classe.append(Persona(nom="Sergio", cognom="Rovira",edat=29))
            return "OK", 200
        else:
            return "falten parametres", 400
    else:
        return "no es troven parametres", 404



if __name__ == '__main__':
    app.run(debug=True)

