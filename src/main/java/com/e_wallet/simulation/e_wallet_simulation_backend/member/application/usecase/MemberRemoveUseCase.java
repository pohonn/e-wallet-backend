package com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port.MemberRepository;

public class MemberRemoveUseCase {

    private final MemberRepository memberRepository;

    public MemberRemoveUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public void excute(String id) {

        if (id == null || id.isBlank()) {
            throw new RuntimeException("id is null in MemberRemoveUseCase");
        }
        memberRepository.remove(id);
    }
}
