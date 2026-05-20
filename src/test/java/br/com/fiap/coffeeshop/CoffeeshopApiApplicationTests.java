package br.com.fiap.coffeeshop;

import br.com.fiap.coffeeshop.entity.Category;
import br.com.fiap.coffeeshop.entity.CoffeeShop;
import br.com.fiap.coffeeshop.entity.MenuItem;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class CoffeeshopApiApplicationTests {

    @Test
    @DisplayName("Contexto Spring sobe com sucesso")
    void contextLoads() {
        // Smoke test - garante que o contexto Spring inicializa sem erros
    }

    @Test
    @DisplayName("CoffeeShop é criado com todos os atributos corretos")
    void coffeeShopIsCreatedWithCorrectAttributes() {
        CoffeeShop shop = new CoffeeShop("Brew & Co", "Rua Augusta, 1500", "São Paulo");

        assertNotNull(shop);
        assertEquals("Brew & Co", shop.getName());
        assertEquals("Rua Augusta, 1500", shop.getAddress());
        assertEquals("São Paulo", shop.getCity());
        assertNotNull(shop.getMenuItems());
        assertTrue(shop.getMenuItems().isEmpty());
    }

    @Test
    @DisplayName("MenuItem é criado e vinculado a um CoffeeShop")
    void menuItemIsCreatedAndLinkedToShop() {
        CoffeeShop shop = new CoffeeShop("Brew & Co", "Rua Augusta", "SP");
        MenuItem item = new MenuItem(
                "Espresso",
                "Café espresso encorpado",
                new BigDecimal("7.50"),
                Category.COFFEE,
                shop
        );

        assertNotNull(item);
        assertEquals("Espresso", item.getName());
        assertEquals(new BigDecimal("7.50"), item.getPrice());
        assertEquals(Category.COFFEE, item.getCategory());
        assertEquals(shop, item.getCoffeeShop());
        assertEquals("Brew & Co", item.getCoffeeShop().getName());
    }

    @Test
    @DisplayName("Enum Category possui todos os valores esperados")
    void categoryEnumHasAllExpectedValues() {
        Category[] categories = Category.values();

        assertEquals(5, categories.length);
        assertNotNull(Category.valueOf("COFFEE"));
        assertNotNull(Category.valueOf("TEA"));
        assertNotNull(Category.valueOf("PASTRY"));
        assertNotNull(Category.valueOf("DESSERT"));
        assertNotNull(Category.valueOf("OTHER"));
    }

    @Test
    @DisplayName("MenuItem aceita preço positivo")
    void menuItemAcceptsPositivePrice() {
        MenuItem item = new MenuItem();
        BigDecimal price = new BigDecimal("12.50");
        item.setPrice(price);

        assertNotNull(item.getPrice());
        assertTrue(item.getPrice().compareTo(BigDecimal.ZERO) > 0);
        assertEquals(0, item.getPrice().compareTo(price));
    }

    @Test
    @DisplayName("Cálculo de total simples do menu")
    void calculatesSimpleMenuTotal() {
        BigDecimal espresso = new BigDecimal("7.50");
        BigDecimal cappuccino = new BigDecimal("12.00");
        BigDecimal croissant = new BigDecimal("9.50");

        BigDecimal total = espresso.add(cappuccino).add(croissant);

        assertEquals(new BigDecimal("29.00"), total);
    }
}
