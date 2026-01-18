package com.alves.first_spring_app.controller;

import com.alves.first_spring_app.domain.User;
import com.alves.first_spring_app.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController extends ServiceController {

    @Autowired
    private HelloWorldService helloWorldService;

    @GetMapping
    public ResponseEntity<?> helloWorld() {
        try {
            return getResponseSuccess(helloWorldService.sayHello("Lucas Alves"));
        } catch (IllegalArgumentException e) {
            return getResponseFail(e.getMessage());
        } catch (Exception e) {
            return getResponseError(e.getMessage());
        }
    }

    @PostMapping("/{id}")
    public ResponseEntity<?> helloWorldPost(
            @PathVariable Integer id,
            @RequestParam(value = "filter", defaultValue = "nenhum") String filter,
            @RequestBody User body
    ) {
        try {
            if (body.getName() == null || body.getName().trim().isEmpty()) {
                throw new IllegalArgumentException("Nome é obrigatório");
            }
            if (body.getEmail() == null || body.getEmail().trim().isEmpty()) {
                throw new IllegalArgumentException("Email é obrigatório");
            }

            HelloResponse response = new HelloResponse(
                    body.getName(),
                    body.getEmail(),
                    id,
                    filter
            );

            return getResponseSuccess(response);
        } catch (IllegalArgumentException e) {
            return getResponseFail(e.getMessage());
        } catch (Exception e) {
            return getResponseError(e.getMessage());
        }
    }

}
