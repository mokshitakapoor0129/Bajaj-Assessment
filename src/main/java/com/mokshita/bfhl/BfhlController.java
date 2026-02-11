package com.mokshita.bfhl;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final AIService aiService;

    public BfhlController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping
    public Map<String, Object> process(@RequestBody Map<String, Object> request) {

        Map<String, Object> response = new HashMap<>();
        response.put("official_email", "mokshita1002.be23@chitkara.edu.in");

        try {

            // Fibonacci
            if (request.containsKey("fibonacci")) {
                int n = (int) request.get("fibonacci");
                if (n < 0) throw new IllegalArgumentException();

                List<Integer> fib = new ArrayList<>();
                int a = 0, b = 1;
                for (int i = 0; i < n; i++) {
                    fib.add(a);
                    int temp = a + b;
                    a = b;
                    b = temp;
                }

                response.put("is_success", true);
                response.put("data", fib);
            }

            // Prime
            else if (request.containsKey("prime")) {
                List<Integer> numbers = (List<Integer>) request.get("prime");
                List<Integer> primes = new ArrayList<>();

                for (int num : numbers) {
                    if (num > 1) {
                        boolean isPrime = true;
                        for (int i = 2; i <= Math.sqrt(num); i++) {
                            if (num % i == 0) {
                                isPrime = false;
                                break;
                            }
                        }
                        if (isPrime) primes.add(num);
                    }
                }

                response.put("is_success", true);
                response.put("data", primes);
            }

            // LCM
            else if (request.containsKey("lcm")) {
                List<Integer> numbers = (List<Integer>) request.get("lcm");
                int lcm = numbers.get(0);

                for (int i = 1; i < numbers.size(); i++) {
                    lcm = (lcm * numbers.get(i)) / gcd(lcm, numbers.get(i));
                }

                response.put("is_success", true);
                response.put("data", lcm);
            }

            // HCF
            else if (request.containsKey("hcf")) {
                List<Integer> numbers = (List<Integer>) request.get("hcf");
                int hcf = numbers.get(0);

                for (int i = 1; i < numbers.size(); i++) {
                    hcf = gcd(hcf, numbers.get(i));
                }

                response.put("is_success", true);
                response.put("data", hcf);
            }

            // AI
            else if (request.containsKey("AI")) {
                String question = request.get("AI").toString();
                String answer = aiService.askAI(question);

                response.put("is_success", true);
                response.put("data", answer);
            }

            else {
                response.put("is_success", false);
                response.put("data", "Invalid key");
            }

        } catch (Exception e) {
            response.put("is_success", false);
            response.put("data", "Error processing request");
        }

        return response;
    }

    // Helper GCD function
    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
