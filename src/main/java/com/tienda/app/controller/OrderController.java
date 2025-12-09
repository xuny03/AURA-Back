package com.tienda.app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.tienda.app.dto.OrderDTO;
import com.tienda.app.mapper.OrderMapper;
import com.tienda.app.model.User;
import com.tienda.app.repository.UserRepository;
import com.tienda.app.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderMapper mapper;

    @PostMapping("/create")
    public OrderDTO create(@RequestBody @Valid OrderDTO dto, Authentication auth) {

        String username = auth.getName(); // ✅ ES UN STRING, NO UserDetails

        return orderService.create(dto, username);
    }

    @GetMapping("/{id}")
    public OrderDTO one(@PathVariable Long id) {
        return mapper.toDTO(orderService.findById(id));
    }

    @GetMapping("/user/{userId}")
    public List<OrderDTO> getOrdersByUser(@PathVariable Long userId) {
        return orderService.findByUserId(userId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @GetMapping
    public List<OrderDTO> all() {
        return orderService.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public OrderDTO updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String status = body.get("status");
        return orderService.updateStatus(id, status);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public OrderDTO updateOrder(
            @PathVariable Long id,
            @RequestBody OrderDTO dto) {
        dto.setId(id);
        return orderService.updateOrder(dto);
    }

}
