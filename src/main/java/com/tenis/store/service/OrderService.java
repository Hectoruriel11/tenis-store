package com.tenis.store.service;

import com.tenis.store.model.Order;
import com.tenis.store.model.OrderStatus;
import com.tenis.store.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Crear / actualizar pedido
    public Order saveOrder(Order order) {
        if (order.getStatus() == null) {
            order.setStatus(OrderStatus.PENDING_CONFIRMATION);
        }

        double total = order.getItems().stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
        order.setTotal(total);

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    // ✅ CONFIRMAR PEDIDO (VENDEDOR)
    public Order confirmOrder(Long orderId) {
        Order order = getOrderById(orderId);
        if (order == null) return null;

        if (order.getStatus() != OrderStatus.PENDING_CONFIRMATION) {
            throw new RuntimeException("El pedido no está pendiente de confirmación");
        }

        order.setStatus(OrderStatus.CONFIRMED);
        return orderRepository.save(order);
    }

    // ❌ RECHAZAR PEDIDO (VENDEDOR)
    public Order rejectOrder(Long orderId) {
        Order order = getOrderById(orderId);
        if (order == null) return null;

        if (order.getStatus() != OrderStatus.PENDING_CONFIRMATION) {
            throw new RuntimeException("El pedido no está pendiente de confirmación");
        }

        order.setStatus(OrderStatus.REJECTED);
        return orderRepository.save(order);
    }
}
