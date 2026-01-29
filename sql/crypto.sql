create database crypto;
\c crypto;

CREATE TABLE admin (
                       id_admin serial primary key,
                       nom varchar(255),
                       email varchar(255),
                       mdp varchar(255)
);

create table users (
   id_user serial primary key,
   nom varchar(255),
   email varchar(255),
   mdp varchar(255),
   sary text default null
);

CREATE TABLE crypto(
   id_crypto SERIAL,
   nom_crypto VARCHAR(155),
   acronyme VARCHAR (155),
   prix_depart NUMERIC(15,2),
   PRIMARY KEY(id_crypto)
);

CREATE TABLE evolution_crypto( 
   id_evolution_crypto SERIAL,
   id_crypto int references crypto (id_crypto),
   prix NUMERIC(15,2) default 0,
   updated_at TIMESTAMP default CURRENT_TIMESTAMP,
   PRIMARY KEY(id_evolution_crypto)
);

CREATE TABLE fonds(
   id_fonds SERIAL,
   depot NUMERIC(15,2) default 0,
   retrait NUMERIC(15,2) default 0,
   status VARCHAR(50) CHECK(status IN ('oui','non')),
   daty TIMESTAMP default CURRENT_TIMESTAMP,
   id_user int references users (id_user),
   PRIMARY KEY(id_fonds)
);

CREATE TABLE transaction(
   id_transaction SERIAL,
   id_crypto int references crypto (id_crypto) ,
   type_transaction VARCHAR(50) CHECK (type_transaction IN ('achat','vente')),
   quantite NUMERIC(15,2) default 0 ,
   prix_unitaire NUMERIC(15,2)  ,
   daty TIMESTAMP default CURRENT_TIMESTAMP,
   id_user int references users (id_user),
   PRIMARY KEY(id_transaction)
);

CREATE TABLE portefeuille(
                             id_portefeuille serial primary key ,
                             id_crypto int references crypto (id_crypto) ,
                             id_user int references users (id_user),
                             quantite  DOUBLE PRECISION,
                             prix_unitaire NUMERIC(15,2),
                             PRIMARY KEY(id_crypto, id_user),
                             FOREIGN KEY(id_crypto) REFERENCES crypto(id_crypto)
);

alter table portefeuille add column id_portefeuille serial;

create table commission (
    id_commission serial primary key,
    type VARCHAR(50) CHECK (type IN ('achat','vente')),
    valeur decimal
);

-- create table sary (
--    id_sary serial primary key,
--    id_user int references users (id_user),
--    image text default null,
--    daty timestamp
-- );

create table favoris (
   id_favoris serial primary key,
   id_user int references users (id_user),
   id_crypto int references crypto (id_crypto),
   daty timestamp
);

create table operation(
    id_operation serial primary key ,
    table_type varchar(255),
    table_id int,
    action varchar(255),
    data text,
    isProcessed boolean
);

delete from evolution_crypto;
delete from operation;
delete from fonds;
delete from transaction;
delete from portefeuille;
ALTER SEQUENCE evolution_crypto_id_evolution_crypto_seq RESTART WITH 1;
ALTER SEQUENCE operation_id_operation_seq RESTART WITH 1;
ALTER SEQUENCE fonds_id_fonds_seq RESTART WITH 1;
ALTER SEQUENCE transaction_id_transaction_seq RESTART WITH 1;
ALTER SEQUENCE portefeuille_id_portefeuille_seq RESTART WITH 1;



-- vue
create or replace view v_portefeuille as (
    select p.id_crypto,
    c.nom_crypto, c.acronyme,
    p.id_user, u.nom, u.email,
    p.quantite , p.prix_unitaire,
    p.quantite * p.prix_unitaire as montant_total
    from portefeuille p
    join crypto c on p.id_crypto = c.id_crypto
    join users u on p.id_user=u.id_user
);

create or replace view v_evolution_crypto as (
                                             select ec.id_evolution_crypto,
                                                    ec.id_crypto, c.nom_crypto, c.acronyme,
                                                    ec.prix, ec.updated_at
                                             from evolution_crypto ec
                                                      join crypto c on ec.id_crypto = c.id_crypto
                                                 );

create or replace view v_fonds as (
    select f.id_user, u.nom, u.email,
    sum(f.depot)-sum(f.retrait) as montant_total
    from fonds f
    join users u on f.id_user=u.id_user
    where status='oui'
    group by f.id_user, u.nom, u.email
);

create or replace view v_transaction as (
                                        select t.id_user, u.nom, u.email,
                                               t.id_crypto, c.nom_crypto, c.acronyme,
                                               t.type_transaction,
                                               t.quantite,
                                               t.prix_unitaire,
                                               t.quantite * t.prix_unitaire as montant_total,
                                               t.daty
                                        from transaction t
                                                 join users u on t.id_user=u.id_user
                                                 join crypto c on t.id_crypto = c.id_crypto
                                            );

create or replace view v_commission_achat as (
    select valeur
        from commission
        where type='achat'
        order by id_commission desc
        limit 1
                                             );

create or replace view v_commission_vente as (
                                             select valeur
                                             from commission
                                             where type='vente'
                                             order by id_commission desc
                                             limit 1
                                             );

create or replace view v_analyse_achat as (
                    select id_crypto, nom_crypto,
                    type_transaction, montant_total,
                    (select valeur/100 from v_commission_achat) * montant_total as commission,
                    daty from v_transaction where type_transaction='achat'
                                             );

create or replace view v_analyse_vente as (
                select id_crypto, nom_crypto,
                type_transaction, montant_total,
                (select valeur/100 from v_commission_vente) * montant_total as commission,
                daty from v_transaction where type_transaction='vente'
                );

# crypto de depart
INSERT INTO crypto (nom_crypto, acronyme, prix_depart) VALUES
   ('Bitcoin', 'BTC', 45000.00),
   ('Ethereum', 'ETH', 3200.50),
   ('Ripple', 'XRP', 0.75),
   ('Litecoin', 'LTC', 150.25),
   ('Cardano', 'ADA', 1.35),
   ('Polkadot', 'DOT', 25.40),
   ('Binance Coin', 'BNB', 400.80),
   ('Solana', 'SOL', 110.65),
   ('Dogecoin', 'DOGE', 0.15),
   ('Avalanche', 'AVAX', 85.30);

# admin pour le backoffice
insert into admin (nom, email, mdp) values ('admin', 'admin@gmail.com', 'admin');

# user pour le test
insert into users (nom, email, mdp) values ('jean', 'jean@gmail.com', 'jean');
insert into users (nom, email, mdp) values ('tim1', 'tim1@gmail.com', 'tim1');

# commission
insert into commission (type, valeur) values ('achat', 5);
insert into commission (type, valeur) values ('achat', 4);
