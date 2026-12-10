package com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.entity.MemberJpaEntity;

public interface MemberJpaRepository extends JpaRepository<MemberJpaEntity, String> {

}
