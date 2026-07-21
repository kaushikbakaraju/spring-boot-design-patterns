package com.example.designpatterns.behavioral.visitor.implementation;

import com.example.designpatterns.behavioral.visitor.model.CartItem;
import com.example.designpatterns.behavioral.visitor.model.ShoppingCart;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class DiscountVisitor implements CartVisitor {
    @Override
    public BigDecimal visit(CartItem item) {
        if (item.getQuantity() >= 3) {
            return item.getSubtotal().multiply(new BigDecimal("0.10")).setScale(2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    @Override
    public BigDecimal visitCart(ShoppingCart cart) {
        return cart.getItems().stream().map(this::visit).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String getVisitorName() { return "DiscountVisitor (10% off for qty >= 3)"; }
}
