package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.wallet;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletFindByIdOrUsernameUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletResponse;

@SpringBootTest
public class WalletFindByIdOrUsernameTest {

    @Autowired
    private WalletFindByIdOrUsernameUseCase idOrUsername;

    @Test
    void testSuccessById() {

        Page<WalletResponse> execute = idOrUsername.execute("W02");
        Assertions.assertEquals(1, execute.getTotalElements());
    }

    @Test
    void testIdBlank() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            idOrUsername.execute("    ");
        });
    }

    @Test
    void testIdNull() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            idOrUsername.execute(null);
        });
    }

    @Test
    void testIdNotBlank() {
        Page<WalletResponse> execute = idOrUsername.execute("W11");
        Assertions.assertEquals(0, execute.getTotalElements());
    }

    @Test
    void testSuccessByUsername() {

        Page<WalletResponse> execute = idOrUsername.execute("ayie.longoi");
        Assertions.assertEquals(2, execute.getTotalElements());
    }

    @Test
    void testUsernameBlank() {

        Assertions.assertThrows(RuntimeException.class, () -> {
            idOrUsername.execute("");
        });
    }

    @Test
    void testUsernameNull() {

        Assertions.assertThrows(RuntimeException.class, () -> {
            idOrUsername.execute(null);
        });
    }

    @Test
    void testUsernameNotFound() {

        Page<WalletResponse> execute = idOrUsername.execute("ayie.hebat");
        Assertions.assertEquals(0, execute.getTotalElements());
    }
}