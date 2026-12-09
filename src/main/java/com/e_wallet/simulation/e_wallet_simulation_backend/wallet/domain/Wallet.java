package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain;

import java.math.BigDecimal;
import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain.Transaction;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.shared.domain.WalletStatus;

public class Wallet {

    private String id;
    private BigDecimal balance;
    private WalletStatus walletStatus;
    private Member walletOwner;
    private List<Transaction> transactions;

    public Wallet(String id, BigDecimal balance, WalletStatus walletStatus, Member walletOwner) {

        this.setId(id);
        this.setBalance(balance);
        this.setWalletStatus(walletStatus);
        this.setWalletOwner(walletOwner);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id cant be null or blank in wallet");
        }
        this.id = id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        if (balance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("balance cant bellow than 0 in wallet");
        }
        this.balance = balance;
    }

    public WalletStatus getWalletStatus() {
        return walletStatus;
    }

    public void setWalletStatus(WalletStatus walletStatus) {
        if (walletStatus == null) {
            throw new IllegalArgumentException("wallet status cant be null in wallet");
        }
        this.walletStatus = walletStatus;
    }

    public Member getWalletOwner() {
        return walletOwner;
    }

    public void setWalletOwner(Member walletOwner) {

        if (walletOwner == null || walletOwner.getId().isBlank()) {
            throw new IllegalArgumentException("wallet owner cant be null in wallet");
        }

        this.walletOwner = walletOwner;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {

        if (transactions == null) {
            throw new IllegalArgumentException("transactions in wallet cant be null");
        }
        this.transactions = transactions;
    }
}
