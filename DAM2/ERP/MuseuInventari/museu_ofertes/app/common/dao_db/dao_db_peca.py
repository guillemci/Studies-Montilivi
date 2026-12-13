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
            FROM Peca
            WHERE activa = TRUE
        """

        self.sql_get_inventari_by_id = """
            SELECT *
            FROM Peca
            WHERE idPeca = %s
        """

        self.sql_update_peca = """
            UPDATE Peca SET
                nom = %s,
                descripcio = %s,
                localitzacio = %s,
                origen = %s,
                tipus = %s,
                preuEstandard = %s,
                dadesTecniques = %s,
                idProveidor = %s,
                idAutor = %s,
                idUsuariComprador = %s
            WHERE idPeca = %s
        """

        # Baixa lògica: la peça no s'esborra perquè els seus moviments
        # (historial) continuen referenciant-la.
        self.sql_baixa_peca = """
            UPDATE Peca
            SET activa = FALSE
            WHERE idPeca = %s
            AND activa = TRUE
        """

        self.sql_insert_peca = """
            INSERT INTO Peca (
                nom,
                descripcio,
                localitzacio,
                origen,
                tipus,
                preuEstandard,
                dadesTecniques,
                idProveidor,
                idAutor,
                idUsuariComprador
            ) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
        """

        self.sql_aconseguir_peces_usuari = """
            SELECT *
            FROM Peca
            WHERE idUsuariComprador = %s
            AND activa = TRUE
        """

        self.sql_aconseguir_peces_museu = """
            SELECT *
            FROM Peca
            WHERE idUsuariComprador IS NULL
            AND activa = TRUE
        """

        # Els alies eviten que nom (Peca/Proveidor/Autor) es sobreescrigui
        # al diccionari de la fila.
        self.sql_veure_totes_les_peces_detall = """
            SELECT p.*,
                   pr.nom AS proveidor_nom,
                   pr.ubicacioProveidor,
                   pr.telefon,
                   a.nom AS autor_nom,
                   a.cognom,
                   a.dataNaixement,
                   a.dataDefuncio,
                   a.nacionalitat,
                   a.biografia
            FROM Peca p
            JOIN Proveidor pr ON pr.idProveidor = p.idProveidor
            LEFT JOIN Autor a ON a.idAutor = p.idAutor
            WHERE p.activa = TRUE
        """

        self.sql_mirar_si_peca_es_de_algu = """
            SELECT 1 AS es_de_algu
            FROM Peca
            WHERE idPeca = %s
            AND idUsuariComprador IS NOT NULL
        """

    def mirar_si_peca_es_de_algu(self, peca: Peca) -> bool:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_mirar_si_peca_es_de_algu, (peca.idPeca,))
                resultat = cursor.fetchone()

                return resultat is not None

        except mysql.connector.Error:
            print("Error en comprovar si la peça pertany a algú")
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
                        updated_item.idUsuariComprador,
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
                    self.sql_baixa_peca,
                    (item_id,)
                )

                resultat = cursor.rowcount > 0

            return resultat

        except mysql.connector.Error:
            print(f"Error en donar de baixa la peça amb ID {item_id}")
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
                        peca.idUsuariComprador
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

                    proveidor: Proveidor = Proveidor(
                        idProveidor=row["idProveidor"],
                        nom=row["proveidor_nom"],
                        ubicacioProveidor=row["ubicacioProveidor"],
                        telefon=row["telefon"],
                    )

                    autor: Autor | None = None
                    if row["idAutor"] is not None:
                        autor = Autor(
                            idAutor=row["idAutor"],
                            nom=row["autor_nom"],
                            cognom=row["cognom"],
                            dataNaixement=row["dataNaixement"],
                            dataDefuncio=row["dataDefuncio"],
                            nacionalitat=row["nacionalitat"],
                            biografia=row["biografia"],
                        )

                    peces.append(PecaDetall(peca, proveidor, autor))

            return peces

        except mysql.connector.Error:
            print("Error en obtenir la vista de peces")
            raise
