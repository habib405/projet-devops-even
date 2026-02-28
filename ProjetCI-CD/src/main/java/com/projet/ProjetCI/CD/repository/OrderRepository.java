package com.projet.ProjetCI.CD.repository;

import com.projet.ProjetCI.CD.entity.Order;
import com.projet.ProjetCI.CD.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findByUserId(UUID userId);
    List<Order> findByStatus(OrderStatus status);
}
