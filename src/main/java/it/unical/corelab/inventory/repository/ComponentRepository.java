package it.unical.corelab.inventory.repository;

import it.unical.corelab.inventory.entity.Component;
import it.unical.corelab.inventory.entity.ComponentCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ComponentRepository extends JpaRepository<Component, Long> {

    List<Component> findByCategory(ComponentCategory category);

    // Utile per gli alert di magazzino sotto soglia minima
    @Query("SELECT c FROM Component c WHERE c.stockQuantity <= c.minThreshold")
    List<Component> findLowStockComponents();

}
