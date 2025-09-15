package com.glplayground.graphql_playground.service;

import com.glplayground.graphql_playground.dto.Customer;
import com.glplayground.graphql_playground.dto.CustomerOrderDto;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuples;
import reactor.util.function.Tuple2;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class OrderService {
    private final Map<String, List<CustomerOrderDto>> map = Map.of(
            "David", List.of(
                    new CustomerOrderDto(java.util.UUID.randomUUID(), "Order 1"),
                    new CustomerOrderDto(java.util.UUID.randomUUID(), "Order 2")
            ),
            "Charlie", List.of(
                    new CustomerOrderDto(java.util.UUID.randomUUID(), "Order 3")
            )
    );

    public Flux<CustomerOrderDto> orderByCustomerName(String name) {
        return Flux.fromIterable(map.getOrDefault(name, List.of()));
    }

    public Flux<List<CustomerOrderDto>> orderByCustomerNames(List<String> names) {
        return Flux.fromIterable(names)
                .flatMapSequential(this::fetchOrders);
        // Here we are using flatMapSequential to maintain the order of the input names
    }

    // some source
    private Mono<List<CustomerOrderDto>> fetchOrders(String name) {
        // Simulate fetching orders from a data source
        return Mono.just(map.getOrDefault(name, List.of())).
                delayElement(Duration.ofMillis(ThreadLocalRandom.current().nextInt(100, 500)));
    }

    public Mono<Map<Customer, List<CustomerOrderDto>>> fetchOrdersAsMap(List<Customer> customers){
        return Flux.fromIterable(customers)
                .map(c -> Tuples.of(c, map.getOrDefault(c.getName(), Collections.emptyList())))
                .collectMap(
                        Tuple2::getT1,
                        Tuple2::getT2
                );
    }

}
