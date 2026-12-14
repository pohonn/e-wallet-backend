package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.port.WalletRepository;

public class WalletRemoveUseCase {

    private WalletRepository walletRepository;

    public WalletRemoveUseCase(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public void execute(String id) {
        if (id.isBlank()) {
            throw new RuntimeException("id is blank in WalletRemoveUseCase");
        }
        walletRepository.remove(id);
    }

}