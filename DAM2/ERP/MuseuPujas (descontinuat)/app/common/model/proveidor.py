from dataclasses import dataclass
 
 
@dataclass
class Proveidor:
    nom: str
    ubicacioProveidor: str
    telefon: str
    idProveidor: int | None = None
 
    @staticmethod
    def row_a_objecte(row: dict) -> "Proveidor":
        return Proveidor(
            idProveidor=row["idProveidor"],
            nom=row["nom"],
            ubicacioProveidor=row["ubicacioProveidor"],
            telefon=row["telefon"],
        )
 