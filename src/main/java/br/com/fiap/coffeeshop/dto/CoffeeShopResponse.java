package br.com.fiap.coffeeshop.dto;

import br.com.fiap.coffeeshop.entity.CoffeeShop;

import java.util.List;

public record CoffeeShopResponse(
        Long id,
        String name,
        String address,
        String city,
        int menuItemsCount
) {
    public static CoffeeShopResponse from(CoffeeShop shop) {
        return new CoffeeShopResponse(
                shop.getId(),
                shop.getName(),
                shop.getAddress(),
                shop.getCity(),
                shop.getMenuItems() != null ? shop.getMenuItems().size() : 0
        );
    }

    public static List<CoffeeShopResponse> from(List<CoffeeShop> shops) {
        return shops.stream().map(CoffeeShopResponse::from).toList();
    }
}
