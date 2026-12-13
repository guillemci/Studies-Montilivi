from dataclasses import dataclass
from datetime import datetime
 
from .enum_tipus_moviment import TipusMoviment
 
 
@dataclass
class Moviment:
    data: datetime
    tipus: TipusMoviment
    observacions: str | None
    idPeca: int
    idConjunt: int
    idUsuari: int | None
    idMoviment: int | None = None
 
    @classmethod
    def row_a_objecte(cls, row: dict) -> "Moviment":
        return cls(
            idMoviment=row["idMoviment"],
            data=row["data"],
            tipus=TipusMoviment(row["tipus"]),
            observacions=row["observacions"],
            idPeca=row["idPeca"],
            idConjunt=row["idConjunt"],
            idUsuari=row["idUsuari"]
        )