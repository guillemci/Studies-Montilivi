
let mostrarFiltre = false;
let productes = [];

const botoFiltre = document.getElementById("menuFiltre");

botoFiltre.onclick = ev => {
    mostrarFiltre = !mostrarFiltre;

    let boto = ev.target;
    boto.textContent = "Mostrar filtre";

    if (mostrarFiltre) {
        boto.textContent = "Amagar filtre";
    }

    pintarControlsFiltre();
};

fetch('https://dummyjson.com/products')
    .then(res => res.json())
    .then(object => {
        console.log(object);
        productes = object.products;
        pintarTaulaProductes(productes);
    });


function pintarControlsFiltre() {
    let html = "";

    if (mostrarFiltre) {
        html = `
            <div>
                <label>Títol</label>
                <input type="text" id="textitol">
            </div>

            <div>
                <label>Descompte</label>
                <input type="number" id="textdescompte">
            </div>

            <div>
                <button id="btnMostrarFiltre">Aplicar filtre</button>
            </div>
        `;
    }

    document.getElementById("divFiltres").innerHTML = html;

    if (mostrarFiltre) {
        const boto = document.getElementById("btnMostrarFiltre");
        boto.onclick = () => mostrarResultats(productes);
    }
}


/**
 * @typedef {Object} Producte
 * @property {number} id
 * @property {string} title
 * @property {number} discountPercentage
 * @property {number} price
 */


/**
 * @param {Array} productes
 */
function pintarTaulaProductes(productes) {

    let html = `
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Títol</th>
                <th>% Descompte</th>
            </tr>
    `;

    productes.forEach(e =>
        html += `
            <tr>
                <td>${e.id}</td>
                <td>${e.title}</td>
                <td>${e.discountPercentage}</td>
            </tr>
        `
    );

    html += "</table>";
    document.getElementById("contenidor").innerHTML = html;
}

/**
 * @param {Array} productes
 */
function filtrar(productes) {
    const titol = document.getElementById("textitol");
    const descompte = document.getElementById("textdescompte");

    return productes.filter(e =>
        e.title.toLowerCase().includes(titol.value.toLowerCase())
        &&
        e.discountPercentage >= Number(descompte.value)
    );
}


/**
 * @param {Array} productes
 */
function mostrarResultats(productes) {
    let nousProductes = filtrar(productes);
    pintarTaulaProductes(nousProductes);
}