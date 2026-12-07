package pro.sky.springStoreOrderProject.service;

import java.util.List;

public interface BasketService {
    List<Integer> addProducts(List<Integer> ids);
    List<Integer> getBasket();
}
