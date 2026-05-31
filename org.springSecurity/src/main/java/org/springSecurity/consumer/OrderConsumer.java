package org.springSecurity.consumer;

import org.springSecurity.pojo.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

   /* @KafkaListener(topics = "order-topic", groupId = "my-group")
    public void consume(Order order) {
        System.out.println("Received Order:");
        System.out.println("Order Id: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Amount: " + order.getAmount());
    }*/
}
