package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase;

import java.util.UUID;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port.MemberRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.port.WalletRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletInsertRequest;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletResponse;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.shared.domain.WalletStatus;

public class WalletInsertUseCase {

    private WalletRepository walletRepository;
    private MemberRepository memberRepository;

    public WalletInsertUseCase(WalletRepository walletRepository, MemberRepository memberRepository) {
        this.walletRepository = walletRepository;
        this.memberRepository = memberRepository;
    }

    public WalletResponse execute(WalletInsertRequest walletInsert) {

        String id = "WLLT-" + UUID.randomUUID().toString().substring(0, 7)
                .replace("-", "");

        // VALIDATE IF ID MEMBER EXIST OR NOT
        memberRepository.findById(walletInsert.getWalletOwner().getId());

        Wallet insert = walletRepository.insert(new Wallet(id, walletInsert.getBalance(),
                WalletStatus.ACTIVE, walletInsert.getWalletOwner()));

        return WalletResponse.builder()
                .id(insert.getId())
                .balance(insert.getBalance())
                .walletStatus(insert.getWalletStatus())
                .walletOwner(insert.getWalletOwner())
                .build();

    }

}