package com.e_wallet.simulation.e_wallet_simulation_backend.member.domain;

import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;

public class Member {

    private String id;
    private String name;
    private String username;
    private String password;
    private List<Wallet> wallets;

    public Member(String id, String name, String username, String password) {

        this.setId(id);
        this.setName(name);
        this.setUsername(username);
        this.setPassword(password);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id cant be null or blank in user");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name cant be null or blank in user");
        }
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username cant be null or blank in user");
        }
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("password cant be null or blank in user");
        }
        this.password = password;
    }

    public List<Wallet> getWallets() {
        return wallets;
    }

    public void setWallets(List<Wallet> wallets) {
        if (wallets == null) {
            throw new IllegalArgumentException("wallets cant be null in member");
        }
        this.wallets = wallets;
    }

}
