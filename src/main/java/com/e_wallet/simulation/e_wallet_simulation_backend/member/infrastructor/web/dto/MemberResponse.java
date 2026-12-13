package com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto;

import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.domain.Wallet;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberResponse {

    private String id;
    private String name;
    private String username;
    private String password;
    private List<Wallet> wallets;

}