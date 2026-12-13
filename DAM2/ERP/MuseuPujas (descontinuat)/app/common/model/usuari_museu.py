from dataclasses import dataclass
 
 
@dataclass
class UsuariMuseu:
    nom: str
    cognom: str
    correuElectronic: str
    password: str
    telefon: str
    localitzacio: str
    web: str
    idUsuari: int | None = None
 
    @staticmethod
    def row_a_objecte(row: dict) -> "UsuariMuseu":
        return UsuariMuseu(
            idUsuari=row["idUsuari"],
            nom=row["nom"],
            cognom=row["cognom"],
            correuElectronic=row["correuElectronic"],
            password=row["password"],
            telefon=row["telefon"],
            localitzacio=row["localitzacio"],
            web=row["web"],
        )
 