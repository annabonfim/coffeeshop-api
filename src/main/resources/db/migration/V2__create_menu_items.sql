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
