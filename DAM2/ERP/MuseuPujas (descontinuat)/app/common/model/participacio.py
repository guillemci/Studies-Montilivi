from dataclasses import dataclass
from datetime import datetime
from decimal import Decimal
 
 
@dataclass
class Participacio:
    idUsuari: int
    idPuja: int
    data: datetime
    importPujat: Decimal
 
    @staticmethod
    def row_a_objecte(row: dict) -> "Participacio":
        return Participacio(
            idUsuari=row["idUsuari"],
            idPuja=row["idPuja"],
            data=row["data"],
            importPujat=row["importPujat"],
        )
 