package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.entity.WalletJpaEntity;

public interface WalletJpaRepository extends JpaRepository<WalletJpaEntity, String>,
        JpaSpecificationExecutor<WalletJpaEntity> {

    @Query("SELECT w FROM WalletJpaEntity w WHERE w.walletOwner.id = :id")
    Optional<WalletJpaEntity> findAllByWalletOwner(@Param("id") String memberId);

}
