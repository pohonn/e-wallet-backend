package com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity.TransactionJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.shared.domain.TransactionStatus;

public interface TransactionJpaRepository extends JpaRepository<TransactionJpaEntity, String> {

    @Query("SELECT t FROM TransactionJpaEntity t WHERE t.sourceId.id = :id")
    Page<TransactionJpaEntity> findAllByOwnerWallet(@Param("id") String walletId, Pageable pageable);

    @Query("SELECT t FROM TransactionJpaEntity t WHERE t.transactionStatus = :status")
    Page<TransactionJpaEntity> findAllByTransactionStatus(TransactionStatus status, Pageable pageable);

}
