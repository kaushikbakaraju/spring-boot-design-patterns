package com.example.designpatterns.behavioral.visitor.implementation;

import com.example.designpatterns.behavioral.visitor.model.CartItem;
import com.example.designpatterns.behavioral.visitor.model.ShoppingCart;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class TaxVisitor implements CartVisitor {
    @Override
    public BigDecimal visit(CartItem item) {
        BigDecimal taxRate = "FOOD".equals(item.getCategory()) || "BOOKS".equals(item.getCategory())
                ? BigDecimal.ZERO : new BigDecimal("0.08");
        return item.getSubtotal().multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal visitCart(ShoppingCart cart) {
        return cart.getItems().stream().map(this::visit).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String getVisitorName() { return "TaxVisitor"; }
}
