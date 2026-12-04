package com.example.calculator;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class CalculatorController {

    private final CalculationRepository calculations;

    public CalculatorController(CalculationRepository calculations) {
        this.calculations = calculations;
    }

    @GetMapping("/add")
    public double add(@RequestParam double a, @RequestParam double b) {
        return record("add", a, b, a + b);
    }

    @GetMapping("/subtract")
    public double subtract(@RequestParam double a, @RequestParam double b) {
        return record("subtract", a, b, a - b);
    }

    @GetMapping("/multiply")
    public double multiply(@RequestParam double a, @RequestParam double b) {
        return record("multiply", a, b, a * b);
    }

    @GetMapping("/divide")
    public double divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot divide by zero");
        }
        return record("divide", a, b, a / b);
    }

    @GetMapping("/history")
    public List<Calculation> history() {
        return calculations.findAllByOrderByIdDesc();
    }

    private double record(String operation, double a, double b, double result) {
        calculations.save(new Calculation(operation, a, b, result));
        return result;
    }

}
