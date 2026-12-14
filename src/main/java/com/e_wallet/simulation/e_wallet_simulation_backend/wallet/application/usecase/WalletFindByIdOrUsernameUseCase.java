package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase;

import org.springframework.data.domain.Page;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.port.WalletRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletResponse;

public class WalletFindByIdOrUsernameUseCase {

    private WalletRepository walletRepository;

    public WalletFindByIdOrUsernameUseCase(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public Page<WalletResponse> execute(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            throw new RuntimeException("keyword is null or blank in WalletFindByIdOrUsernameUseCase");
        }

        Page<WalletResponse> result = walletRepository.findByIdOrUsername(keyword)
                .map(wallet -> WalletResponse.builder()
                        .id(wallet.getId())
                        .balance(wallet.getBalance())
                        .walletStatus(wallet.getWalletStatus())
                        .walletOwner(wallet.getWalletOwner())
                        .build());

        return result;
    }
}