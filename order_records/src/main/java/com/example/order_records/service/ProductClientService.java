package com.example.order_records.service;

import com.example.order_records.dto.ProductPriceResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProductClientService {

    @Autowired
    private RestTemplate restTemplate;

    public Double getProductPrice(Long productId) {
        // Tạm thời trả về giá giả định (vì chưa có product service)
        // Sau này sẽ gọi API thật: http://localhost:8082/api/v1/products/{id}/price
        System.out.println("📡 Getting price for product ID: " + productId);

        // Giả lập giá sản phẩm
        if (productId == 1) return 100.0;
        if (productId == 2) return 200.0;
        if (productId == 3) return 150.0;
        return 50.0;
    }
}