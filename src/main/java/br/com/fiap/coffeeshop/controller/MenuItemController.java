package br.com.fiap.coffeeshop.controller;

import br.com.fiap.coffeeshop.dto.MenuItemRequest;
import br.com.fiap.coffeeshop.dto.MenuItemResponse;
import br.com.fiap.coffeeshop.entity.MenuItem;
import br.com.fiap.coffeeshop.service.MenuItemService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class MenuItemController {

    private final MenuItemService service;

    public MenuItemController(MenuItemService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MenuItemResponse>> findAll() {
        return ResponseEntity.ok(MenuItemResponse.from(service.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(MenuItemResponse.from(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<MenuItemResponse> create(@Valid @RequestBody MenuItemRequest request) {
        MenuItem created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/items/" + created.getId()))
                .body(MenuItemResponse.from(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponse> update(@PathVariable Long id, @Valid @RequestBody MenuItemRequest request) {
        return ResponseEntity.ok(MenuItemResponse.from(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
