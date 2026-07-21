package com.example.designpatterns.behavioral.interpreter.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class InterpreterRequest {
    @NotBlank private String expression;
    @NotNull @DecimalMin("0.01") private BigDecimal unitPrice;
    @Min(1) private int quantity = 1;

    public InterpreterRequest() {}
    public String getExpression() { return expression; }
    public void setExpression(String expression) { this.expression = expression; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
