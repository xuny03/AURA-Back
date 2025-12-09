package com.tienda.app.mapper;

import java.util.List;

import org.springframework.stereotype.Component;
import com.tienda.app.dto.OrderDTO;
import com.tienda.app.dto.OrderItemDTO;
import com.tienda.app.model.Order;
import com.tienda.app.model.OrderItem;
import com.tienda.app.model.Product;
@Component
public class OrderMapper {

    public Order toEntity(OrderDTO dto) {

        Order order = new Order();

        order.setPaymentMethod(dto.getPaymentMethod());
        order.setShippingMethod(dto.getShippingMethod());
        order.setTotal(dto.getTotal());
        order.setStatus(dto.getStatus());
        order.setCouponCode(dto.getCouponCode());

        // ✅ Mapear items y ENLAZARLOS con el pedido
        List<OrderItem> items = dto.getItems().stream()
                .map(i -> toItemEntity(i, order))
                .toList();

        order.setItems(items);

        return order;
    }

    // ✅ MÉTODO CORRECTO
    private OrderItem toItemEntity(OrderItemDTO dto, Order order) {

        OrderItem item = new OrderItem();

        item.setQuantity(dto.getQuantity());

        Product p = new Product();
        p.setId(dto.getProductId());

        item.setProduct(p);

        // 🔗 Enlazar Order ↔ Item
        item.setOrder(order);

        return item;
    }

    public OrderDTO toDTO(Order order) {

        OrderDTO dto = new OrderDTO();

        dto.setId(order.getId());
        dto.setTotal(order.getTotal());
        dto.setStatus(order.getStatus());
        dto.setShippingMethod(order.getShippingMethod());
        dto.setPaymentMethod(order.getPaymentMethod());
        dto.setCouponCode(order.getCouponCode());
        dto.setCreatedAt(order.getCreatedAt());


        if (order.getUserId() != null)
            dto.setUserId(order.getUserId().getId());

        dto.setItems(
                order.getItems().stream()
                        .map(this::toItemDTO)
                        .toList()
        );

        return dto;
    }

    private OrderItemDTO toItemDTO(OrderItem item) {

        OrderItemDTO dto = new OrderItemDTO();

        dto.setProductId(item.getProduct().getId());
        dto.setQuantity(item.getQuantity());

        // ✅ Precio real persistido
        dto.setUnitPrice(item.getPrice());

        return dto;
    }
}
