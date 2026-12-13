from dataclasses import dataclass
from datetime import datetime
from decimal import Decimal
from enum import Enum
 
 
class EstatPuja(Enum):
    PROGRAMADA = "programada"
    OBERTA = "oberta"
    TANCADA = "tancada"
    ADJUDICADA = "adjudicada"
    DESERTA = "deserta"
    CANCELADA = "cancelada"
 
 
@dataclass
class Puja:
    dataInici: datetime
    dataFi: datetime
    preuSortida: Decimal
    estat: EstatPuja = EstatPuja.PROGRAMADA
    idPuja: int | None = None
 
    @staticmethod
    def row_a_objecte(row: dict) -> "Puja":
        return Puja(
            idPuja=row["idPuja"],
            dataInici=row["dataInici"],
            dataFi=row["dataFi"],
            preuSortida=row["preuSortida"],
            estat=EstatPuja(row["estat"]),
        )
 