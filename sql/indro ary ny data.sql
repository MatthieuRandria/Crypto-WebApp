create database crypto;
CREATE TABLE crypto(
                       id SERIAL primary key ,
                       nom VARCHAR(255)  NOT NULL,
                       dt_creation TIMESTAMP NOT NULL
);

CREATE TABLE crypto_favoris (
    id serial primary key,
    idUser int,
    idCrypto int,
    dt_ajout timestamp
);

CREATE TABLE achat(
                      id SERIAL primary key ,
                      idUser INTEGER NOT NULL,
                      quantite NUMERIC(15,2)   NOT NULL,
                      dt_achat TIMESTAMP NOT NULL,
                      prix_unitaire NUMERIC(15,2)   NOT NULL,
                      idCrypto INTEGER NOT NULL,
                      FOREIGN KEY(idCrypto) REFERENCES crypto(id)
);

CREATE TABLE crypto_cours(
                             id SERIAL primary key ,
                             valeur NUMERIC(15,2)   NOT NULL,
                             dt_modif TIMESTAMP NOT NULL,
                             idCrypto INTEGER NOT NULL,
                             FOREIGN KEY(idCrypto) REFERENCES crypto(id)
);

CREATE TABLE vente(
                      id SERIAL primary key ,
                      idUser INTEGER NOT NULL,
                      quantite NUMERIC(15,2)   NOT NULL,
                      dt_vente TIMESTAMP NOT NULL,
                      prix_unitaire NUMERIC(15,2)   NOT NULL,
                      idCrypto INTEGER NOT NULL,
                      FOREIGN KEY(idCrypto) REFERENCES crypto(id)
);

CREATE TABLE fond (
    id serial primary key,
    idUser integer,
    isEntrer boolean,
    isValide boolean,
    valeur decimal(10,2),
    dt_ajout timestamp
);

CREATE TABLE stock_crypto (
    id serial primary key,
    idUser integer,
    idCrypto integer,
    isEntrer boolean,
    valeur decimal(10,2),
    dt_ajout timestamp
);

CREATE TABLE info_utilisateur (
    id serial primary key,
    idUser integer,
    pdp varchar(255),
    nom varchar(255),
    email varchar(255),
    mdp varchar(255),
    dt_ajout timestamp
);

CREATE TABLE admin (
    id serial primary key,
    nom varchar(255),
    email varchar(255),
    mdp varchar(255)
);

CREATE TABLE operation (
    id serial primary key,
    entityType varchar(255),
    table_id int,
    action varchar(255),
    data text,
    isProcessed boolean
);

create table commission (
    id serial primary key ,
    isVente boolean,
    pourcentage decimal(10,2),
    dt_ajout timestamp
);

insert into admin (nom, email, mdp) values ('jose','jose@gmail.com','1234');
insert into info_utilisateur (idUser, pdp, nom, email, dt_ajout) values (2,'','diva','divaralychristian@gmail.com','2025-01-28');
insert into crypto (nom, dt_creation) values ('Bitcoins','2025-01-01');
insert into crypto (nom, dt_creation) values ('Volta','2025-01-01');


-- ////alea 3
CREATE OR REPLACE VIEW portefeuille_utilisateur AS
SELECT
    u.idUser,
    COALESCE(SUM(a.quantite * a.prix_unitaire), 0) AS total_achat,
    COALESCE(SUM(v.quantite * v.prix_unitaire), 0) AS total_vente,
    COALESCE(SUM(a.quantite * a.prix_unitaire), 0) - COALESCE(SUM(v.quantite * v.prix_unitaire), 0)  AS valeur_portefeuille_argent,
    COALESCE(SUM(a.quantite), 0) - COALESCE(SUM(v.quantite), 0) AS valeur_portefeuille_crypto
FROM
    (SELECT DISTINCT idUser FROM achat
     UNION
     SELECT DISTINCT idUser FROM vente) u
        LEFT JOIN achat a ON u.idUser = a.idUser
        LEFT JOIN vente v ON u.idUser = v.idUser
GROUP BY
    u.idUser;
--