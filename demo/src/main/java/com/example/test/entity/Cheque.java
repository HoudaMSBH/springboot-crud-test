package com.example.test.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cheques")
public class Cheque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountNumber;
    private String chequeType;
    private String email;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User client;

    public enum Status {
        PENDING, APPROVED, REFUSED, COMMANDE, PRET, REMIS
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getChequeType() { return chequeType; }
    public void setChequeType(String chequeType) { this.chequeType = chequeType; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public User getClient() { return client; }
    public void setClient(User client) { this.client = client; }
}
