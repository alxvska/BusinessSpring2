-- Начальные данные — те же что были в in-memory репозитории
-- H2 выполняет этот файл после schema.sql

INSERT INTO barakhlo (name, category, state, description, price) VALUES
('Mountain Bike',  'HARDWARE',     'FAIR_CONDITION', 'Trek mountain bike, 21 speeds',          150.0),
('iPhone 12',      'ELECTRONICS',  'ALMOST_NEW',     'No scratches, full package',              400.0),
('Winter Jacket',  'FASHION',      'VINTAGE',        '90s puffer jacket, very warm',             30.0),
('Corner Sofa',    'FURNITURE',    'FAIR_CONDITION', 'Grey, 2.5 meters, pickup only',           200.0),
('Bosch Drill',    'HARDWARE',     'ALMOST_NEW',     'Used only twice',                          80.0),
('Nike Sneakers',  'FASHION',      'GEM_MINT',       'Size 42, brand new',                       90.0),
('Lenovo Laptop',  'ELECTRONICS',  'ALMOST_NEW',     '8GB RAM, 256GB SSD',                      350.0),
('Office Chair',   'FURNITURE',    'VINTAGE',        'Leather, adjustable height',               60.0);

-- Тестовые сделки
INSERT INTO deal (item_id, seller_name, buyer_name, status, agreed_price) VALUES
(1, 'Ivan',   'Petr',    'NEGOTIATING', 140.0),
(2, 'Olga',   'Sergei',  'PAID',        380.0),
(3, 'Dmitri', 'Anna',    'RECEIVED',     25.0),
(4, 'Maria',  'Alexei',  'NEGOTIATING', 190.0);
