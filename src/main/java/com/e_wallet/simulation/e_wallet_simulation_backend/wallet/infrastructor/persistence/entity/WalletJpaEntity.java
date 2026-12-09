package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.entity;

import java.math.BigDecimal;
import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.entity.MemberJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity.TransactionJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.shared.domain.WalletStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "wallet")
@Getter
@Setter
public class WalletJpaEntity {

    @Id
    private String id;

    private BigDecimal balance;

    @Column(name = "wallet_status")
    @Enumerated(value = EnumType.STRING)
    private WalletStatus walletStatus;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id", name = "wallet_owner")
    private MemberJpaEntity walletOwner;

    @OneToMany(mappedBy = "destinationId", fetch = FetchType.LAZY)
    private List<TransactionJpaEntity> transactions;

    public WalletJpaEntity(String id, BigDecimal balance, WalletStatus walletStatus, MemberJpaEntity walletOwner) {

        this.id = id;
        this.balance = balance;
        this.walletStatus = walletStatus;
        this.walletOwner = walletOwner;
    }

    public WalletJpaEntity() {
    }

}
