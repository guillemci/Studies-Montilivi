import datetime
import copy
from .negoci_general import negoci_general

import mysql.connector
from mysql.connector.connection import MySQLConnection

from ..model.peca import Peca
from ..model.enum_tipus_moviment import TipusMoviment
from ..model.puja import Puja, EstatPuja
from ..model.usuari_museu import UsuariMuseu


class negoci_usuari(negoci_general):

    def __init__(self, db_connection: MySQLConnection):
        super().__init__(db_connection)

    def participar(Puja):
        pass
        

