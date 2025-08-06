package com.producer.Configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    @Bean(name = "StringTopic")
    public NewTopic createTopic(){
        return new NewTopic("StringTopic", 3, (short) 1);
    }

}
