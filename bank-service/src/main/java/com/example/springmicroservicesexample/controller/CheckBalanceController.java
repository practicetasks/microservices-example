package com.example.springmicroservicesexample.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class CheckBalanceController {
    private Random random = new Random();

    @PostMapping("/balance/check")
    public ResponseEntity<String> check(@RequestParam String name, @RequestParam int sum) {
        boolean isSufficient = random.nextBoolean();
        if (isSufficient) {
            return ResponseEntity.ok("OK");
        } else {
            return new ResponseEntity<>("недостаточно средств", HttpStatus.CONFLICT);
        }
    }
}
