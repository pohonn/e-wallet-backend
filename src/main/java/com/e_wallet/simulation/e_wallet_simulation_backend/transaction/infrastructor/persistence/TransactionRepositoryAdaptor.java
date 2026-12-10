package com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.application.port.TransactionRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain.Transaction;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity.TransactionJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.mapper.TransactionMapper;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.repository.TransactionJpaRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.shared.domain.TransactionStatus;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TransactionRepositoryAdaptor implements TransactionRepository {

    private final TransactionJpaRepository transactionJpa;
    private final TransactionMapper transactionMapper;

    private final static int PAGE_NUMBER = 0;
    private final static int PAGE_SIZE = 10;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Transaction insert(Transaction transaction) {

        TransactionJpaEntity save = transactionJpa.save(transactionMapper.toJpaEntity(transaction));
        Transaction domain = transactionMapper.toDomain(save);

        return domain;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Transaction> findAllBySourceWalletId(String walletId) {

        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Transaction> transactions = transactionJpa.findAllByOwnerWallet(walletId, page)
                .map(transactionMapper::toDomain);

        return transactions;
    }

    @Override
    @Transactional(readOnly = true)
    public Transaction findByIdTransaction(String transactionNo) {

        TransactionJpaEntity exist = transactionJpa.findById(transactionNo).orElse(null);
        if (exist != null) {

            Transaction domain = transactionMapper.toDomain(exist);
            return domain;

        } else {
            return null;
        }

    }

    @Override
    @Transactional(readOnly = true)
    public Page<Transaction> findAllByTransactionStatus(TransactionStatus status) {

        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Transaction> ledgersByStatus = transactionJpa.findAllByTransactionStatus(status, page)
                .map(transactionMapper::toDomain);

        return ledgersByStatus;
    }

}
