package com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;

public interface MemberRepository {

    Member insert(Member member);

    void remove(String id);

    Member update(Member member);

    Member findById(String id);

}
