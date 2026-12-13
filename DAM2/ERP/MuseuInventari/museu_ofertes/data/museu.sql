DROP DATABASE IF EXISTS museu;

CREATE DATABASE museu
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE museu;


-- Taules principals

CREATE TABLE Proveidor (
    idProveidor INT AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    ubicacioProveidor VARCHAR(150) NOT NULL,
    telefon VARCHAR(20) NOT NULL,

    CONSTRAINT pk_proveidor PRIMARY KEY (idProveidor)
);


CREATE TABLE Autor (
    idAutor INT AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    cognom VARCHAR(100) NULL,
    dataNaixement DATE NULL,
    dataDefuncio DATE NULL,
    nacionalitat VARCHAR(60) NULL,
    biografia TEXT NULL,

    CONSTRAINT pk_autor PRIMARY KEY (idAutor),
    CONSTRAINT ck_autor_dates CHECK (
        dataDefuncio IS NULL
        OR dataNaixement IS NULL
        OR dataDefuncio >= dataNaixement
    )
);


CREATE TABLE UsuariMuseu (
    idUsuari INT AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    cognom VARCHAR(100) NOT NULL,
    correuElectronic VARCHAR(150) NOT NULL,
    password VARCHAR(255) NOT NULL,
    telefon VARCHAR(20) NOT NULL,
    localitzacio VARCHAR(150) NOT NULL,
    web VARCHAR(255) NOT NULL,

    CONSTRAINT pk_usuari_museu PRIMARY KEY (idUsuari),
    CONSTRAINT uq_usuari_correu UNIQUE (correuElectronic)
);


CREATE TABLE ConjuntMoviment (
    idConjunt INT AUTO_INCREMENT,

    CONSTRAINT pk_conjunt_moviment PRIMARY KEY (idConjunt)
);


-- Taules amb claus foranes

-- idUsuariComprador NULL  -> la peça pertany al museu
-- idUsuariComprador = X   -> la peça pertany a l'usuari X
-- activa = FALSE          -> peça donada de baixa (baixa lògica, es conserva l'historial)
CREATE TABLE Peca (
    idPeca INT AUTO_INCREMENT,
    nom VARCHAR(150) NOT NULL,
    descripcio TEXT NULL,
    localitzacio VARCHAR(150) NOT NULL,
    origen VARCHAR(150) NULL,
    tipus ENUM(
        'joia',
        'ceramica',
        'eines',
        'planta',
        'fossil',
        'pintura',
        'reliquia'
    ) NOT NULL,
    preuEstandard DECIMAL(10,2) NOT NULL,
    dadesTecniques TEXT NULL,
    activa BOOLEAN NOT NULL DEFAULT TRUE,

    idProveidor INT NOT NULL,
    idAutor INT NULL,
    idUsuariComprador INT NULL,

    CONSTRAINT pk_peca PRIMARY KEY (idPeca),
    CONSTRAINT ck_peca_preu CHECK (preuEstandard >= 0),

    CONSTRAINT fk_peca_proveidor
        FOREIGN KEY (idProveidor)
        REFERENCES Proveidor(idProveidor),

    CONSTRAINT fk_peca_autor
        FOREIGN KEY (idAutor)
        REFERENCES Autor(idAutor)
        ON DELETE SET NULL,

    CONSTRAINT fk_peca_usuari_comprador
        FOREIGN KEY (idUsuariComprador)
        REFERENCES UsuariMuseu(idUsuari)
        ON DELETE RESTRICT
);


CREATE TABLE Moviment (
    idMoviment INT AUTO_INCREMENT,
    data DATETIME NOT NULL,
    tipus ENUM(
        'creacio',
        'vista',
        'modificacio',
        'eliminar'
    ) NOT NULL,
    observacions TEXT NULL,

    idPeca INT NOT NULL,
    idConjunt INT NOT NULL,

    CONSTRAINT pk_moviment PRIMARY KEY (idMoviment),

    CONSTRAINT fk_moviment_peca
        FOREIGN KEY (idPeca)
        REFERENCES Peca(idPeca),

    CONSTRAINT fk_moviment_conjunt
        FOREIGN KEY (idConjunt)
        REFERENCES ConjuntMoviment(idConjunt)
);

-- Índex per consultar l'historial d'una peça ordenat per data
-- (també cobreix la FK idPeca; MariaDB crea l'índex de idConjunt automàticament)
CREATE INDEX idx_moviment_peca_data ON Moviment (idPeca, data);
