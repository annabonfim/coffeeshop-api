-- ============================================================================
-- script.sql - DDL completo do banco coffeeshop-api
-- Banco: PostgreSQL 16+
-- Uso: este arquivo consolida as migrations Flyway em um único script
--      pra atender o requisito do CP3 ("Arquivo script.sql com o DDL das tabelas")
-- ============================================================================

-- ----------------------------------------------------------------------------
-- Tabela: coffee_shops
-- ----------------------------------------------------------------------------
CREATE TABLE coffee_shops (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    address     VARCHAR(200) NOT NULL,
    city        VARCHAR(80)  NOT NULL,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_coffee_shops_city ON coffee_shops(city);


-- ----------------------------------------------------------------------------
-- Tabela: menu_items (com FK para coffee_shops)
-- ----------------------------------------------------------------------------
CREATE TABLE menu_items (
    id              BIGSERIAL PRIMARY KEY,
    name            VARCHAR(100)   NOT NULL,
    description     VARCHAR(300),
    price           NUMERIC(10, 2) NOT NULL CHECK (price > 0),
    category        VARCHAR(20)    NOT NULL,
    coffee_shop_id  BIGINT         NOT NULL,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_menu_items_coffee_shop
        FOREIGN KEY (coffee_shop_id)
        REFERENCES coffee_shops (id)
        ON DELETE CASCADE,

    CONSTRAINT chk_menu_items_category
        CHECK (category IN ('COFFEE', 'TEA', 'PASTRY', 'DESSERT', 'OTHER'))
);

CREATE INDEX idx_menu_items_coffee_shop_id ON menu_items(coffee_shop_id);
CREATE INDEX idx_menu_items_category ON menu_items(category);


-- ----------------------------------------------------------------------------
-- Seed data (opcional)
-- ----------------------------------------------------------------------------
INSERT INTO coffee_shops (name, address, city) VALUES
('Brew & Co', 'Rua Augusta, 1500', 'São Paulo'),
('Beans Avenue', 'Av. Paulista, 900', 'São Paulo');

INSERT INTO menu_items (name, description, price, category, coffee_shop_id) VALUES
('Espresso',     'Café espresso encorpado, dose única',                7.50,  'COFFEE',  1),
('Cappuccino',   'Espresso com leite vaporizado e espuma cremosa',     12.00, 'COFFEE',  1),
('Cold Brew',    'Café gelado extraído lentamente por 18 horas',       14.00, 'COFFEE',  1),
('Croissant',    'Croissant folhado, recheio de manteiga',             9.50,  'PASTRY',  2),
('Matcha Latte', 'Bebida de matcha japonês com leite',                 16.00, 'TEA',     2),
('Cheesecake',   'Cheesecake clássico com calda de frutas vermelhas',  18.00, 'DESSERT', 2);
