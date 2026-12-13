import mysql.connector
from mysql.connector.connection import MySQLConnection
from ..interficies.Idao_db_inventari import Idao_db_inventari
from ..model.peca import Peca
from ..model.usuari_museu import UsuariMuseu
from ..model.DTOs.pecaDetall import PecaDetall
from ..model.proveidor import Proveidor
from ..model.autor import Autor



class Dao_db_inventari(Idao_db_inventari):

    def __init__(self, db_connection: MySQLConnection):
        self.db_connection = db_connection

        self.sql_get_all_inventari = """
            SELECT *
            FROM peca
        """

        self.sql_get_inventari_by_id = """
            SELECT *
            FROM peca
            WHERE idPeca = %s
        """

        self.sql_update_peca = """
            UPDATE peca SET
                nom = %s,
                descripcio = %s,
                localitzacio = %s,
                origen = %s,
                tipus = %s,
                preuEstandard = %s,
                dadesTecniques = %s,
                idProveidor = %s,
                idAutor = %s,
                idPuja = %s
            WHERE idPeca = %s
        """

        self.sql_delete_peca = """
            DELETE FROM peca
            WHERE idPeca = %s
        """

        self.sql_insert_peca = """
            INSERT INTO peca (
                nom,
                descripcio,
                localitzacio,
                origen,
                tipus,
                preuEstandard,
                dadesTecniques,
                idProveidor,
                idAutor,
                idPuja
            ) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
        """

        self.sql_aconseguir_peces_usuari = """
            select * from peca p join Moviment e 
            on p.idPeca = e.idPeca 
            where e.tipus = "assignacio" and e.idUsuari = %s
        """

        self.sql_aconseguir_peces_museu = """
            select * from peca p join Moviment e
            on p.idPeca = e.idPeca 
            where e.tipus = "assignacio" and e.idUsuari is null
        """

        self.sql_veure_totes_les_peces_detall = """
            select * 
            from peca p 
            join Autor a on p.idAutor = a.idAutor 
            join Proveidor pr on pr.idProveidor = p.idProveidor
        """

        self.sql_mirar_si_peca_es_de_algu = """
            select * from peca p 
            join Moviment e on p.idPeca = e.idPeca 
            where e.tipus = "assignacio" 
            and e.idUsuari is null and e.idPeca = ?
        """

    def mirar_si_peca_es_de_algu(self, peca: Peca) -> bool:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_peca_assignada, (peca.idPeca,))
                resultat = cursor.fetchone()

                return resultat is not None

        except mysql.connector.Error:
            print("Error en comprovar si la peça està assignada")
            raise

    def get_all_inventari(self) -> list[Peca]:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_get_all_inventari)
                resultat = cursor.fetchall()

                return [
                    Peca.row_a_objecte(row)
                    for row in resultat
                ]

        except mysql.connector.Error:
            print("Error en obtenir totes les peces")
            raise

    def get_inventari_by_id(self, item_id: int) -> Peca | None:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(
                    self.sql_get_inventari_by_id,
                    (item_id,)
                )

                resultat = cursor.fetchone()

                if resultat is not None:
                    return Peca.row_a_objecte(resultat)

                return None

        except mysql.connector.Error:
            print(f"Error en obtenir la peça amb ID {item_id}")
            raise

    def update_inventari(self, item_id: int, updated_item: Peca) -> bool:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_update_peca,
                    (
                        updated_item.nom,
                        updated_item.descripcio,
                        updated_item.localitzacio,
                        updated_item.origen,
                        updated_item.tipus.value,
                        updated_item.preuEstandard,
                        updated_item.dadesTecniques,
                        updated_item.idProveidor,
                        updated_item.idAutor,
                        updated_item.idPuja,
                        item_id
                    )
                )

                resultat = cursor.rowcount > 0

            return resultat

        except mysql.connector.Error:
            print(f"Error en actualitzar la peça amb ID {item_id}")
            raise

    def delete_inventari(self, item_id: int) -> bool:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_delete_peca,
                    (item_id,)
                )

                resultat = cursor.rowcount > 0

            return resultat

        except mysql.connector.Error:
            print(f"Error en eliminar la peça amb ID {item_id}")
            raise

    def insert_inventari(self, peca: Peca) -> int:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_insert_peca,
                    (
                        peca.nom,
                        peca.descripcio,
                        peca.localitzacio,
                        peca.origen,
                        peca.tipus.value,
                        peca.preuEstandard,
                        peca.dadesTecniques,
                        peca.idProveidor,
                        peca.idAutor,
                        peca.idPuja
                    )
                )

                idPeca = cursor.lastrowid

            return idPeca

        except mysql.connector.Error:
            print("Error en inserir la peça")
            raise

    def get_peces_usuari(self, usuari_museu: UsuariMuseu) -> list[Peca]:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                if usuari_museu.nom.lower() == "admin":
                    cursor.execute(self.sql_aconseguir_peces_museu)
                else:
                    cursor.execute(self.sql_aconseguir_peces_usuari,(usuari_museu.idUsuari,))

                resultat = cursor.fetchall()
                return [Peca.row_a_objecte(row) for row in resultat]

        except mysql.connector.Error:
            print("Error en llegir les peces de l'usuari")
            raise

    def veure_totes_les_peces_detall(self) -> list[PecaDetall]:
        try:
            peces: list[PecaDetall] = []

            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_veure_totes_les_peces_detall)
                resultat = cursor.fetchall()

                for row in resultat:
                    peca: Peca = Peca.row_a_objecte(row)
                    proveidor: Proveidor = Proveidor.row_a_objecte(row)
                    autor: Autor | None = Autor.row_a_objecte(row)

                    peces.append(PecaDetall(peca, proveidor, autor))

            return peces

        except mysql.connector.Error:
            print("Error en obtenir la vista de peces")
            raise