package com.alves.first_spring_app.controller;

import com.alves.first_spring_app.DTO.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ServiceController {

    public ResponseEntity<?> getResponseSuccess(Object data) {
        return ResponseEntity.ok(data);
    }

    public ResponseEntity<?> getResponseFail(String message) {
        return ResponseEntity
                .badRequest()
                .body(new ApiError("INVALID_ARGUMENT", message));
    }

    public ResponseEntity<?> getResponseError(String message) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError("INTERNAL_ERROR", message));
    }
}
