package com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.mapper;

import org.springframework.stereotype.Component;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.domain.Ledger;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.entity.LedgerJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.domain.Transaction;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity.TransactionJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.mapper.TransactionMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LedgerMapper {

    private final TransactionMapper transactionMapper;

    public Ledger toDomain(LedgerJpaEntity ledgerJpa) {

        Transaction transactionDomain = transactionMapper.toDomain(ledgerJpa.getTransaction());
        Ledger ledger = new Ledger(ledgerJpa.getId(), ledgerJpa.getAmount(), ledgerJpa.getBalanceBefore(),
                ledgerJpa.getBalanceAfter(), ledgerJpa.getTypeLedger(), ledgerJpa.getDate(), transactionDomain);

        return ledger;
    }

    public LedgerJpaEntity toJpaEntity(Ledger ledger) {

        TransactionJpaEntity jpaEntity = transactionMapper.toJpaEntity(ledger.getTransaction());
        LedgerJpaEntity ledgerJpaEntity = new LedgerJpaEntity(ledger.getId(), ledger.getAmount(),
                ledger.getBalanceBefore(), ledger.getBalanceAfter(), ledger.getTypeLedger(), ledger.getDate(),
                jpaEntity);

        return ledgerJpaEntity;

    }
}
