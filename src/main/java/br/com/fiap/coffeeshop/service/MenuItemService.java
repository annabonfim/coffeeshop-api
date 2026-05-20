package br.com.fiap.coffeeshop.service;

import br.com.fiap.coffeeshop.dto.MenuItemRequest;
import br.com.fiap.coffeeshop.entity.CoffeeShop;
import br.com.fiap.coffeeshop.entity.MenuItem;
import br.com.fiap.coffeeshop.exception.ResourceNotFoundException;
import br.com.fiap.coffeeshop.repository.CoffeeShopRepository;
import br.com.fiap.coffeeshop.repository.MenuItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final CoffeeShopRepository coffeeShopRepository;

    public MenuItemService(MenuItemRepository menuItemRepository, CoffeeShopRepository coffeeShopRepository) {
        this.menuItemRepository = menuItemRepository;
        this.coffeeShopRepository = coffeeShopRepository;
    }

    @Transactional(readOnly = true)
    public List<MenuItem> findAll() {
        return menuItemRepository.findAll();
    }

    @Transactional(readOnly = true)
    public MenuItem findById(Long id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<MenuItem> findByCoffeeShopId(Long coffeeShopId) {
        return menuItemRepository.findByCoffeeShopId(coffeeShopId);
    }

    public MenuItem create(MenuItemRequest request) {
        CoffeeShop shop = coffeeShopRepository.findById(request.coffeeShopId())
                .orElseThrow(() -> new ResourceNotFoundException("Coffee shop not found with id: " + request.coffeeShopId()));

        MenuItem item = new MenuItem(
                request.name(),
                request.description(),
                request.price(),
                request.category(),
                shop
        );
        return menuItemRepository.save(item);
    }

    public MenuItem update(Long id, MenuItemRequest request) {
        MenuItem item = findById(id);

        if (!item.getCoffeeShop().getId().equals(request.coffeeShopId())) {
            CoffeeShop newShop = coffeeShopRepository.findById(request.coffeeShopId())
                    .orElseThrow(() -> new ResourceNotFoundException("Coffee shop not found with id: " + request.coffeeShopId()));
            item.setCoffeeShop(newShop);
        }

        item.setName(request.name());
        item.setDescription(request.description());
        item.setPrice(request.price());
        item.setCategory(request.category());

        return menuItemRepository.save(item);
    }

    public void delete(Long id) {
        if (!menuItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Menu item not found with id: " + id);
        }
        menuItemRepository.deleteById(id);
    }
}
