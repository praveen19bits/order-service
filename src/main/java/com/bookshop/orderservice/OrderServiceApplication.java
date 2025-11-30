package com.bookshop.orderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}

	public static void testPlaceOrder(OrderService orderService) {
        try {
            // 1. Create mock request
            OrderRequest request = new OrderRequest();
            request.setProductId("P123");
            request.setQuantity(2);
            request.setUserId("U001");

            // 2. Call service
            OrderResponse response = orderService.placeOrder(request);

            // 3. Basic assertions / prints
            if (response == null) {
                System.out.println("❌ Test Failed: Response is NULL");
                return;
            }

            if (!response.isSuccess()) {
                System.out.println("❌ Test Failed: OrderService returned failure");
                return;
            }

            System.out.println("✅ Test Passed: Order created successfully!");
            System.out.println("Order ID: " + response.getOrderId());
            System.out.println("Status: " + response.getStatus());

        } catch (Exception e) {
            System.out.println("❌ Test Failed with Exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
