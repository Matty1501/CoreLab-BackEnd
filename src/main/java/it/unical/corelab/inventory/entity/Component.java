package it.unical.corelab.inventory.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "components")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Component {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 60)
    private String brand;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ComponentCategory category;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stockQuantity;

    @Column(nullable = false)
    private Integer minThreshold;

    // Specifiche opzionali per controlli di compatibilità (Configuratore PC)
    @Column(length = 30)
    private String socket;      // es. AM5, LGA1700

    @Column(length = 20)
    private String ramType;     // es. DDR4, DDR5

    private Integer wattage;    // consumo (CPU/GPU) o potenza erogata (PSU)

}
