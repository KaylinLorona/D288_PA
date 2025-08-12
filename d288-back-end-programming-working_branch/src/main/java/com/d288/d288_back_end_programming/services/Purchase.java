package com.d288.d288_back_end_programming.services;

import com.d288.d288_back_end_programming.entities.Cart;
import com.d288.d288_back_end_programming.entities.CartItem;
import com.d288.d288_back_end_programming.entities.Customer;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;


@Getter
@Setter
public class Purchase {

    private Customer customer;

    private Cart cart;

    private Set<CartItem> cartItems;

}
