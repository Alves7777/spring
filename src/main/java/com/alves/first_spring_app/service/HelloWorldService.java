package com.alves.first_spring_app.service;

import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public HelloResponse sayHello(String name) {
        return new HelloResponse("Hello World " + name);
    }

    @Getter
    public static class HelloResponse {
        private String message;

        public HelloResponse(String message) {
            this.message = message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
