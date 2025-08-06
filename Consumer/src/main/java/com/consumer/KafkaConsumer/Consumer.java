package com.consumer.KafkaConsumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {

    Logger logger = LoggerFactory.getLogger(Consumer.class);

    /*
        If we have 1 consumer still it needs to be inside the consumer group it is mandatory
        We have to pass the group-id and topic name from where we have to consume the msg.
     */
    @KafkaListener(groupId = "consumerGroup-1", topics = "StringTopic")
    public void consume(String message){
        logger.info("Consumer received a message: {}", message);

    }
}
