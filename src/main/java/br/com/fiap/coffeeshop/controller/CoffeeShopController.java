package br.com.fiap.coffeeshop.controller;

import br.com.fiap.coffeeshop.dto.CoffeeShopRequest;
import br.com.fiap.coffeeshop.dto.CoffeeShopResponse;
import br.com.fiap.coffeeshop.dto.MenuItemResponse;
import br.com.fiap.coffeeshop.entity.CoffeeShop;
import br.com.fiap.coffeeshop.service.CoffeeShopService;
import br.com.fiap.coffeeshop.service.MenuItemService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/shops")
public class CoffeeShopController {

    private final CoffeeShopService shopService;
    private final MenuItemService menuItemService;

    public CoffeeShopController(CoffeeShopService shopService, MenuItemService menuItemService) {
        this.shopService = shopService;
        this.menuItemService = menuItemService;
    }

    @GetMapping
    public ResponseEntity<List<CoffeeShopResponse>> findAll() {
        return ResponseEntity.ok(CoffeeShopResponse.from(shopService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoffeeShopResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(CoffeeShopResponse.from(shopService.findById(id)));
    }

    @GetMapping("/{id}/menu-items")
    public ResponseEntity<List<MenuItemResponse>> findMenuItems(@PathVariable Long id) {
        shopService.findById(id);
        return ResponseEntity.ok(MenuItemResponse.from(menuItemService.findByCoffeeShopId(id)));
    }

    @PostMapping
    public ResponseEntity<CoffeeShopResponse> create(@Valid @RequestBody CoffeeShopRequest request) {
        CoffeeShop created = shopService.create(request);
        return ResponseEntity
                .created(URI.create("/api/shops/" + created.getId()))
                .body(CoffeeShopResponse.from(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoffeeShopResponse> update(@PathVariable Long id, @Valid @RequestBody CoffeeShopRequest request) {
        return ResponseEntity.ok(CoffeeShopResponse.from(shopService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        shopService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
