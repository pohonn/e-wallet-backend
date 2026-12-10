package com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.entity;

import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.entity.WalletJpaEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "member")
@Getter
@Setter
public class MemberJpaEntity {

    @Id
    private String id;

    private String name;

    private String username;

    private String password;

    @OneToMany(mappedBy = "walletOwner", fetch = FetchType.LAZY)
    private List<WalletJpaEntity> wallets;

    public MemberJpaEntity(String id, String name, String username, String password) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public MemberJpaEntity() {
    }

}
