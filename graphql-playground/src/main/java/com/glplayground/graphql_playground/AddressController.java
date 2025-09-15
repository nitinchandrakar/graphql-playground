package com.glplayground.graphql_playground;

import com.glplayground.graphql_playground.dto.Address;
import com.glplayground.graphql_playground.dto.Customer;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

@Controller
public class AddressController {
    @SchemaMapping
    public Mono<Address> address(Customer customer) {
        return Mono.just(new Address(customer.getName() + "123 Main St", customer.getName() +"Springfield"));
    }

}
