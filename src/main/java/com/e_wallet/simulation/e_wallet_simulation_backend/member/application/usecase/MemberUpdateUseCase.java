package com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port.MemberRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberRequest;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberResponse;

public class MemberUpdateUseCase {

    private final MemberRepository memberRepository;

    public MemberUpdateUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public MemberResponse execute(String idMember, MemberRequest member) {

        if (member == null) {
            throw new RuntimeException("member is null in MemberUpdateUseCase");
        }

        Member exist = memberRepository.findById(idMember);

        if (exist == null) {
            throw new RuntimeException("id : " + idMember + " is not found in MemberUpdateUseCase");
        }

        // VALIDATE FOR UPDATE PARTIAL
        String name = member.getName().isBlank() ? exist.getName() : member.getName();
        String username = member.getUsername().isBlank() ? exist.getUsername() : member.getUsername();
        String password = member.getPassword().isBlank() ? exist.getPassword() : member.getPassword();

        Member updateMember = new Member(idMember, name, username, password);
        Member update = memberRepository.update(updateMember);

        return MemberResponse.builder()
                .id(update.getId())
                .name(update.getName())
                .username(update.getUsername())
                .password(update.getPassword())
                .build();
    }
}