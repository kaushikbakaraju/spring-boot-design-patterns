package com.example.designpatterns.behavioral.visitor;

import com.example.designpatterns.behavioral.visitor.implementation.*;
import com.example.designpatterns.behavioral.visitor.model.CartItem;
import com.example.designpatterns.behavioral.visitor.model.ShoppingCart;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class VisitorTest {
    private ShoppingCart cart;
    private CartItem electronics;
    private CartItem books;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart("CUST-001");
        electronics = new CartItem(1L, "Laptop", "ELECTRONICS", new BigDecimal("999.99"), 1);
        books = new CartItem(1L, "Java Book", "BOOKS", new BigDecimal("49.99"), 1);
        cart.setItems(Arrays.asList(electronics, books));
    }

    @Test
    void taxVisitorTaxesElectronicsButNotBooks() {
        TaxVisitor visitor = new TaxVisitor();
        BigDecimal electronicsTax = visitor.visit(electronics);
        BigDecimal booksTax = visitor.visit(books);
        assertTrue(electronicsTax.compareTo(BigDecimal.ZERO) > 0);
        assertEquals(BigDecimal.ZERO.setScale(2), booksTax);
    }

    @Test
    void discountVisitorApplies10PercentFor3PlusQuantity() {
        CartItem bulkItem = new CartItem(1L, "Mouse", "ELECTRONICS", new BigDecimal("25.00"), 3);
        DiscountVisitor visitor = new DiscountVisitor();
        BigDecimal discount = visitor.visit(bulkItem);
        assertEquals(new BigDecimal("7.50"), discount);
    }

    @Test
    void discountVisitorNoDiscountBelow3() {
        DiscountVisitor visitor = new DiscountVisitor();
        BigDecimal discount = visitor.visit(electronics);
        assertEquals(BigDecimal.ZERO, discount);
    }

    @Test
    void shippingFreeForOrdersOver100() {
        ShippingVisitor visitor = new ShippingVisitor();
        BigDecimal shipping = visitor.visitCart(cart);
        assertEquals(BigDecimal.ZERO, shipping);
    }
}
