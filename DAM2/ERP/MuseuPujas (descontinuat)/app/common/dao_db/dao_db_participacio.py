import mysql.connector
 
from ..interficies.Idao_db_participacio import Idao_db_participacio
from ..model.participacio import Participacio
 
 
class Dao_db_participacio(Idao_db_participacio):
 
    def __init__(self, db_connection):
        self.db_connection = db_connection
 
        self.sql_insert_participacio = """
            INSERT INTO Participacio (
                idUsuari,
                idPuja,
                data,
                importPujat
            ) VALUES (%s, %s, %s, %s)
        """
 
    def insert_participacio(self, participacio: Participacio) -> bool:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_insert_participacio,
                    (
                        participacio.idUsuari,
                        participacio.idPuja,
                        participacio.data,
                        participacio.importPujat
                    )
                )
 
                resultat = cursor.rowcount > 0
 
            self.db_connection.commit()
 
            return resultat
 
        except mysql.connector.Error:
            self.db_connection.rollback()
            print("Error en inserir la participació")
            raise
 