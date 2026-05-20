package br.com.fiap.coffeeshop.dto;

import br.com.fiap.coffeeshop.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record MenuItemRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 300) String description,
        @NotNull @Positive BigDecimal price,
        @NotNull Category category,
        @NotNull Long coffeeShopId
) {}
