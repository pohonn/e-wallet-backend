package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.wallet;

import java.math.BigDecimal;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletUpdateUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletResponse;

@SpringBootTest
public class WalletUpdateTest {

    @Autowired
    private WalletUpdateUseCase walletUpdate;

    @Test
    void testSuccess() {

        WalletResponse execute = walletUpdate.execute("W01", 15_000.69);

        Assertions.assertNotNull(execute);
        Assertions.assertEquals("Aidil Saleh", execute.getWalletOwner().getName());
        Assertions.assertEquals(BigDecimal.valueOf(10060002.76 + 15_000.69), execute.getBalance());
    }

    @Test
    void testBalanceLessThen0() {

        WalletResponse execute = walletUpdate.execute("W01", -15_000.69);

        Assertions.assertNotNull(execute);
        Assertions.assertEquals(BigDecimal.valueOf(10060002.76 + 15_000.69), execute.getBalance());
    }

    @Test
    void testIdMemberNotFound() {

        Assertions.assertThrows(NotFoundException.class, () -> {
            walletUpdate.execute("W11", 15_000.69);
        });

    }
}