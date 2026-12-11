package com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.entity.LedgerJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.shared.domain.TypeLedger;

public interface LedgerJpaRepository extends JpaRepository<LedgerJpaEntity, String> {

    @Query("SELECT l FROM LedgerJpaEntity l " +
            " WHERE MONTH(l.date) = :month AND YEAR(l.date) = :year" +
            " ORDER BY l.date ASC")
    Page<LedgerJpaEntity> findByMonthAndYear(@Param("month") int bulan, @Param("year") int tahun, Pageable pageable);

    @Query("SELECT l FROM LedgerJpaEntity l WHERE l.transaction.sourceId.id = :id")
    Page<LedgerJpaEntity> findAllByWalletOwner(@Param("id") String walletId, Pageable pageable);

    @Query("SELECT l FROM LedgerJpaEntity l WHERE l.typeLedger = :type AND l.transaction.sourceId.id = :id")
    Page<LedgerJpaEntity> findAllByTypeLedger(TypeLedger type, String id, Pageable pageable);
}
