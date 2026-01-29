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
