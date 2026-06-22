 package week7_ecommerce_backend.service;


import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import week7_ecommerce_backend.entity.Order;
import week7_ecommerce_backend.entity.OrderItem;
import week7_ecommerce_backend.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrder(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order Not Found"));
    }

    public Order createOrder(Order order) {

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : order.getOrderItems()) {

            item.setOrder(order);

            total = total.add(item.getSubtotal());
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order order) {

        Order existing = getOrder(id);

        existing.setStatus(order.getStatus());
        existing.setShippingAddress(order.getShippingAddress());

        return orderRepository.save(existing);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

}

