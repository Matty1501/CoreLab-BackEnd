package it.unical.corelab.lab.repository;

import it.unical.corelab.lab.entity.TicketSparePart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketSpareRepository extends JpaRepository<TicketSparePart, Long> {

    List<TicketSparePart> findByTicketId(Long ticketId);

}
