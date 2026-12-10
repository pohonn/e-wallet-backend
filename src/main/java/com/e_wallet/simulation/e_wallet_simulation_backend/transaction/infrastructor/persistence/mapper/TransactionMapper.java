package com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.mapper;

import org.springframework.stereotype.Component;

import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain.Transaction;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity.TransactionJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.entity.WalletJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.mapper.WalletMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TransactionMapper {

    private final WalletMapper walletMapper;

    public Transaction toDomain(TransactionJpaEntity transactionJpa) {

        Wallet walletDestination = walletMapper.toDomain(transactionJpa.getDestinationId());
        Wallet walletSource = walletMapper.toDomain(transactionJpa.getSourceId());

        Transaction transaction = new Transaction(transactionJpa.getTransactionNo(), transactionJpa.getAmount(),
                walletDestination, walletSource, transactionJpa.getDate(), transactionJpa.getTransactionStatus());

        return transaction;
    }

    public TransactionJpaEntity toJpaEntity(Transaction transaction) {

        WalletJpaEntity walletDestination = walletMapper.toJpaEntity(transaction.getDestinationId());
        WalletJpaEntity walletSource = walletMapper.toJpaEntity(transaction.getSourceId());

        TransactionJpaEntity transactionJpaEntity = new TransactionJpaEntity(transaction.getTransactionNo(),
                transaction.getAmount(), walletDestination, walletSource, transaction.getDate(),
                transaction.getTransactionStatus());

        return transactionJpaEntity;
    }

}
