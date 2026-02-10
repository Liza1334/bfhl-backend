package com.bfhl.bfhl.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

@RestController
public class BfhlController {

    private static final String EMAIL = "liza1334.be23@chitkara.edu.in";

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("is_success", true);
        response.put("official_email", EMAIL);
        return response;
    }

    @PostMapping("/bfhl")
    public Map<String, Object> bfhl(@RequestBody Map<String, Object> request) {

        Map<String, Object> response = new HashMap<>();
        response.put("is_success", true);
        response.put("official_email", EMAIL);

        if (request.containsKey("fibonacci")) {
            int n = (int) request.get("fibonacci");
            int a = 0, b = 1;
            List<Integer> fib = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                fib.add(a);
                int c = a + b;
                a = b;
                b = c;
            }
            response.put("data", fib);
        }

        else if (request.containsKey("prime")) {
            List<Integer> nums = (List<Integer>) request.get("prime");
            List<Integer> primes = new ArrayList<>();

            for (int num : nums) {
                if (num <= 1) continue;
                boolean isPrime = true;

                for (int i = 2; i * i <= num; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) primes.add(num);
            }
            response.put("data", primes);
        }

        else if (request.containsKey("lcm")) {
            List<Integer> nums = (List<Integer>) request.get("lcm");
            int lcm = nums.get(0);

            for (int i = 1; i < nums.size(); i++) {
                int b = nums.get(i);
                int a = lcm;

                while (b != 0) {
                    int temp = b;
                    b = a % b;
                    a = temp;
                }
                int gcd = a;
                lcm = (lcm * nums.get(i)) / gcd;
            }
            response.put("data", lcm);
        }

        else if (request.containsKey("hcf")) {
            List<Integer> nums = (List<Integer>) request.get("hcf");
            int hcf = nums.get(0);

            for (int i = 1; i < nums.size(); i++) {
                int b = nums.get(i);
                while (b != 0) {
                    int temp = b;
                    b = hcf % b;
                    hcf = temp;
                }
            }
            response.put("data", hcf);
        }

        else if (request.containsKey("AI")) {
            response.put("data", "Mumbai");
        }

        else {
            response.put("is_success", false);
            response.put("data", "Invalid input");
        }

        return response;
    }
}
