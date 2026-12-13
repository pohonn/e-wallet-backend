package com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase;

import java.util.UUID;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port.MemberRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberInsertRequest;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberResponse;

public class MemberInsertUseCase {

    private final MemberRepository memberRepository;

    public MemberInsertUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public MemberResponse execute(MemberInsertRequest member) {

        if (member == null) {
            throw new RuntimeException("member is null in MemberInsertUseCase");
        }

        String id = UUID.randomUUID().toString().subSequence(0, 10).toString().replace("-", "");

        Member insert = memberRepository.insert(new Member(id, member.getName(),
                member.getUsername(), member.getPassword()));

        return MemberResponse.builder()
                .id(insert.getId())
                .name(insert.getName())
                .username(insert.getUsername())
                .password(insert.getPassword())
                .build();

    }
}
