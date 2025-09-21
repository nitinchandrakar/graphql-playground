package com.glplayground.graphql_playground;

import com.glplayground.graphql_playground.dto.AgeRangeFilter;
import com.glplayground.graphql_playground.dto.Customer;
import com.glplayground.graphql_playground.dto.CustomerOrderDto;
import com.glplayground.graphql_playground.service.CustomerService;
import com.glplayground.graphql_playground.service.OrderService;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.DataFetchingFieldSelectionSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import org.yaml.snakeyaml.util.Tuple;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Controller
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @Autowired
    private OrderService orderService;

//    @SchemaMapping(typeName = "Query")
//    public Flux<Customer> customers() {
//        return this.customerService.allCustomers();
//    }

//    @QueryMapping
//    public Flux<Customer> customers() {
//        return this.customerService.allCustomers();
//    }

    // Data fetching selection set
//    @QueryMapping
//    public Flux<Customer> customers(DataFetchingFieldSelectionSet selectionSet) {
//        System.out.println("Requested fields: " + selectionSet.getFields());
//
//        return this.customerService.allCustomers();
//    }

    // Data fetching environment

    @QueryMapping
    public Flux<Customer> customers(DataFetchingEnvironment environment) {
        System.out.println("Requested fields: " + environment.getDocument());
        return this.customerService.allCustomers();
    }

    @QueryMapping
    public Mono<Customer> customerById(@Argument Integer id) {
        return this.customerService.customerById(id);
    }

    @QueryMapping
    public Flux<Customer> customersNameContains(@Argument String name) {
        return this.customerService.nameContains(name);
    }

    @QueryMapping
    public Flux<Customer> customersByAgeRange(@Argument AgeRangeFilter filter) {
        return this.customerService.withinAgeRange(filter);
    }

//    @SchemaMapping(typeName = "Customer")
//    public Flux<CustomerOrderDto> orders(Customer customer, @Argument Integer limit) {
//        return this.orderService.orderByCustomerName(customer.getName())
//                .take(limit == null ? Integer.MAX_VALUE : limit);
//    }

    // Fix N+1 Problem
//    @BatchMapping(typeName = "Customer")
//    public Flux<List<CustomerOrderDto>> orders(List<Customer> customers) {
//       return this.orderService.orderByCustomerNames(
//               customers.stream().map(Customer::getName).toList()
//       );
//    }

    @BatchMapping(typeName = "Customer")
    public Mono<Map<Customer, List<CustomerOrderDto>>> orders(List<Customer> list){
        System.out.println("Orders method invoked for " + list);
        return this.orderService.fetchOrdersAsMap(list);
    }

//    @SchemaMapping(typeName = "Customer")
//    public Mono<Integer> age(){
//        return Mono.just( IntStream.range(1, 100).findAny().orElse(0));
//    }

}
