package com.glplayground.graphql_playground.service;

import com.glplayground.graphql_playground.dto.AgeRangeFilter;
import com.glplayground.graphql_playground.dto.Customer;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerService {

    private final Flux<Customer> flux = Flux.just(
            new Customer(1, "Alice", 30, "New York"),
            new Customer(2, "Bob", 25, "Los Angeles"),
            new Customer(3, "Charlie", 35, "Chicago"),
            new Customer(4, "David", 28, "Houston"),
            new Customer(5, "Eve", 22, "Phoenix")
    );

    public Flux<Customer> allCustomers() {
        return flux.onErrorResume(e -> {
            e.printStackTrace();
            return Flux.empty();
        });
    }

    public Mono<Customer> customerById(Integer id){
        return flux.filter(c -> c.getId().equals(id))
                .next();
    }

    public Flux<Customer> nameContains(String name){
        return flux
                .filter(c -> c.getName().contains(name));
    }

    public Flux<Customer> withinAgeRange(AgeRangeFilter filter){
        return flux
                .filter(c -> (filter.getMinAge() == null || c.getAge() >= filter.getMinAge()) &&
                        (filter.getMaxAge() == null || c.getAge() <= filter.getMaxAge()));
    }


}