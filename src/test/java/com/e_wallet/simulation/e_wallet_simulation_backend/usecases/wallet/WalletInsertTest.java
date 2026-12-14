package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.wallet;

import java.math.BigDecimal;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletInsertUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletInsertRequest;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.web.dto.WalletResponse;

@SpringBootTest
public class WalletInsertTest {

    @Autowired
    private WalletInsertUseCase walletInsert;

    @Test
    void testSuccess() {

        Member member = new Member("a3b333d4a", "ayie", "ayie.longoi", "ayie_321");
        WalletResponse execute = walletInsert.execute(new WalletInsertRequest(BigDecimal.valueOf(750_000), member));

        Assertions.assertNotNull(execute);
        Assertions.assertEquals("ayie", execute.getWalletOwner().getName());
    }

    @Test
    void testBalanceMinus() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Member member = new Member("a3b333d4a", "ayie", "ayie.longoi", "ayie_321");
            walletInsert.execute(new WalletInsertRequest(BigDecimal.valueOf(-750_000), member));
        });
    }

    @Test
    void testIdMemberBlank() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Member member = new Member(" ", "ayie", "ayie.longoi", "ayie_321");
            walletInsert.execute(new WalletInsertRequest(BigDecimal.valueOf(750_000), member));
        });
    }

    @Test
    void testIdMemberNotFound() {

        Assertions.assertThrows(NotFoundException.class, () -> {
            Member member = new Member("M11", "ayie", "ayie.longoi", "ayie_321");
            walletInsert.execute(new WalletInsertRequest(BigDecimal.valueOf(750_000), member));
        });
    }
}
