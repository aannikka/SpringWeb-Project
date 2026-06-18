package app.controller;

import app.exception.ExistIdException;
import app.exception.NotFoundException;
import app.model.Order;
import app.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderRepository orderRepository;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Order findById(@PathVariable("id") Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order with id=%d not found".formatted(id)));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Order save(@RequestBody Order order) {
        if(order.getId() != null) {
            throw new ExistIdException("Can not save order with existing id=%d".formatted(order.getId()));
        }
        System.out.println(order);
        return orderRepository.save(order);
    }
}
