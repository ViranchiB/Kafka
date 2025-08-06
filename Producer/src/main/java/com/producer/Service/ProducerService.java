package com.producer.Service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class ProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public ProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(String message) {
        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send("StringTopic", message);
        future.whenComplete((result, ex) -> {
            if(ex == null){
                System.out.println(result.toString());
            }else{
                System.out.println("Error sending " + ex.getMessage());
            }
        });
    }
}
