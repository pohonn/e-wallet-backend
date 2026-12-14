package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto;

import java.math.BigDecimal;
import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity.TransactionJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.shared.domain.WalletStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WalletRequest {

    private String id;

    private BigDecimal balance;

    private WalletStatus walletStatus;

    private Member walletOwner;

    private List<TransactionJpaEntity> transactions;
}