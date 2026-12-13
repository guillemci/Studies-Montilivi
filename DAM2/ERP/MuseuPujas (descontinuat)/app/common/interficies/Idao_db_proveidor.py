from abc import ABC, abstractmethod
from ..model.proveidor import Proveidor
 
 
class Idao_db_proveidor(ABC):
 
    @abstractmethod
    def insert_proveidor(self, proveidor: Proveidor) -> int:
        pass
 