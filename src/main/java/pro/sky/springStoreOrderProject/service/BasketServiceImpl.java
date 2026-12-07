package pro.sky.springStoreOrderProject.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import pro.sky.springStoreOrderProject.model.Basket;

import java.util.List;

@Service
public class BasketServiceImpl implements BasketService {
    private final Basket basket;

    public BasketServiceImpl (Basket basket) {
        this.basket = basket;
    }

    @PostConstruct
    public void setup () {
        System.out.println("Объект сервис создан");
    }

    @Override
    public List<Integer> addProducts(List<Integer> ids) {
        return basket.addProducts(ids);
    }

    @Override
    public List<Integer> getBasket() {
        return basket.getBasket();
    }
}
