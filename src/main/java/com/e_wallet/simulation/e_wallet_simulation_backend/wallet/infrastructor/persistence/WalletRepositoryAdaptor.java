package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.port.WalletRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.entity.WalletJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.mapper.WalletMapper;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.repository.WalletJpaRepository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WalletRepositoryAdaptor implements WalletRepository {

    private final WalletJpaRepository walletJpa;
    private final WalletMapper walletMapper;

    private final static Integer PAGE_NUMBER = 0;
    private final static Integer PAGE_SIZE = 5;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Wallet insert(Wallet wallet) {

        WalletJpaEntity save = walletJpa.save(walletMapper.toJpaEntity(wallet));
        return walletMapper.toDomain(save);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void remove(String id) {

        WalletJpaEntity exist = walletJpa.findById(id)
                .orElseThrow(() -> new NotFoundException("cant delete id : " + id + "because it not found"));

        exist.setWalletOwner(null);
        walletJpa.delete(exist);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Wallet update(Wallet wallet) {

        walletJpa.findById(wallet.getId())
                .orElseThrow(() -> new NotFoundException("cant found id : " + wallet.getId() + " for update"));
        WalletJpaEntity jpaEntity = walletMapper.toJpaEntity(wallet);
        WalletJpaEntity save = walletJpa.save(jpaEntity);

        return walletMapper.toDomain(save);
    }

    @Override
    @Transactional(readOnly = true)
    public Wallet findById(String id) {

        WalletJpaEntity exist = walletJpa.findById(id)
                .orElseThrow(() -> new NotFoundException("cant found wallet id : " + id));
        Wallet domain = walletMapper.toDomain(exist);

        return domain;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Wallet> findByIdOrUsername(String keyword) {

        Specification<WalletJpaEntity> searchKeyword = searchKeyword(keyword);
        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Wallet> wallet = walletJpa.findAll(searchKeyword, page).map(walletMapper::toDomain);

        return wallet;
    }

    private Specification<WalletJpaEntity> searchKeyword(String keyword) {

        return new Specification<WalletJpaEntity>() {
            @Override
            public Predicate toPredicate(
                    Root<WalletJpaEntity> root,
                    CriteriaQuery<?> query,
                    CriteriaBuilder criteriaBuilder) {

                Predicate id = criteriaBuilder.equal(root.get("id"), keyword);
                Predicate username = criteriaBuilder.like(root.get("walletOwner")
                        .get("username"), "%" + keyword + "%");

                return criteriaBuilder.or(id, username);
            }
        };
    }

}
