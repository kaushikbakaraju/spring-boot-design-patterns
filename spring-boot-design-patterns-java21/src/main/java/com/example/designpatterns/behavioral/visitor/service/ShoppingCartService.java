package com.example.designpatterns.behavioral.visitor.service;

import com.example.designpatterns.behavioral.visitor.dao.CartItemRepository;
import com.example.designpatterns.behavioral.visitor.dao.ShoppingCartRepository;
import com.example.designpatterns.behavioral.visitor.implementation.*;
import com.example.designpatterns.behavioral.visitor.model.CartItem;
import com.example.designpatterns.behavioral.visitor.model.ShoppingCart;
import com.example.designpatterns.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ShoppingCartService {
    private final ShoppingCartRepository cartRepo;
    private final CartItemRepository itemRepo;
    private final TaxVisitor taxVisitor = new TaxVisitor();
    private final DiscountVisitor discountVisitor = new DiscountVisitor();
    private final ShippingVisitor shippingVisitor = new ShippingVisitor();

    public ShoppingCartService(ShoppingCartRepository cartRepo, CartItemRepository itemRepo) {
        this.cartRepo = cartRepo; this.itemRepo = itemRepo;
    }

    @PostConstruct
    public void seed() {
        if (cartRepo.count() == 0) {
            ShoppingCart cart = cartRepo.save(new ShoppingCart("CUST-001"));
            itemRepo.save(new CartItem(cart.getId(), "Laptop", "ELECTRONICS", new BigDecimal("999.99"), 1));
            itemRepo.save(new CartItem(cart.getId(), "Mouse", "ELECTRONICS", new BigDecimal("29.99"), 3));
            itemRepo.save(new CartItem(cart.getId(), "Java Book", "BOOKS", new BigDecimal("49.99"), 1));
        }
    }

    public ShoppingCart getCart(Long cartId) {
        ShoppingCart cart = cartRepo.findById(cartId).orElseThrow(() -> new NotFoundException("Cart not found: " + cartId));
        List<CartItem> items = itemRepo.findByCartId(cartId);
        cart.setItems(items);

        BigDecimal subtotal = items.stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal tax = taxVisitor.visitCart(cart);
        BigDecimal discount = discountVisitor.visitCart(cart);
        BigDecimal shipping = shippingVisitor.visitCart(cart);

        cart.setSubtotal(subtotal);
        cart.setTax(tax);
        cart.setDiscount(discount);
        cart.setShipping(shipping);
        cart.setTotal(subtotal.add(tax).subtract(discount).add(shipping));
        return cart;
    }

    @Transactional
    public ShoppingCart createCart(String customerId) {
        ShoppingCart cart = cartRepo.save(new ShoppingCart(customerId));
        return cart;
    }

    @Transactional
    public CartItem addItem(Long cartId, CartItem item) {
        cartRepo.findById(cartId).orElseThrow(() -> new NotFoundException("Cart not found: " + cartId));
        item = new CartItem(cartId, item.getProductName(), item.getCategory(), item.getUnitPrice(), item.getQuantity());
        return itemRepo.save(item);
    }

    public List<ShoppingCart> findAllCarts() {
        return cartRepo.findAll();
    }
}
