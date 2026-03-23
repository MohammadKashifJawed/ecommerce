package com.kashif.ecommerce.service.impl;

import com.kashif.ecommerce.domain.entity.Cart;
import com.kashif.ecommerce.domain.entity.CartItem;
import com.kashif.ecommerce.domain.entity.Product;
import com.kashif.ecommerce.domain.entity.User;
import com.kashif.ecommerce.dto.response.CartResponse;
import com.kashif.ecommerce.exception.NoStockException;
import com.kashif.ecommerce.exception.NotFoundException;
import com.kashif.ecommerce.mapper.CartMapper;
import com.kashif.ecommerce.repository.CartItemRepository;
import com.kashif.ecommerce.repository.CartRepository;
import com.kashif.ecommerce.repository.ProductRepository;
import com.kashif.ecommerce.repository.UserRepository;
import com.kashif.ecommerce.service.CartItemService;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final CartMapper cartMapper;

    @Override
    public CartResponse addItemToCart(Long userId, Long productId, int quantity){

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new NotFoundException("User not found"));
        
        Cart cart = user.getCart();
        if(cart == null) {
            cart = createCartIfNotExist(user);
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        if(quantity <= 0)
            throw new IllegalArgumentException("Quantity should be greater than 0");

        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), productId)
                .orElse(null);

        if(cartItem != null){
            int newQuantity = quantity + cartItem.getQuantity();
            validateStock(product, newQuantity);
            cartItem.setQuantity(newQuantity);
            cartItem.setTotalPrice(cartItem.getUnitPrice().multiply(BigDecimal.valueOf(newQuantity)));
            cartItemRepository.save(cartItem);
        }else{
            validateStock(product, quantity);
            CartItem item = new CartItem();
            item.setQuantity(quantity);
            item.setProduct(product);
            item.setCart(cart);
            item.setUnitPrice(product.getPrice());
            item.setTotalPrice(product.getPrice().multiply(BigDecimal.valueOf(quantity)));
            cartItemRepository.save(item);
            cart.getCartItems().add(item);
        }
        calculateTotalCartAmount(cart);
        return cartMapper.cartToCartResponse(cart);
    }

    public Cart createCartIfNotExist(User user){
        Cart cart = new Cart();
        cart.setUser(user);
        return cartRepository.save(cart);
    }

    private void validateStock(Product product, int requestedQty) {
        if (requestedQty > product.getStock()) {
            throw new NoStockException(
                    "Only " + product.getStock() + " items available in stock"
            );
        }
    }

    private void calculateTotalCartAmount(Cart cart){
        BigDecimal total = cart.getCartItems().stream()
                .map(CartItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotalAmount(total);
    }

}
