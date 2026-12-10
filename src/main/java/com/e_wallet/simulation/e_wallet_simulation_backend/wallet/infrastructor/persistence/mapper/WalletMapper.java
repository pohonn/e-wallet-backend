package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.mapper;

import org.springframework.stereotype.Component;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.mapper.MemberMapper;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.entity.WalletJpaEntity;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WalletMapper {

    private final MemberMapper memberMapper;

    public Wallet toDomain(WalletJpaEntity walletJpa) {

        Wallet wallet = new Wallet(walletJpa.getId(), walletJpa.getBalance(), walletJpa.getWalletStatus(),
                memberMapper.toDomain(walletJpa.getWalletOwner()));
        return wallet;
    }

    public WalletJpaEntity toJpaEntity(Wallet wallet) {

        WalletJpaEntity walletJpa = new WalletJpaEntity(wallet.getId(), wallet.getBalance(),
                wallet.getWalletStatus(), memberMapper.toJpaEntity(wallet.getWalletOwner()));
        return walletJpa;
    }

}
