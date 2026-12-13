package com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto;

import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class MemberInsertRequest {

    private String id;
    private String name;
    private String username;
    private String password;
    private List<Wallet> wallets;

    public MemberInsertRequest(String name, String username, String password) {
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public List<Wallet> getWallets() {
        return wallets;
    }
}