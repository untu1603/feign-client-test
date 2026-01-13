package org.test.feignclienttest;

import feign.Logger;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public Logger feignLogger() {
        return new SimpleFeignLogger();
    }
    @Bean
    public Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL; // log headers + body
    }


    @Bean
    public ErrorDecoder errorDecoder() {
        return (methodKey, response) ->
                new RuntimeException("Feign error " + response.status() + " at " + methodKey);
    }
}
