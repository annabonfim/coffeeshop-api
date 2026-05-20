package br.com.fiap.coffeeshop.service;

import br.com.fiap.coffeeshop.dto.CoffeeShopRequest;
import br.com.fiap.coffeeshop.entity.CoffeeShop;
import br.com.fiap.coffeeshop.exception.ResourceNotFoundException;
import br.com.fiap.coffeeshop.repository.CoffeeShopRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CoffeeShopService {

    private final CoffeeShopRepository repository;

    public CoffeeShopService(CoffeeShopRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<CoffeeShop> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public CoffeeShop findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Coffee shop not found with id: " + id));
    }

    public CoffeeShop create(CoffeeShopRequest request) {
        CoffeeShop shop = new CoffeeShop(request.name(), request.address(), request.city());
        return repository.save(shop);
    }

    public CoffeeShop update(Long id, CoffeeShopRequest request) {
        CoffeeShop shop = findById(id);
        shop.setName(request.name());
        shop.setAddress(request.address());
        shop.setCity(request.city());
        return repository.save(shop);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Coffee shop not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
