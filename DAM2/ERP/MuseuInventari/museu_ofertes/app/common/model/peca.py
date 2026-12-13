from dataclasses import dataclass
from decimal import Decimal
from ..model.enum_tipus_peca import TipusPeca


@dataclass
class Peca:
    nom: str
    descripcio: str | None
    localitzacio: str
    origen: str | None
    tipus: TipusPeca
    preuEstandard: Decimal
    dadesTecniques: str | None
    idProveidor: int
    idAutor: int | None
    idUsuariComprador: int | None
    activa: bool = True
    idPeca: int | None = None
 
    @classmethod
    def row_a_objecte(cls, row: dict) -> "Peca":
        return cls(
            idPeca=row["idPeca"],
            nom=row["nom"],
            descripcio=row["descripcio"],
            localitzacio=row["localitzacio"],
            origen=row["origen"],
            tipus=TipusPeca(row["tipus"]),
            preuEstandard=row["preuEstandard"],
            dadesTecniques=row["dadesTecniques"],
            idProveidor=row["idProveidor"],
            idAutor=row["idAutor"],
            idUsuariComprador=row["idUsuariComprador"],
            activa=bool(row["activa"])
        )
