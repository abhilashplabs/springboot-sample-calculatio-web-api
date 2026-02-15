package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
public class CalculationLog {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Operation is required")
    private String operation;

    @NotNull(message = "Input A cannot be null")
    @Min(value = 0, message = "Value cannot be less than zero")
    private int inputA;

    @NotNull(message = "Input B cannot be null")
    @Min(value = 0, message = "Value cannot be less than zero")
    private int inputB;

    private int result;
    private LocalDateTime timestamp;

    @Override
    public String toString() {
        return "CalculationLog{" +
                "id=" + id +
                ", operation='" + operation + '\'' +
                ", inputA=" + inputA +
                ", inputB=" + inputB +
                ", result=" + result +
                ", timestamp=" + timestamp +
                '}';
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public void setInputA(int inputA) {
        this.inputA = inputA;
    }

    public void setInputB(int inputB) {
        this.inputB = inputB;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public String getOperation() {
        return operation;
    }

    public int getInputA() {
        return inputA;
    }

    public int getInputB() {
        return inputB;
    }

    public int getResult() {
        return result;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
