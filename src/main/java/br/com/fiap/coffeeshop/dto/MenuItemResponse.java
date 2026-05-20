package br.com.fiap.coffeeshop.dto;

import br.com.fiap.coffeeshop.entity.Category;
import br.com.fiap.coffeeshop.entity.MenuItem;

import java.math.BigDecimal;
import java.util.List;

public record MenuItemResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Category category,
        Long coffeeShopId,
        String coffeeShopName
) {
    public static MenuItemResponse from(MenuItem item) {
        return new MenuItemResponse(
                item.getId(),
                item.getName(),
                item.getDescription(),
                item.getPrice(),
                item.getCategory(),
                item.getCoffeeShop() != null ? item.getCoffeeShop().getId() : null,
                item.getCoffeeShop() != null ? item.getCoffeeShop().getName() : null
        );
    }

    public static List<MenuItemResponse> from(List<MenuItem> items) {
        return items.stream().map(MenuItemResponse::from).toList();
    }
}
