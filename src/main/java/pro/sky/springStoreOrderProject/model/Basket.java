package pro.sky.springStoreOrderProject.model;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Component
@SessionScope
public class Basket {
    private final List<Integer> productList;

    public Basket () {
        this.productList = new ArrayList<>();
    }

    @PostConstruct
    public void setup () {
        System.out.println("Объект корзина создан");
    }

    public List<Integer> addProducts(List<Integer> ids) {
        for (int i = 0; i < ids.size(); i++) {
            productList.add(ids.get(i));
        }
        return ids;
    }

    public List<Integer> getBasket () {
        return productList;
    }
}
