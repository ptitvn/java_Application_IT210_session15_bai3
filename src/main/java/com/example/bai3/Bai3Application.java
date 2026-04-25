package com.example.bai3;

import com.example.bai3.entity.Order;
import com.example.bai3.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class Bai3Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai3Application.class, args);
    }

    @Bean
    CommandLineRunner initData(OrderRepository orderRepository) {
        return args -> {
            // tạo 20 đơn hàng mẫu với nhiều trạng thái khác nhau
            for (int i = 1; i <= 20; i++) {
                String status;
                if (i % 3 == 0) status = "DELIVERED";
                else if (i % 3 == 1) status = "PROCESSING";
                else status = "CANCELLED";

                orderRepository.save(new Order(
                        1L, // giả định userId = 1
                        status,
                        1000000.0 + i * 50000, // tổng tiền khác nhau
                        LocalDateTime.now().minusDays(i) // ngày tạo khác nhau
                ));
            }
        };
    }
}
