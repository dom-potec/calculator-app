package com.example.calculator;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Calculation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String operation;

    @Column(name = "operand_a")
    private double a;

    @Column(name = "operand_b")
    private double b;

    private double result;

    private Instant createdAt;

    protected Calculation() {
        // required by JPA
    }

    public Calculation(String operation, double a, double b, double result) {
        this.operation = operation;
        this.a = a;
        this.b = b;
        this.result = result;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getOperation() {
        return operation;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getResult() {
        return result;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}
