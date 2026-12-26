package it.unical.corelab.lab.entity;

import it.unical.corelab.auth.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "repair_tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RepairTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Cliente che ha aperto il ticket
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    // Tecnico assegnato (null finché il ticket non viene preso in carico)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id")
    private User technician;

    @Column(nullable = false, length = 100)
    private String deviceName;

    @Column(nullable = false, length = 500)
    private String issueDescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private TicketStatus status;

    @Column(nullable = false)
    private Boolean inWarranty;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal estimatedCost;

    // Campo per il LOCK OTTIMISTICO MANUALE (senza @Version di JPA)
    @Column(nullable = false)
    private Long version;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
        if (this.status == null) {
            this.status = TicketStatus.APERTO;
        }
        if (this.version == null) {
            this.version = 0L;
        }
        if (this.estimatedCost == null) {
            this.estimatedCost = BigDecimal.ZERO;
        }
        if (this.inWarranty == null) {
            this.inWarranty = false;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}
