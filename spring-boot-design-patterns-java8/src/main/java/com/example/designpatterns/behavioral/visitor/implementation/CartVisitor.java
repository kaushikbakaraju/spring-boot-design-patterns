package com.example.designpatterns.behavioral.visitor.implementation;

import com.example.designpatterns.behavioral.visitor.model.CartItem;
import com.example.designpatterns.behavioral.visitor.model.ShoppingCart;
import java.math.BigDecimal;

public interface CartVisitor {
    BigDecimal visit(CartItem item);
    BigDecimal visitCart(ShoppingCart cart);
    String getVisitorName();
}
