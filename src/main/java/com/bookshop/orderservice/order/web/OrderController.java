package com.bookshop.orderservice.order.web;

import com.bookshop.orderservice.order.domain.Order;
import com.bookshop.orderservice.order.domain.OrderService;
import jakarta.validation.Valid;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/v1/orders")

public class OrderController {

	private static final Logger log = LoggerFactory.getLogger(OrderController.class);

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@GetMapping
	public Flux<Order> getAllOrders() {

		log.info("Fetching the list of orders ...");
		return orderService.getAllOrders();
	}

	@PostMapping
	public Mono<Order> submitOrder(@RequestBody @Valid OrderRequest orderRequest) {
		return orderService.submitOrder(orderRequest.isbn(), orderRequest.quantity());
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
