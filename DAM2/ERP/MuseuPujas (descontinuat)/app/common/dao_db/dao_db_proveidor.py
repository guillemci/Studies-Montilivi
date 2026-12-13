import mysql.connector
 
from ..interficies.Idao_db_proveidor import Idao_db_proveidor
from ..model.proveidor import Proveidor
 
 
class Dao_db_proveidor(Idao_db_proveidor):
 
    def __init__(self, db_connection):
        self.db_connection = db_connection
 
        self.sql_insert_proveidor = """
            INSERT INTO Proveidor (
                nom,
                ubicacioProveidor,
                telefon
            ) VALUES (%s, %s, %s)
        """
 
    def insert_proveidor(self, proveidor: Proveidor) -> int:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_insert_proveidor,
                    (
                        proveidor.nom,
                        proveidor.ubicacioProveidor,
                        proveidor.telefon
                    )
                )
 
                idProveidor = cursor.lastrowid
 
            self.db_connection.commit()
 
            return idProveidor
 
        except mysql.connector.Error:
            self.db_connection.rollback()
            print("Error en inserir el proveïdor")
            raise