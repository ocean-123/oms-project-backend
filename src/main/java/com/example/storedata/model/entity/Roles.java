package com.example.storedata.model.entity;

public enum Roles {
    ADMIN, EMPLOYEE, COUNSELOR, ACCOUNT;

    public String getRoleName() {
        return "ROLE_" + this.name();
    }
}
