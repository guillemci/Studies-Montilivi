-- ============================================================
--  Base de dades del museu (MySQL 8 / MariaDB)
--  Passat del diagrama E-R al model relacional
--  Convenció: un "?" al diagrama = columna que accepta NULL
-- ============================================================

DROP DATABASE IF EXISTS museu;
CREATE DATABASE museu CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE museu;

-- ------------------------------------------------------------
-- Entitats sense claus foranes
-- ------------------------------------------------------------

CREATE TABLE Proveidor (
    idProveidor        INT AUTO_INCREMENT PRIMARY KEY,
    nom                VARCHAR(100) NOT NULL,
    ubicacioProveidor  VARCHAR(150) NOT NULL,
    telefon            VARCHAR(20)  NOT NULL
) ENGINE=InnoDB;

CREATE TABLE Autor (
    idAutor         INT AUTO_INCREMENT PRIMARY KEY,
    nom             VARCHAR(100) NOT NULL,
    cognom          VARCHAR(100) NULL,
    dataNaixement   DATE         NULL,
    dataDefuncio    DATE         NULL,
    nacionalitat    VARCHAR(60)  NULL,
    biografia       TEXT         NULL,
    CONSTRAINT ck_autor_dates
        CHECK (dataDefuncio IS NULL OR dataNaixement IS NULL OR dataDefuncio >= dataNaixement)
) ENGINE=InnoDB;

CREATE TABLE Puja (
    idPuja       INT AUTO_INCREMENT PRIMARY KEY,
    dataInici    DATETIME      NOT NULL,
    dataFi       DATETIME      NOT NULL,
    preuSortida  DECIMAL(10,2) NOT NULL,
    estat        ENUM('programada',   -- creada, encara no ha començat
                      'oberta',       -- admet ofertes
                      'tancada',      -- ha passat dataFi, pendent d'adjudicar
                      'adjudicada',   -- amb guanyador
                      'deserta',      -- tancada sense cap oferta
                      'cancelada')
                 NOT NULL DEFAULT 'programada',
    CONSTRAINT ck_puja_dates  CHECK (dataFi > dataInici),
    CONSTRAINT ck_puja_preu   CHECK (preuSortida >= 0)
) ENGINE=InnoDB;

CREATE TABLE ConjuntMoviment (
    idConjunt  INT AUTO_INCREMENT PRIMARY KEY
) ENGINE=InnoDB;

CREATE TABLE UsuariMuseu (
    idUsuari         INT AUTO_INCREMENT PRIMARY KEY,
    nom              VARCHAR(100) NOT NULL,
    cognom           VARCHAR(100) NOT NULL,
    correuElectronic VARCHAR(150) NOT NULL UNIQUE,
    password         VARCHAR(255) NOT NULL,   -- guardar-hi el HASH, mai la contrasenya en text pla
    telefon          VARCHAR(20)  NOT NULL,
    localitzacio     VARCHAR(150) NOT NULL,
    web              VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- Entitats amb claus foranes
-- ------------------------------------------------------------

-- Nom de taula sense accent (Peca) per evitar problemes d'encoding
CREATE TABLE Peca (
    idPeca          INT AUTO_INCREMENT PRIMARY KEY,
    nom             VARCHAR(150)  NOT NULL,
    descripcio      TEXT          NULL,
    localitzacio    VARCHAR(150)  NOT NULL,
    origen          VARCHAR(150)  NULL,
    tipus           ENUM('joya','ceramica','eines','planta','fossil','pintura','reliquea')
                    NOT NULL,
    preuEstandard   DECIMAL(10,2) NOT NULL,
    dadesTecniques  TEXT          NULL,

    -- "disposa de" (1:n): tota peça té proveïdor
    idProveidor     INT NOT NULL,
    -- "te" (n:0..1): l'autor pot ser desconegut
    idAutor         INT NULL,
    -- "esta en" (n:0..1): la peça pot no estar en cap puja
    idPuja          INT NULL,

    CONSTRAINT ck_peca_preu CHECK (preuEstandard >= 0),
    CONSTRAINT fk_peca_proveidor FOREIGN KEY (idProveidor) REFERENCES Proveidor(idProveidor),
    CONSTRAINT fk_peca_autor     FOREIGN KEY (idAutor)     REFERENCES Autor(idAutor)
                                 ON DELETE SET NULL,
    CONSTRAINT fk_peca_puja      FOREIGN KEY (idPuja)      REFERENCES Puja(idPuja)
                                 ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE Moviment (
    idMoviment   INT AUTO_INCREMENT PRIMARY KEY,
    data         DATETIME NOT NULL,
    tipus        ENUM('entrada',     -- ingrés de la peça al museu (compra, donació)
                      'sortida',     -- sortida definitiva (venda, adjudicació)
                      'trasllat',    -- canvi d'ubicació interna
                      'devolucio',   -- retorn al proveïdor o d'un préstec
                      'ajust',       -- correcció d'inventari
                      'baixa')       -- retirada per pèrdua, deteriorament, etc.
                 NOT NULL,
    observacions TEXT NULL,

    -- "gestiona" (1:n)
    idPeca       INT NOT NULL,
    -- "forma part" (1:n)
    idConjunt    INT NOT NULL,
    -- "inclou" (0..1 usuari per moviment)
    idUsuari     INT NULL,

    CONSTRAINT fk_moviment_peca     FOREIGN KEY (idPeca)    REFERENCES Peca(idPeca),
    CONSTRAINT fk_moviment_conjunt  FOREIGN KEY (idConjunt) REFERENCES ConjuntMoviment(idConjunt),
    CONSTRAINT fk_moviment_usuari   FOREIGN KEY (idUsuari)  REFERENCES UsuariMuseu(idUsuari)
                                    ON DELETE SET NULL
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- Taula que surt de la relació n:m "participa"
-- ------------------------------------------------------------

CREATE TABLE Participacio (
    idUsuari     INT           NOT NULL,
    idPuja       INT           NOT NULL,
    data         DATETIME      NOT NULL,
    importPujat  DECIMAL(10,2) NOT NULL,

    PRIMARY KEY (idUsuari, idPuja, data),
    CONSTRAINT ck_participacio_import CHECK (importPujat > 0),
    CONSTRAINT fk_participacio_usuari FOREIGN KEY (idUsuari) REFERENCES UsuariMuseu(idUsuari),
    CONSTRAINT fk_participacio_puja   FOREIGN KEY (idPuja)   REFERENCES Puja(idPuja)
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- Consulta de exemple: guanyador d'una puja (calculat, no guardat)
-- ------------------------------------------------------------
-- SELECT idUsuari, importPujat
-- FROM Participacio
-- WHERE idPuja = 1
-- ORDER BY importPujat DESC, data ASC
-- LIMIT 1;
