from dataclasses import dataclass
from datetime import date
 
 
@dataclass
class Autor:
    nom: str
    cognom: str | None = None
    dataNaixement: date | None = None
    dataDefuncio: date | None = None
    nacionalitat: str | None = None
    biografia: str | None = None
    idAutor: int | None = None
 
    @staticmethod
    def row_a_objecte(row: dict) -> "Autor":
        return Autor(
            idAutor=row["idAutor"],
            nom=row["nom"],
            cognom=row["cognom"],
            dataNaixement=row["dataNaixement"],
            dataDefuncio=row["dataDefuncio"],
            nacionalitat=row["nacionalitat"],
            biografia=row["biografia"],
        )
 
 