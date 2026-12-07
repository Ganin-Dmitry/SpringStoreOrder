package pro.sky.springStoreOrderProject.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.springStoreOrderProject.service.BasketService;

import java.util.List;

@RestController
public class BasketController {
    private final BasketService service;

    public BasketController (BasketService service) {
        this.service = service;
    }

    @PostConstruct
    public void setup () {
        System.out.println("Объект конструктор создан");
    }

    @GetMapping("/add")
    public List<Integer> addProduct (@RequestParam (required = false) List<Integer> ids) {

        return service.addProducts(ids);
    }

    @GetMapping("/get")
    public List<Integer> getBasket () {
        return service.getBasket();
    }

}
