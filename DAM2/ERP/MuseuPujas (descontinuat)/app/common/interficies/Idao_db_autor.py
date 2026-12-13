from abc import ABC, abstractmethod
from ..model.autor import Autor
 
 
class Idao_db_autor(ABC):
 
    @abstractmethod
    def insert_autor(self, autor: Autor) -> int:
        pass
 