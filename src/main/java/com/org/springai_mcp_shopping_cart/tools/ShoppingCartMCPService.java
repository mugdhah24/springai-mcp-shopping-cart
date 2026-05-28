package com.org.springai_mcp_shopping_cart.tools;

import com.org.springai_mcp_shopping_cart.entity.CartItem;
import com.org.springai_mcp_shopping_cart.repository.CartItemRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class ShoppingCartMCPService {

    CartItemRepository cartItemRepository;

    public ShoppingCartMCPService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    //
    private static final Map<String,Double> PRODUCTS = Map.of(
            "iphone 15 pro",524.1,
            "one plus",645.25,
            "washing machine",46.0
    );

    //tools

    @Tool(name = "addToCart",description ="Add product to the cart.If product already exists it updates the quantity")
    public String addToCart(@ToolParam(description = "Name of the product")  String productName,@ToolParam(description = "Quantity of the product")  int quantity) {
            if(!PRODUCTS.containsKey(productName)) {
                return "product not found";
            }
            double price = PRODUCTS.get(productName);

           CartItem cartItem= cartItemRepository.findProductByProductId(productName);

           if(Objects.isNull(cartItem)) {
               cartItem = new CartItem();
               cartItem.setProductId(productName);
               cartItem.setProductName(productName);
               cartItem.setQuantity(quantity);
           }else  {
               cartItem.setQuantity(cartItem.getQuantity() + quantity);
           }
            cartItem.setPrice(cartItem.getQuantity() * price);

           cartItemRepository.save(cartItem);
           return "success";
    }

    @Tool(name = "removeFromCart",description ="Remove product from shopping cart if it exists")
    public String removeFromCart(@ToolParam(description = "Name of the product to be removed")  String productName) {

        CartItem cartItem= cartItemRepository.findProductByProductId(productName);
        if(Objects.isNull(cartItem)) {
            return "product not found in cart";
        }else {
            cartItemRepository.deleteProductByProductId(productName);
        }
        return "successfully removed from cart";
    }

    @Tool(name = "getCart",description ="Get all the cart items or products from the cart")
    public List<CartItem> getCart(@ToolParam(description = "Name of the product") String productName) {
        return cartItemRepository.findAll();
    }

    @Tool(name = "getCartTotalPrice",description ="Get the total price of products in cart ")
    public double getCartTotal(@ToolParam(description = "Name of the product") String productName) {
        return cartItemRepository.findAll().stream()
                    .mapToDouble(CartItem::getPrice).sum();
    }

}
