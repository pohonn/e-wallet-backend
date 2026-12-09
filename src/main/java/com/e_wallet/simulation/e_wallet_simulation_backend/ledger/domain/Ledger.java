package com.e_wallet.simulation.e_wallet_simulation_backend.ledger.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.shared.domain.TypeLedger;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain.Transaction;

public class Ledger {

    private String id;
    private BigDecimal amount;
    private BigDecimal balanceBefore;
    private BigDecimal balanceAfter;
    private TypeLedger typeLedger;
    private LocalDate date;
    private Transaction transaction;

    public Ledger(String id, BigDecimal amount, BigDecimal balanceBefore, BigDecimal balanceAfter,
            TypeLedger typeLedger, LocalDate date, Transaction transaction) {

        this.setId(id);
        this.setAmount(amount);
        this.setBalanceBefore(balanceBefore);
        this.setBalanceAfter(balanceAfter);
        this.setTypeLedger(typeLedger);
        this.setTransaction(transaction);
        this.setDate(date);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id cant be null or blcnk in ledger");
        }
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("amount cant below than 0 in ledger");
        }
        this.amount = amount;
    }

    public BigDecimal getBalanceBefore() {
        return balanceBefore;
    }

    public void setBalanceBefore(BigDecimal balanceBefore) {
        if (balanceBefore.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("balance before cant below than 0 in ledger");
        }
        this.balanceBefore = balanceBefore;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    public void setBalanceAfter(BigDecimal balanceAfter) {
        if (balanceAfter.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("balance after cant below than 0 in ledger");
        }
        this.balanceAfter = balanceAfter;
    }

    public TypeLedger getTypeLedger() {
        return typeLedger;
    }

    public void setTypeLedger(TypeLedger typeLedger) {
        if (typeLedger == null) {
            throw new IllegalArgumentException("type ledger cant be null in ledger");
        }
        this.typeLedger = typeLedger;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public void setTransaction(Transaction transaction) {
        if (transaction == null || transaction.getTransactionNo().isBlank()) {
            throw new IllegalArgumentException("transaaction cant be null in ledger");
        }
        this.transaction = transaction;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("date have passed cant be setting in transaction");
        }
        this.date = date;
    }

}
