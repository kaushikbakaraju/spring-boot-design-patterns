package com.example.designpatterns.behavioral.visitor.implementation;

import com.example.designpatterns.behavioral.visitor.model.CartItem;
import com.example.designpatterns.behavioral.visitor.model.ShoppingCart;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class ShippingVisitor implements CartVisitor {
    private static final BigDecimal FREE_SHIPPING_THRESHOLD = new BigDecimal("100.00");
    private static final BigDecimal BASE_SHIPPING = new BigDecimal("9.99");

    @Override
    public BigDecimal visit(CartItem item) { return BigDecimal.ZERO; }

    @Override
    public BigDecimal visitCart(ShoppingCart cart) {
        BigDecimal subtotal = cart.getItems().stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        return subtotal.compareTo(FREE_SHIPPING_THRESHOLD) >= 0 ? BigDecimal.ZERO : BASE_SHIPPING;
    }

    @Override
    public String getVisitorName() { return "ShippingVisitor (free over $100)"; }
}
