package app.repository;

import app.exception.ExistIdException;
import app.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {
    private List<Order> orders = new ArrayList<>();
    private Long currentId = 1L;

    public Optional<Order> findById(Long id) {
        return  orders.stream().
                filter(order -> order.getId().equals(id))
                .findFirst();
    }

    public List<Order> findAll() {
        return orders;
    }

    public Order save(Order order) {
        if(order.getId() == null) {
            order.setId(currentId++);
        } else {
            boolean isExist = orders.stream().anyMatch(o -> o.getId().equals(order.getId()));
            if (isExist) {
                throw new ExistIdException("Order with id=%d already exists".formatted(order.getId()));
            }
        }
        orders.add(order);
        return order;
    }
}
