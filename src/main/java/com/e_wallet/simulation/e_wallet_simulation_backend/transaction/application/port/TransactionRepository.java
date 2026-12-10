package com.e_wallet.simulation.e_wallet_simulation_backend.transaction.application.port;

import org.springframework.data.domain.Page;

import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain.Transaction;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.shared.domain.TransactionStatus;

public interface TransactionRepository {

    Transaction insert(Transaction transaction);

    Page<Transaction> findAllBySourceWalletId(String walletId);

    Transaction findByIdTransaction(String transactionNo);

    Page<Transaction> findAllByTransactionStatus(TransactionStatus status);

}
