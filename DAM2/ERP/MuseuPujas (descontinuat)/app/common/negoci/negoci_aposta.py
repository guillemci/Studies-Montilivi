from ..dao_db.dao_db_autor import Dao_db_autor
from ..dao_db.dao_db_conjunt_moviment import Dao_db_conjunt_moviment
from ..dao_db.dao_db_moviment import Dao_db_moviment
from ..dao_db.dao_db_participacio import Dao_db_participacio
from ..dao_db.dao_db_peca import Dao_db_inventari
from ..dao_db.dao_db_proveidor import Dao_db_proveidor
from ..dao_db.dao_db_puja import Dao_db_puja
from ..dao_db.dao_db_usuari_museu import Dao_db_usuari_museu
import mysql.connector
from mysql.connector.connection import MySQLConnection
from ..model.peca import Peca
from ..model.usuari_museu import UsuariMuseu
from ..model.enum_tipus_moviment import TipusMoviment
from ..model.DTOs.pecaDetall import PecaDetall



class NegociAposta:
    
    def __init__(self, db_connection: MySQLConnection):
        self.db_connection = db_connection

        self.dao_db_autor = Dao_db_autor(db_connection)
        self.dao_db_conjunt_moviment = Dao_db_conjunt_moviment(db_connection)
        self.dao_db_moviment = Dao_db_moviment(db_connection)
        self.dao_db_participacio = Dao_db_participacio(db_connection)
        self.dao_db_peca = Dao_db_inventari(db_connection)
        self.dao_db_proveidor = Dao_db_proveidor(db_connection)
        self.dao_db_puja = Dao_db_puja(db_connection)
        self.dao_db_usuari_museu = Dao_db_usuari_museu(db_connection)

    def assignarGuanyador():
        