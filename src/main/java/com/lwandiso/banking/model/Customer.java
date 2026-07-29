package com.lwandiso.banking.model;

import java.util.Objects;

/**
 * Represents a bank customer. A customer can hold one or more accounts.
 */
public class Customer {

    private final int id;
    private String fullName;
    private String email;

    public Customer(int id, String fullName, String email) {
        this.id = id;
        this.fullName = validateName(fullName);
        this.email = validateEmail(email);
    }

    private String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be blank");
        }
        return name.trim();
    }

    private String validateEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Customer email is invalid: " + email);
        }
        return email.trim().toLowerCase();
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = validateName(fullName);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = validateEmail(email);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer customer = (Customer) o;
        return id == customer.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", fullName='" + fullName + "', email='" + email + "'}";
    }
}
