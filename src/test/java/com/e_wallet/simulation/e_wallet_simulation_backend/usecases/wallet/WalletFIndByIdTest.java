package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.wallet;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletFindByIdUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletResponse;

@SpringBootTest
public class WalletFIndByIdTest {

    @Autowired
    private WalletFindByIdUseCase walletFindById;

    @Test
    void testSuccess() {

        WalletResponse execute = walletFindById.execute("W01");

        Assertions.assertNotNull(execute);
        Assertions.assertEquals("Aidil Saleh", execute.getWalletOwner().getName());
    }

    @Test
    void testNotFound() {
        Assertions.assertThrows(NotFoundException.class, () -> {
            walletFindById.execute("W11");
        });
    }

    @Test
    void testBlank() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            walletFindById.execute("    ");
        });
    }

    @Test
    void testNull() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            walletFindById.execute(null);
        });
    }
}