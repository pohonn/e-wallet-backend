package com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.domain.Ledger;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.shared.domain.TransactionStatus;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;

public class Transaction {

    private String transactionNo;
    private BigDecimal amount;
    private Wallet destinationId;
    private Wallet sourceId;
    private LocalDate date;
    private TransactionStatus transactionStatus;
    private List<Ledger> ledgers;

    public Transaction(String transactionNo, BigDecimal amount, Wallet destinationId, Wallet sourceId, LocalDate date,
            TransactionStatus transactionStatus) {

        this.setTransactionNo(transactionNo);
        this.setAmount(amount);
        this.setDestinationId(destinationId);
        this.setSourceId(sourceId);
        this.setDate(date);
        this.setTransactionStatus(transactionStatus);
    }

    public String getTransactionNo() {
        return transactionNo;
    }

    public void setTransactionNo(String transactionNo) {
        if (transactionNo == null || transactionNo.isBlank()) {
            throw new IllegalArgumentException("transaction number cant be null or blank in transaction");
        }
        this.transactionNo = transactionNo;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amoount cant bellow then 0 in transaction");
        }
        this.amount = amount;
    }

    public Wallet getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(Wallet destinationId) {
        if (destinationId == null || destinationId.getId().isBlank()) {
            throw new IllegalArgumentException("destination id cant be null in transaction");
        }
        this.destinationId = destinationId;
    }

    public Wallet getSourceId() {
        return sourceId;
    }

    public void setSourceId(Wallet sourceId) {
        if (sourceId == null || sourceId.getId().isBlank()) {
            throw new IllegalArgumentException("source id cant be null in transaction");
        }
        this.sourceId = sourceId;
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

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        if (transactionStatus == null) {
            throw new IllegalArgumentException("transaction status cant be null in transaction");
        }
        this.transactionStatus = transactionStatus;
    }

    public List<Ledger> getLedgers() {
        return ledgers;
    }

    public void setLedgers(List<Ledger> ledgers) {
        if (ledgers == null) {
            throw new IllegalArgumentException("ledgers cant be null in transaction");
        }
        this.ledgers = ledgers;
    }

}
