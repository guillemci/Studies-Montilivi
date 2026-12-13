from abc import ABC, abstractmethod
from ..model.puja import Puja
 
 
class Idao_db_puja(ABC):
 
    @abstractmethod
    def insert_puja(self, puja: Puja) -> int:
        pass

     
    @abstractmethod
    def get_puja_by_id(self, item_id: int) -> Puja | None:
        pass