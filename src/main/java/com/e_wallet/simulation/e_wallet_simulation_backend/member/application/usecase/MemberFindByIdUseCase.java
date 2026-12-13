package com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port.MemberRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberResponse;

public class MemberFindByIdUseCase {

    private final MemberRepository memberRepository;

    public MemberFindByIdUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public MemberResponse execute(String id) {

        if (id == null || id.isBlank()) {
            throw new RuntimeException("id is blank in MemberFindByIdUseCase");
        }
        Member exist = memberRepository.findById(id);

        return MemberResponse.builder()
                .id(exist.getId())
                .name(exist.getName())
                .username(exist.getUsername())
                .password(exist.getPassword())
                .build();
    }
}
