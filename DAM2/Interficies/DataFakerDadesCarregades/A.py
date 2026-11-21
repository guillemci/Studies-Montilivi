import os
from pathlib import Path
from lxml import etree

# Configuració
CARPETA_ORIGEN = Path(r"recursos/icones")
CARPETA_DESTI = Path(r"app/src/main/res/drawable")

def convertir_svg(svg_path: Path, xml_path: Path):
    arbre = etree.parse(str(svg_path))
    arrel = arbre.getroot()

    # Dimensions del SVG
    viewbox = arrel.get("viewBox", "0 0 24 24").split()

    if len(viewbox) != 4:
        raise ValueError("ViewBox no vàlid")

    amplada = float(viewbox[2])
    alcada = float(viewbox[3])

    # Vector Drawable
    vector = etree.Element(
        "vector",
        nsmap={"android": "http://schemas.android.com/apk/res/android"},
        attrib={
            "{http://schemas.android.com/apk/res/android}width": "24dp",
            "{http://schemas.android.com/apk/res/android}height": "24dp",
            "{http://schemas.android.com/apk/res/android}viewportWidth": str(amplada),
            "{http://schemas.android.com/apk/res/android}viewportHeight": str(alcada),
        }
    )

    def processar_element(element):
        nom = etree.QName(element).localname

        # Elements SVG que no es poden convertir directament
        if nom not in ("path", "group"):
            if nom in ("g",):
                for fill in element:
                    processar_element(fill)
            return

        if nom == "group":
            return

        atributs = {}

        d = element.get("d")
        if not d:
            return

        atributs["pathData"] = d

        fill = element.get("fill", arrel.get("fill", "#000000"))
        stroke = element.get("stroke", arrel.get("stroke"))

        if fill == "currentColor":
            fill = "?attr/colorControlNormal"

        if stroke == "currentColor":
            stroke = "?attr/colorControlNormal"

        if fill == "none":
            atributs["fillColor"] = "#00000000"
        elif fill:
            atributs["fillColor"] = fill

        if stroke:
            atributs["strokeColor"] = stroke
            atributs["strokeWidth"] = element.get("stroke-width", "1")

        for clau, valor in atributs.items():
            vector.set(
                f"{{http://schemas.android.com/apk/res/android}}{clau}",
                valor
            )

    for element in arrel:
        processar_element(element)

    # Guardar XML
    xml_path.parent.mkdir(parents=True, exist_ok=True)

    contingut = etree.tostring(
        vector,
        pretty_print=True,
        xml_declaration=True,
        encoding="UTF-8"
    )

    xml_path.write_bytes(contingut)


def main():
    if not CARPETA_ORIGEN.exists():
        print(f"No existeix la carpeta: {CARPETA_ORIGEN}")
        return

    total = 0
    errors = 0

    for svg in CARPETA_ORIGEN.rglob("*.svg"):
        # Android no permet subcarpetes dins drawable.
        # Per evitar conflictes, incorporem la ruta al nom.
        ruta_relativa = svg.relative_to(CARPETA_ORIGEN)
        nom = "_".join(ruta_relativa.with_suffix("").parts).lower()

        xml = CARPETA_DESTI / f"{nom}.xml"

        try:
            convertir_svg(svg, xml)
            print(f"[OK] {svg} -> {xml}")
            total += 1

        except Exception as error:
            print(f"[ERROR] {svg}: {error}")
            errors += 1

    print("\nConversió finalitzada.")
    print(f"Fitxers convertits: {total}")
    print(f"Errors: {errors}")
    print(f"Destinació: {CARPETA_DESTI.resolve()}")


if __name__ == "__main__":
    main()