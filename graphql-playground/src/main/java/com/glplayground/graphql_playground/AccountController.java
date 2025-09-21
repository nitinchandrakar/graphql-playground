package com.glplayground.graphql_playground;

import com.glplayground.graphql_playground.dto.Account;
import com.glplayground.graphql_playground.dto.Customer;
import graphql.schema.DataFetchingFieldSelectionSet;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Controller
public class AccountController {
//    @SchemaMapping
//    public Mono<Account> account(Customer customer){
//
//        String accountType = ThreadLocalRandom.current().nextBoolean() ? "SAVINGS" : "CHECKING";
//        return Mono.just(new Account(
//                UUID.randomUUID(),
//                ThreadLocalRandom.current().nextInt(1, 1000),
//                accountType
//        ));
//    }

    @SchemaMapping
    public Mono<Account> account(Customer customer, DataFetchingFieldSelectionSet selectionSet){

        System.out.println("Requested fields: " + selectionSet.getFields());

        String accountType = ThreadLocalRandom.current().nextBoolean() ? "SAVINGS" : "CHECKING";
        return Mono.just(new Account(
                UUID.randomUUID(),
                ThreadLocalRandom.current().nextInt(1, 1000),
                accountType
        ));
    }
}
