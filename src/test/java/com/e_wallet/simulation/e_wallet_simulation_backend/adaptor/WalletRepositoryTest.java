package com.e_wallet.simulation.e_wallet_simulation_backend.adaptor;

import java.math.BigDecimal;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.WalletRepositoryAdaptor;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.shared.domain.WalletStatus;

@SpringBootTest
public class WalletRepositoryTest {

    @Autowired
    private WalletRepositoryAdaptor walletAdaptor;

    @Test
    void testInsertSuccess() {

        Member walletOwner = new Member("M02", "Aidil", "aidil.longoi", "aidil_123");
        Wallet wallet = new Wallet("W02", BigDecimal.valueOf(75_000_000), WalletStatus.ACTIVE, walletOwner);
        Wallet insert = walletAdaptor.insert(wallet);

        Assertions.assertNotNull(insert);
        Assertions.assertEquals("Khairy", insert.getWalletOwner().getName());
    }

    @Test
    void testInsertFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Member walletOwner = new Member("M01", "Aidil", "aidil.longoi", "aidil_123");
            Wallet wallet = new Wallet("W01", BigDecimal.valueOf(-50_000_000), WalletStatus.ACTIVE, walletOwner);
            walletAdaptor.insert(wallet);
        });
    }

    @Test
    void testInsertIdOwnerBlank() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Member walletOwner = new Member("", "Aidil", "aidil.longoi", "aidil_123");
            Wallet wallet = new Wallet("W01", BigDecimal.valueOf(50_000_000), WalletStatus.ACTIVE, walletOwner);
            walletAdaptor.insert(wallet);
        });
    }

    @Test
    void testUpdateSuccess() {

        Member walletOwner = new Member("M01", "Aidil", "aidil.longoi", "aidil_123");
        Wallet wallet = new Wallet("W01", BigDecimal.valueOf(10_000_000),
                WalletStatus.SUSPPEND, walletOwner);
        Wallet update = walletAdaptor.update(wallet);

        Assertions.assertNotNull(update);
        Assertions.assertEquals(wallet.getBalance(), update.getBalance());
        Assertions.assertEquals(wallet.getWalletStatus(), update.getWalletStatus());
    }

    @Test
    void testUpdateFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {

            Member walletOwner = new Member("M01", "Aidil", "aidil.longoi", "aidil_123");
            Wallet wallet = new Wallet("W01", BigDecimal.valueOf(-10_000_000),
                    WalletStatus.ACTIVE, walletOwner);
            walletAdaptor.update(wallet);
        });
    }

    @Test
    void testUpdateIdOwnerBlank() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {

            Member walletOwner = new Member("  ", "Aidil", "aidil.longoi", "aidil_123");
            Wallet wallet = new Wallet("W01", BigDecimal.valueOf(12_000_000),
                    WalletStatus.ACTIVE, walletOwner);
            walletAdaptor.update(wallet);
        });
    }

    @Test
    void testFindByIdSuccess() {
        Wallet exist = walletAdaptor.findById("W01");
        Assertions.assertEquals("Aidil", exist.getWalletOwner().getName());
    }

    @Test
    void testFindByIdNotFound() {

        Assertions.assertThrows(NotFoundException.class, () -> {
            walletAdaptor.findById("");
        });
    }

    @Test
    void testFindBykeywordSuccess() {

        Page<Wallet> wallet = walletAdaptor.findByIdOrUsername("aidil.longoi");
        wallet.getContent().forEach(t -> System.out.println(t.getWalletOwner().getName()));
    }

    @Test
    void testFindBykeywordNotFound() {

        Page<Wallet> wallet = walletAdaptor.findByIdOrUsername("hi");
        Assertions.assertEquals(0, wallet.getTotalElements());
    }
}
