package com.example.bai3.controller;

import com.example.bai3.entity.Order;
import com.example.bai3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public String listOrders(@RequestParam(defaultValue = "1") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(defaultValue = "ALL") String status,
                             @RequestParam(defaultValue = "createdAt") String sortBy,
                             @RequestParam(defaultValue = "desc") String sortDir,
                             Model model) {
        Long userId = 1L; // giả định user đang đăng nhập có id=1

        // Page trong Spring bắt đầu từ 0
        Page<Order> orderPage = orderService.getOrders(userId, status, page - 1, size, sortBy, sortDir);

        // Bẫy 1: Nếu page vượt quá tổng số trang thì gán về trang cuối
        if (page > orderPage.getTotalPages() && orderPage.getTotalPages() > 0) {
            orderPage = orderService.getOrders(userId, status, orderPage.getTotalPages() - 1, size, sortBy, sortDir);
        }

        model.addAttribute("orders", orderPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", orderPage.getTotalPages());
        model.addAttribute("status", status);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);

        return "orders";
    }
}
