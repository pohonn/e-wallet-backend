package com.e_wallet.simulation.e_wallet_simulation_backend.adaptor;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain.Transaction;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.TransactionRepositoryAdaptor;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.shared.domain.TransactionStatus;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.shared.domain.WalletStatus;

@SpringBootTest
public class TransactionRepositoryTesst {

    @Autowired
    private TransactionRepositoryAdaptor transactionAdaptor;

    @Test
    void testInsertSuccess() {

        // the important is primary key for each entity
        Member member = new Member("M01", "test", "test", "test");
        Wallet walletDestination = new Wallet("W01", BigDecimal.valueOf(967_000.87), WalletStatus.ACTIVE, member);

        // the important is primary key for each entity
        Member memberSource = new Member("M02", "test", "test", "test");
        Wallet walletSource = new Wallet("W02", BigDecimal.valueOf(967_000.87), WalletStatus.ACTIVE, memberSource);

        BigDecimal amount = BigDecimal.valueOf(30_000);
        Transaction transaction = new Transaction("T01", amount, walletDestination, walletSource,
                LocalDate.now(), TransactionStatus.SUCCESS);

        Transaction insert = transactionAdaptor.insert(transaction);

        Assertions.assertNotNull(insert);
        Assertions.assertEquals(transaction.getAmount(), insert.getAmount());
    }

    @Test
    void testInsertWalletIdBlank() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {

            // the important is primary key for each entity
            Member member = new Member("M01", "test", "test", "test");
            Wallet walletDestination = new Wallet("W01", BigDecimal.valueOf(967_000.87), WalletStatus.ACTIVE, member);

            // the important is primary key for each entity
            Member memberSource = new Member("M02", "test", "test", "test");
            Wallet walletSource = new Wallet("", BigDecimal.valueOf(967_000.87), WalletStatus.ACTIVE, memberSource);

            BigDecimal amount = BigDecimal.valueOf(30_000);
            Transaction transaction = new Transaction("T01", amount, walletDestination, walletSource,
                    LocalDate.now(), TransactionStatus.SUCCESS);

            transactionAdaptor.insert(transaction);
        });
    }

    @Test
    void testFindAllByWalletSuccess() {

        Page<Transaction> exits = transactionAdaptor.findAllBySourceWalletId("W02");
        Assertions.assertEquals(1, exits.getTotalElements());

        exits.getContent().forEach(t -> System.out.println(t.getSourceId().getWalletOwner().getName()));
    }

    @Test
    void testFindAllByWalletEmptyTransaction() {

        Page<Transaction> exits = transactionAdaptor.findAllBySourceWalletId("W01");
        Assertions.assertEquals(0, exits.getTotalElements());
    }

    @Test
    void testFindAllByTransactionIdSuccess() {

        Transaction idTransaction = transactionAdaptor.findByIdTransaction("T01");

        Assertions.assertNotNull(idTransaction);
        Assertions.assertEquals(TransactionStatus.SUCCESS, idTransaction.getTransactionStatus());
    }

    @Test
    void testFindAllByTransactionIdNotFound() {

        Transaction idTransaction = transactionAdaptor.findByIdTransaction("T011");
        Assertions.assertNull(idTransaction);
    }

    @Test
    void testFindAllByTransactionStatusSuccess() {

        Page<Transaction> test = transactionAdaptor.findAllByTransactionStatus(TransactionStatus.SUCCESS);
        Assertions.assertEquals(1, test.getTotalElements());
    }

    @Test
    void testFindAllByTransactionStatusEmpty() {

        Page<Transaction> test = transactionAdaptor.findAllByTransactionStatus(TransactionStatus.CANCELED);
        Assertions.assertEquals(0, test.getTotalElements());
    }
}
