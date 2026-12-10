package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.port;

import org.springframework.data.domain.Page;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;

public interface WalletRepository {

    Wallet insert(Wallet wallet);

    void remove(String id);

    Wallet update(Wallet wallet);

    Wallet findById(String id);

    Page<Wallet> findByIdOrUsername(String keyword);

}
