package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.port.WalletRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletResponse;

public class WalletFindByIdUseCase {

    private WalletRepository walletRepository;

    public WalletFindByIdUseCase(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public WalletResponse execute(String idWallet) {

        if (idWallet.isBlank()) {
            throw new RuntimeException("id wallet is blank in WalletFindByIdUseCase");
        }
        Wallet exist = walletRepository.findById(idWallet);

        return WalletResponse.builder()
                .id(exist.getId())
                .balance(exist.getBalance())
                .walletStatus(exist.getWalletStatus())
                .walletOwner(exist.getWalletOwner())
                .build();
    }
}