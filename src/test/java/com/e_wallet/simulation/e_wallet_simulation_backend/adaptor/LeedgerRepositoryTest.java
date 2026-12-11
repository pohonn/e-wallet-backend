package com.e_wallet.simulation.e_wallet_simulation_backend.adaptor;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.domain.Ledger;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.LedgerRepositoryAdaptor;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.shared.domain.TypeLedger;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain.Transaction;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.shared.domain.TransactionStatus;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.shared.domain.WalletStatus;

@SpringBootTest
public class LeedgerRepositoryTest {

    @Autowired
    private LedgerRepositoryAdaptor ledgerAdaptor;

    @Test
    void testInsertSuccess() {

        Member member = new Member("M01", "test", "test", "test");
        Wallet walletDestination = new Wallet("W01", BigDecimal.valueOf(967_000.87), WalletStatus.ACTIVE, member);

        Member memberSource = new Member("M02", "test", "test", "test");
        Wallet walletSource = new Wallet("W02", BigDecimal.valueOf(967_000.87), WalletStatus.ACTIVE, memberSource);

        BigDecimal amount = BigDecimal.valueOf(7800);
        Transaction transaction = new Transaction("T01", amount, walletDestination, walletSource, LocalDate.now(),
                TransactionStatus.SUCCESS);

        Ledger ledger = new Ledger("L01", BigDecimal.valueOf(60_000.07), BigDecimal.valueOf(117_000),
                BigDecimal.valueOf(57_000), TypeLedger.OUT, LocalDate.now(), transaction);

        Ledger insert = ledgerAdaptor.insert(ledger);

        Assertions.assertNotNull(insert);
    }

    @Test
    void testInsertFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {

            Member member = new Member("M01", "test", "test", "test");
            Wallet walletDestination = new Wallet("W01", BigDecimal.valueOf(967_000.87), WalletStatus.ACTIVE, member);

            Member memberSource = new Member("M02", "test", "test", "test");
            Wallet walletSource = new Wallet("W02", BigDecimal.valueOf(967_000.87), WalletStatus.ACTIVE, memberSource);

            BigDecimal amount = BigDecimal.valueOf(7800);
            Transaction transaction = new Transaction("T01", amount, walletDestination, walletSource, LocalDate.now(),
                    TransactionStatus.SUCCESS);

            Ledger ledger = new Ledger("L01", BigDecimal.valueOf(60_000.07), BigDecimal.valueOf(117_000),
                    BigDecimal.valueOf(-57_000), TypeLedger.OUT, LocalDate.now(), transaction);

            ledgerAdaptor.insert(ledger);
        });
    }

    @Test
    void testFindByWalletIdSuccess() {
        Page<Ledger> allByWalletId = ledgerAdaptor.findAllByWalletId("W02");
        Assertions.assertEquals(1, allByWalletId.getTotalElements());
    }

    @Test
    void testFindByWalletIdNotFound() {
        Page<Ledger> allByWalletId = ledgerAdaptor.findAllByWalletId("W01");
        Assertions.assertEquals(0, allByWalletId.getTotalElements());
    }

    @Test
    void testFindByMonthAndYearSuccess() {
        Page<Ledger> sortbyMonth = ledgerAdaptor.findAllByMonthAndYear(12);
        Assertions.assertEquals(1, sortbyMonth.getTotalElements());
    }

    @Test
    void testFindByMonthAndYearEmpty() {
        Page<Ledger> sortbyMonth = ledgerAdaptor.findAllByMonthAndYear(1);
        Assertions.assertEquals(0, sortbyMonth.getTotalElements());
    }

    @Test
    void testFindByTypeLedgerSuccess() {
        Page<Ledger> allTypeLedger = ledgerAdaptor.findAllTypeLedgerByWalletId(TypeLedger.OUT, "W02");
        Assertions.assertEquals(1, allTypeLedger.getTotalElements());
    }

    @Test
    void testFindByTypeLedgereEmpty() {
        Page<Ledger> allTypeLedger = ledgerAdaptor.findAllTypeLedgerByWalletId(TypeLedger.IN, "W02");
        Assertions.assertEquals(0, allTypeLedger.getTotalElements());
    }

    @Test
    void testFindByTypeLedgereIdWalletNotFound() {
        Page<Ledger> allTypeLedger = ledgerAdaptor.findAllTypeLedgerByWalletId(TypeLedger.IN, "W12");
        Assertions.assertEquals(0, allTypeLedger.getTotalElements());
    }

    @Test
    void testFindByIdSuccess() {

        Ledger exist = ledgerAdaptor.findByLedgerId("L01");
        Assertions.assertNotNull(exist);
    }

    @Test
    void testFindByIdNull() {

        Ledger exist = ledgerAdaptor.findByLedgerId("L11");
        Assertions.assertNull(exist);
    }
}
