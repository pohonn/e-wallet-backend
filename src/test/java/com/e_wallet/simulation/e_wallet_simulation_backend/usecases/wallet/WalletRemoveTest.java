package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.wallet;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletRemoveUseCase;

@SpringBootTest
public class WalletRemoveTest {

    @Autowired
    private WalletRemoveUseCase walletRemove;

    @Test
    void testSuccess() {

        walletRemove.execute("WLLT-42b097d");
    }

    @Test
    void testIdWalletNotFound() {
        Assertions.assertThrows(NotFoundException.class, () -> {
            walletRemove.execute("WLLT-42b097d");
        });
    }

    @Test
    void testIdWalletBlank() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            walletRemove.execute("  ");
        });
    }
}