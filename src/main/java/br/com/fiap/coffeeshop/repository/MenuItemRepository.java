package br.com.fiap.coffeeshop.repository;

import br.com.fiap.coffeeshop.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByCoffeeShopId(Long coffeeShopId);
}
