package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto;

import java.math.BigDecimal;
import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity.TransactionJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.shared.domain.WalletStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
public class WalletInsertRequest {

    private String id;

    private BigDecimal balance;

    private WalletStatus walletStatus;

    private Member walletOwner;

    private List<TransactionJpaEntity> transactions;

    public WalletInsertRequest(BigDecimal balance, Member walletOwner) {
        this.balance = balance;
        this.walletOwner = walletOwner;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setWalletOwner(Member walletOwner) {
        this.walletOwner = walletOwner;
    }

}