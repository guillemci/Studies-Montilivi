from abc import ABC, abstractmethod
from ..model.participacio import Participacio
 
 
class Idao_db_participacio(ABC):
 
    @abstractmethod
    def insert_participacio(self, participacio: Participacio) -> bool:
        pass
 