package com.kashif.ecommerce.service.impl;

import com.kashif.ecommerce.domain.entity.Cart;
import com.kashif.ecommerce.domain.entity.CartItem;
import com.kashif.ecommerce.domain.entity.Product;
import com.kashif.ecommerce.domain.entity.User;
import com.kashif.ecommerce.dto.response.CartResponse;
import com.kashif.ecommerce.exception.NoStockException;
import com.kashif.ecommerce.exception.NotFoundException;
import com.kashif.ecommerce.exception.ResourceAlreadyExist;
import com.kashif.ecommerce.mapper.CartMapper;
import com.kashif.ecommerce.repository.CartItemRepository;
import com.kashif.ecommerce.repository.CartRepository;
import com.kashif.ecommerce.repository.ProductRepository;
import com.kashif.ecommerce.repository.UserRepository;
import com.kashif.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartMapper cartMapper;


    @Override
    public CartResponse getCart(String email) {
        Cart cart = cartRepository.findCartByUserEmail(email);
        return cartMapper.cartToCartResponse(cart);
    }

    @Override
    public CartResponse createCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (user.getCart() != null) 
            throw new ResourceAlreadyExist("User already has cart");
        
        Cart cart = new Cart();
        cart.setUser(user);
        return cartMapper.cartToCartResponse(cartRepository.save(cart));
    }

    @Transactional
    @Override
    public CartResponse addItemToCart(Long cartId, Long productId, int quantity){
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new NotFoundException("Cart not found"));
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        if(quantity <= 0)
            throw new IllegalArgumentException("Quantity should be greater than 0");

        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cartId, productId)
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

    @Transactional
    @Override
    public CartResponse updateCart(Long cartId, Long productId, int quantity) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new NotFoundException("Cart not found"));
        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cartId, productId)
                .orElseThrow(() -> new NotFoundException("Product not found in specified cart"));
        if(quantity < 0)
            throw new IllegalArgumentException("Quantity can't be negative");
        List<CartItem> cartItems = cart.getCartItems();
        if(quantity == 0){
            cartItems.remove(cartItem);
        }else{
            validateStock(cartItem.getProduct(), quantity);
            cartItem.setQuantity(quantity);
            cartItem.setTotalPrice(cartItem.getUnitPrice().multiply(BigDecimal.valueOf(quantity)));
        }
        calculateTotalCartAmount(cart);
        return cartMapper.cartToCartResponse(cart);
    }

    @Override
    public void clearCart(Long cartId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new NotFoundException("Cart not found"));
        List<CartItem> cartItems = cart.getCartItems();
        if(cartItems.isEmpty())
            throw new NotFoundException("Cart already empty");
        cartItems.clear();
    }
}
