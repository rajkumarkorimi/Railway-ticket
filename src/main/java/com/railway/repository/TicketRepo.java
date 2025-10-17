package com.railway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.railway.entity.Ticket;

@Repository
public interface TicketRepo extends JpaRepository<Ticket, Integer>{

}
