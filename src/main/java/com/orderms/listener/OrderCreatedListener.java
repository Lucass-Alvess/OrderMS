package com.orderms.listener;

import com.orderms.service.OrderService;
import com.orderms.config.RabbitMqConfig;
import com.orderms.listener.dto.OrderCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {

    private final OrderService orderService;

    public OrderCreatedListener(OrderService orderService) {
        this.orderService = orderService;
    }

    @RabbitListener(queues = RabbitMqConfig.ORDER_CREATED_QUEUE)
    public void listen(Message<OrderCreatedEvent> message) {
        System.out.println("Chegou uma mensagem na fila!");
        System.out.println(message);

        orderService.save(message.getPayload());
    }
}