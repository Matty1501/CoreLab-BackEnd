package it.unical.corelab.lab.repository;

import it.unical.corelab.lab.entity.RepairTicket;
import it.unical.corelab.lab.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface RepairTicketRepository extends JpaRepository<RepairTicket, Long> {

    List<RepairTicket> findByCustomerId(Long customerId);

    List<RepairTicket> findByTechnicianId(Long technicianId);

    List<RepairTicket> findByStatus(TicketStatus status);

    // Lock ottimistico manuale: presa in carico del ticket da parte di un tecnico
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE RepairTicket t
            SET t.technician.id = :technicianId,
                t.status = :newStatus,
                t.version = t.version + 1,
                t.updatedAt = :updatedAt
            WHERE t.id = :ticketId
              AND t.version = :expectedVersion
            """)
    int assignTechnicianWithOptimisticLock(
            @Param("ticketId") Long ticketId,
            @Param("technicianId") Long technicianId,
            @Param("newStatus") TicketStatus newStatus,
            @Param("expectedVersion") Long expectedVersion,
            @Param("updatedAt") LocalDateTime updatedAt
    );

    // Lock ottimistico manuale: aggiornamento stato del ticket
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE RepairTicket t
            SET t.status = :newStatus,
                t.version = t.version + 1,
                t.updatedAt = :updatedAt
            WHERE t.id = :ticketId
              AND t.version = :expectedVersion
            """)
    int updateStatusWithOptimisticLock(
            @Param("ticketId") Long ticketId,
            @Param("newStatus") TicketStatus newStatus,
            @Param("expectedVersion") Long expectedVersion,
            @Param("updatedAt") LocalDateTime updatedAt
    );

    // Lock ottimistico manuale: aggiornamento costo stimato quando si aggiunge un ricambio
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE RepairTicket t
            SET t.estimatedCost = t.estimatedCost + :addedCost,
                t.version = t.version + 1,
                t.updatedAt = :updatedAt
            WHERE t.id = :ticketId
              AND t.version = :expectedVersion
            """)
    int addCostWithOptimisticLock(
            @Param("ticketId") Long ticketId,
            @Param("addedCost") BigDecimal addedCost,
            @Param("expectedVersion") Long expectedVersion,
            @Param("updatedAt") LocalDateTime updatedAt
    );

}
