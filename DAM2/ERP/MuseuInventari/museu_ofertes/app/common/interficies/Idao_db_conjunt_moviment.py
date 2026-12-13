from abc import ABC, abstractmethod
 
 
class Idao_db_conjunt_moviment(ABC):
 
    @abstractmethod
    def inserir_conjunt(self) -> int:
        pass
