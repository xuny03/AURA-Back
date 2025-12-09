package com.tienda.app.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tienda.app.dto.OrderDTO;
import com.tienda.app.mapper.OrderMapper;
import com.tienda.app.model.Order;
import com.tienda.app.model.OrderItem;
import com.tienda.app.model.Product;
import com.tienda.app.model.User;
import com.tienda.app.repository.OrderRepository;
import com.tienda.app.repository.ProductRepository;
import com.tienda.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

	private final OrderRepository orderRepository;
	private final UserRepository userRepository;
	private final OrderMapper orderMapper;
	private final ProductRepository productRepository;

	@Transactional
public OrderDTO create(OrderDTO dto, String username) {

    User user = userRepository.findByEmail(username)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + username));

    // DTO → Entity
    Order order = orderMapper.toEntity(dto);

    // Usuario y estado por defecto
    order.setUserId(user);
    order.setStatus("PENDING");

    // ✅ PREPARAR LOS ITEMS ANTES DE GUARDAR
    for (OrderItem item : order.getItems()) {

        Product product = productRepository
                .findById(item.getProduct().getId())
                .orElseThrow();

        // ✅ Precio REAL
        item.setPrice(product.getPrice());

        // ✅ Asociar la orden
        item.setOrder(order);
    }

    // ✅ AHORA sí guardamos todo junto
    Order saved = orderRepository.save(order);

    return orderMapper.toDTO(saved);
}


	public Order findById(Long id) {
		return orderRepository.findById(id).orElseThrow();
	}

	@Transactional
	public OrderDTO updateStatus(Long id, String status) {

		Order order = findById(id);

		order.setStatus(status);

		Order saved = orderRepository.save(order);

		return orderMapper.toDTO(saved);
	}

	// ✅ NUEVOS MÉTODOS

	public List<Order> findAll() {
		return orderRepository.findAll();
	}

	public List<Order> findByUserId(Long userId) {
		return orderRepository.findByUserId_Id(userId);
	}

	@Transactional
	public OrderDTO updateOrder(OrderDTO dto) {

		Order existing = findById(dto.getId());

		existing.setStatus(dto.getStatus());

		// ✅ CONVERSIÓN CORRECTA DE ID → ENTITY
		User user = userRepository
				.findById(dto.getUserId())
				.orElseThrow();

		existing.setUserId(user);

		existing.setCouponCode(dto.getCouponCode());
		existing.setTotal(dto.getTotal());

		Order saved = orderRepository.save(existing);

		return orderMapper.toDTO(saved);
	}

}
