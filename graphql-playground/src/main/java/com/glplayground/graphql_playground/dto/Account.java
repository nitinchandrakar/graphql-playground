package com.glplayground.graphql_playground.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
public class Account {
    private UUID id;
    private Integer amount;
    private String accountType;

    public Account() {
        this.id = UUID.randomUUID();
        this.amount = 100; // Default amount
        this.accountType = "SAVINGS"; // Default account type
    }

    public Account(UUID uuid, int i, Object type) {
        this.id = uuid;
        this.amount = i;
        this.accountType = (String) type;
    }

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
