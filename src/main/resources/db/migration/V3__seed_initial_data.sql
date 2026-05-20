-- Seed: 2 coffee shops
INSERT INTO coffee_shops (name, address, city) VALUES
('Brew & Co', 'Rua Augusta, 1500', 'São Paulo'),
('Beans Avenue', 'Av. Paulista, 900', 'São Paulo');

-- Seed: 6 menu items distributed between shops
INSERT INTO menu_items (name, description, price, category, coffee_shop_id) VALUES
('Espresso', 'Café espresso encorpado, dose única',                7.50,  'COFFEE',  1),
('Cappuccino', 'Espresso com leite vaporizado e espuma cremosa',   12.00, 'COFFEE',  1),
('Cold Brew', 'Café gelado extraído lentamente por 18 horas',      14.00, 'COFFEE',  1),
('Croissant', 'Croissant folhado, recheio de manteiga',            9.50,  'PASTRY',  2),
('Matcha Latte', 'Bebida de matcha japonês com leite',             16.00, 'TEA',     2),
('Cheesecake', 'Cheesecake clássico com calda de frutas vermelhas', 18.00, 'DESSERT', 2);
