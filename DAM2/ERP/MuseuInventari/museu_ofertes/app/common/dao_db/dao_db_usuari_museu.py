import mysql.connector
 
from ..interficies.Idao_db_usuari_museu import Idao_db_usuari_museu
from ..model.usuari_museu import UsuariMuseu
 
 
class Dao_db_usuari_museu(Idao_db_usuari_museu):
 
    def __init__(self, db_connection):
        self.db_connection = db_connection
 
        self.sql_insert_usuari_museu = """
            INSERT INTO UsuariMuseu (
                nom,
                cognom,
                correuElectronic,
                password,
                telefon,
                localitzacio,
                web
            ) VALUES (%s, %s, %s, %s, %s, %s, %s)
        """

        self.sql_get_usuari_museu_by_nom_password = """
            SELECT *
            FROM UsuariMuseu
            WHERE nom = %s
              AND password = %s
        """
 
    def insert_usuari_museu(self, usuari: UsuariMuseu) -> int:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_insert_usuari_museu,
                    (
                        usuari.nom,
                        usuari.cognom,
                        usuari.correuElectronic,
                        usuari.password,
                        usuari.telefon,
                        usuari.localitzacio,
                        usuari.web
                    )
                )
 
                idUsuari = cursor.lastrowid
 
            self.db_connection.commit()
 
            return idUsuari
 
        except mysql.connector.Error:
            self.db_connection.rollback()
            print("Error en inserir l'usuari")
            raise

    def get_usuari_museu_by_nom_password(
        self, nom: str, password: str
    ) -> UsuariMuseu | None:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(
                    self.sql_get_usuari_museu_by_nom_password,
                    (nom, password)
                )
 
                resultat = cursor.fetchone()
 
                if resultat is not None:
                    return UsuariMuseu.row_a_objecte(resultat)
 
                return None
 
        except mysql.connector.Error:
            print(f"Error en obtenir l'usuari amb nom {nom}")
            raise            