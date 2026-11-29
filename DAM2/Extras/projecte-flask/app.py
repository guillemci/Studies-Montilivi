from flask import Flask, request, jsonify

app = Flask(__name__)

@app.route('/')
def hello():
    return "Hello, World!"

@app.get("/example")
def example():
    return "This is an example route!"

@app.post("/submit")
def submit():
    return "EPAAA! AQUI!!!"

@app.get("/elnom")
def elnom():
    return "hola!"

class Llista:
    llista = []


@app.post("/enviarALlista")
def enviarALlista():
    if "valor" not in request.form:
        return "Falta el paràmetre valor", 400

    valor = request.form.get("valor")
    Llista.llista.append(valor)

    return "Valor afegit correctament", 201

@app.get("/veureLlista")
def veureLlista():
    return Llista.llista

if __name__ == '__main__':
    app.run(debug=True)