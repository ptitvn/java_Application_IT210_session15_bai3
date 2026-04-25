package com.example.bai3.service;

import com.example.bai3.entity.Order;
import com.example.bai3.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrders(Long userId, String status, int page, int size, String sortBy, String sortDir) {
        // Bẫy 1: Nếu page < 0 thì gán lại = 0
        if (page < 0) page = 0;

        // Bẫy 2: Nếu sortBy không hợp lệ thì mặc định = "createdAt"
        if (!sortBy.equals("createdAt") && !sortBy.equals("totalAmount")) {
            sortBy = "createdAt";
        }

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        if (status != null && !status.equalsIgnoreCase("ALL")) {
            return orderRepository.findByUserIdAndStatus(userId, status, pageable);
        } else {
            return orderRepository.findByUserId(userId, pageable);
        }
    }
}
