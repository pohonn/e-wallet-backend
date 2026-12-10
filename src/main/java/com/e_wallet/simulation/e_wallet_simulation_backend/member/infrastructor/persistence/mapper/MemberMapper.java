package com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.mapper;

import org.springframework.stereotype.Component;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.entity.MemberJpaEntity;

@Component
public class MemberMapper {

    public MemberJpaEntity toJpaEntity(Member member) {
        MemberJpaEntity memberJpaEntity = new MemberJpaEntity(member.getId(),
                member.getName(), member.getUsername(), member.getPassword());

        return memberJpaEntity;
    }

    public Member toDomain(MemberJpaEntity memberJpaEntity) {
        Member member = new Member(memberJpaEntity.getId(), memberJpaEntity.getName(),
                memberJpaEntity.getUsername(), memberJpaEntity.getPassword());

        return member;
    }
}
