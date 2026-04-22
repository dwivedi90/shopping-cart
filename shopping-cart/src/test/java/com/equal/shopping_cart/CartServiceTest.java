package com.equal.shopping_cart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CartServiceTest {
    @Test
    void testCartCalculations() {
        PriceService mockPriceService = new PriceService() {
            @Override
            public double getPrice(String product) {
                if (product.equals("cornflakes")) return 2.52;
                if (product.equals("weetabix")) return 9.98;
                return 0.0;
            }
        };
        CartService cartService = new CartService(mockPriceService);

        cartService.addProduct("cornflakes", 1);
        cartService.addProduct("cornflakes", 1);
        cartService.addProduct("weetabix", 1);

        assertEquals(15.02, cartService.getSubtotal(), 0.01);
        assertEquals(1.88, cartService.getTax(), 0.01);
        assertEquals(16.90, cartService.getTotal(), 0.01);
    }
}
