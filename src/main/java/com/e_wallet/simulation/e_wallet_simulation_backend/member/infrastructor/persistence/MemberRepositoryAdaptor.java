package com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port.MemberRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.entity.MemberJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.mapper.MemberMapper;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.repository.MemberJpaRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MemberRepositoryAdaptor implements MemberRepository {

    private final MemberJpaRepository memberJpa;
    private final MemberMapper memberMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Member insert(Member member) {

        MemberJpaEntity jpaEntity = memberMapper.toJpaEntity(member);
        MemberJpaEntity save = memberJpa.save(jpaEntity);
        Member domain = memberMapper.toDomain(save);

        return domain;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void remove(String id) {

        MemberJpaEntity exist = memberJpa.findById(id)
                .orElseThrow(() -> new NotFoundException("cant delete memeber id : " + id + " because cant found"));

        memberJpa.delete(exist);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Member update(Member member) {

        memberJpa.findById(member.getId())
                .orElseThrow(() -> new NotFoundException("id " + member.getId() + " not found"));
        MemberJpaEntity save = memberJpa.save(memberMapper.toJpaEntity(member));
        Member domain = memberMapper.toDomain(save);

        return domain;
    }

    @Override
    @Transactional(readOnly = true)
    public Member findById(String id) {

        MemberJpaEntity exist = memberJpa.findById(id).orElseThrow(
                () -> new NotFoundException("user with id " + id + " are not found"));
        Member domain = memberMapper.toDomain(exist);

        return domain;
    }
}
