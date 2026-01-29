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