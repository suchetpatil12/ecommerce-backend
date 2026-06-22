 package week7_ecommerce_backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import week7_ecommerce_backend.entity.Order;
import week7_ecommerce_backend.entity.User;
import week7_ecommerce_backend.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUser(User user, Pageable pageable);

    List<Order> findByStatus(OrderStatus status);

    Optional<Order> findByOrderNumber(String orderNumber);

    @Query("""
            SELECT o
            FROM Order o
            WHERE o.createdAt BETWEEN :startDate AND :endDate
            """)
    List<Order> findOrdersBetweenDates(
            LocalDateTime startDate,
            LocalDateTime endDate
    );

}

