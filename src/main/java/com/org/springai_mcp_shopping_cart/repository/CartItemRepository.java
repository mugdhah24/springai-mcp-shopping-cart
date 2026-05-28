package com.org.springai_mcp_shopping_cart.repository;

import com.org.springai_mcp_shopping_cart.entity.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends MongoRepository<CartItem,String> {
    public void deleteProductByProductId(String productId);
    public CartItem findProductByProductId(String productId) ;
}
