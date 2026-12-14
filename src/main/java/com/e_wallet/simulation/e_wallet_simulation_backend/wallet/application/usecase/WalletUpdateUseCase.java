package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase;

import java.math.BigDecimal;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.port.WalletRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletResponse;

public class WalletUpdateUseCase {

    private WalletRepository walletRepository;

    public WalletUpdateUseCase(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public WalletResponse execute(String idWallet, double updateBalance) {

        Wallet exist = walletRepository.findById(idWallet);

        if (exist == null) {
            throw new RuntimeException("id : " + idWallet + " is not found in WalletUpdateUseCase");
        }

        // VALIDATE FOR BALANCE UPDATE
        BigDecimal balance = updateBalance <= 0 ? exist.getBalance()
                : exist.getBalance().add(BigDecimal.valueOf(updateBalance));

        Wallet walletUpdate = new Wallet(idWallet, balance, exist.getWalletStatus(), exist.getWalletOwner());
        Wallet update = walletRepository.update(walletUpdate);

        return WalletResponse.builder()
                .id(update.getId())
                .balance(update.getBalance())
                .walletStatus(update.getWalletStatus())
                .walletOwner(update.getWalletOwner())
                .build();
    }
}