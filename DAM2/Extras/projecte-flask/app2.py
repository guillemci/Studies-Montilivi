from flask import Flask, request
import json

app = Flask(__name__)


# ---------------------------------------------------------------------------
# SESSIÓ 1
# ---------------------------------------------------------------------------

@app.route("/")
def hello():
    return "Guillem"


@app.get("/exemple")
def exemple():
    # example = request.args.get("name")
    # print(example)
    return "EPAAAA!"


@app.post("/exemple")
def exemple_post():
    return "EPAAAA! Aqui!"


# ---------------------------------------------------------------------------
# SESSIÓ 2
# ---------------------------------------------------------------------------

llista = []


@app.route("/elnom")
def elnom():
    valor = request.args.get("nom")
    cognom = request.args.get("cognom")

    if valor:
        return f"Hola {valor} {cognom}!"
    else:
        return "Hola desconegut!"


@app.post("/formulari")
def formulari():
    valor = request.form.get("valor")

    if valor:
        llista.append(valor)
        return "Parametre afegit", 201
    else:
        return "No s'ha afegit cap parametre", 400


@app.get("/llista")
def get_llista():
    return llista


@app.post("/llista")
def post_llista():
    valor_nom = request.form.get("nom")
    valor_cognom = request.form.get("cognom")

    if valor_nom and valor_cognom:
        llista.append(valor_nom + " " + valor_cognom)
        return "Paràmetre afegit", 201
    else:
        return "No s'ha afegit cap paràmetre", 400


# ---------------------------------------------------------------------------
# SESSIÓ 3
# ---------------------------------------------------------------------------

agenda = {
    1: "Guillem",
    2: "Rivas"
}


@app.get("/agenda")
def obtenir_agenda():
    return agenda


@app.get("/posAgenda")
def obtenir_index_agenda():
    index_agenda = request.args.get("posicio", type=int)

    try:
        return agenda[index_agenda]
    except KeyError:
        return "Posició inexistent", 404


def practica_json():
    # Creació de diccionari
    diccionari = {"nom": "Sergio", "edat": 29}
    print(diccionari)
    print(type(diccionari))

    # Transformació a JSON
    str_diccionari = json.dumps(diccionari)
    print(diccionari)
    print(type(str_diccionari))

    print("\n#\n")

    # Transformació de JSON (str) a dict
    torno_dict = json.loads(str_diccionari)
    print(torno_dict)
    print(type(torno_dict))


# ---------------------------------------------------------------------------
# SESSIÓ 4
# ---------------------------------------------------------------------------

class Arbre:
    fulles: int = 0

    def __init__(self, fulles: int):
        self.fulles = fulles


class Bosc:
    nom:str = "La Devesa"
    arbres: list[Arbre] = []

    def __init__(self, nom:str = "Devesa", llista_arbres:list[Arbre] = []):
        self.nom = nom
        self.arbres = llista_arbres
        pass

    def __str__(self):
        return f"Això es un bosc amb {len(self.arbres)} arbres"

    

def objecte_to_json():
    arbre = Arbre(fulles=88)
    str_objecte = json.dumps(arbre.__dict__)

@app.get("/obtenirBosc")
def get_obtenir_bosc():
    return json.dumps(bosc, default=vars)

@app.post
def post_afegir_arbre_bosc():
    value = int(request.form.get("fulles"))

    if value is not None:
        bosc.arbres.append(Bosc(value))
        return "",201
    else:
        return "Error, no has passat cap dada", 400
    


# ---------------------------------------------------------------------------
# EXECUCIÓ
# ---------------------------------------------------------------------------

if __name__ == "__main__":
    # Sessió 3
    practica_json()

    # Sessió 4
    objecte_to_json()

    bosc = Bosc(
        llista_arbres=[
            Arbre(1000),
            Arbre(66)
        ]
    )

    # app.run() bloqueja l'execució, per això va l'últim
    app.run(debug=True)