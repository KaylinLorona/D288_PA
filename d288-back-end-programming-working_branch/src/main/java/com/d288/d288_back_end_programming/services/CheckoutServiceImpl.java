package com.d288.d288_back_end_programming.services;

import com.d288.d288_back_end_programming.dao.CartRepository;
import com.d288.d288_back_end_programming.dao.CustomerRepository;
import com.d288.d288_back_end_programming.entities.Cart;
import com.d288.d288_back_end_programming.entities.CartItem;
import com.d288.d288_back_end_programming.entities.Customer;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static com.d288.d288_back_end_programming.entities.StatusType.ordered;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private CustomerRepository customerRepository;


    public CheckoutServiceImpl(CartRepository cartRepository, CustomerRepository customerRepository) {
        this.cartRepository = cartRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        // retrieve the cart info
        Cart cart = purchase.getCart();

        // populate order with cartItems
        Set<CartItem> cartItem = purchase.getCartItems();

        // generate tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();

        if (cart.getCartItem() != null) {
            cartItem.forEach(item -> {
                cart.add(item);
                item.setCart(cart);
            });
        } else {
            cart.setCartItem(new HashSet<>());
        }

        // Set tracking number for cart
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // set order status
        cart.setStatus(ordered);

        //customer.add(cart);

        // save to database
        cartRepository.save(cart);

        // return a response
        return new PurchaseResponse(orderTrackingNumber);

    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}
