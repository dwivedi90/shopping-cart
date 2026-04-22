package com.equal.shopping_cart;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PriceService {
    private static final String BASE_URL = "https://equalexperts.github.io/backend-take-home-test-data/";

    public double getPrice(String productName) {
        RestTemplate restTemplate = new RestTemplate();
        String url = BASE_URL + productName + ".json";
        ProductPriceResponse response = restTemplate.getForObject(url, ProductPriceResponse.class);
        return response.getPrice();
    }
}
