package week7_ecommerce_backend.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderDTO {

    private Long id;

    private String orderNumber;

    private BigDecimal totalAmount;

    private String status;

}