import mysql.connector
 
from ..interficies.Idao_db_autor import Idao_db_autor
from ..model.autor import Autor
 
 
class Dao_db_autor(Idao_db_autor):
 
    def __init__(self, db_connection):
        self.db_connection = db_connection
 
        self.sql_insert_autor = """
            INSERT INTO Autor (
                nom,
                cognom,
                dataNaixement,
                dataDefuncio,
                nacionalitat,
                biografia
            ) VALUES (%s, %s, %s, %s, %s, %s)
        """
 
    def insert_autor(self, autor: Autor) -> int:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_insert_autor,
                    (
                        autor.nom,
                        autor.cognom,
                        autor.dataNaixement,
                        autor.dataDefuncio,
                        autor.nacionalitat,
                        autor.biografia
                    )
                )
 
                idAutor = cursor.lastrowid
 
            self.db_connection.commit()
 
            return idAutor
 
        except mysql.connector.Error:
            self.db_connection.rollback()
            print("Error en inserir l'autor")
            raise
 