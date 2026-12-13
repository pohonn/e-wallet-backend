package com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port.MemberRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberFindByIdUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberInsertUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberRemoveUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberUpdateUseCase;

@Configuration
public class MemberBeanCofig {

    @Bean
    public MemberFindByIdUseCase beanMemberFindByIdUseCase(MemberRepository memberRepository) {
        return new MemberFindByIdUseCase(memberRepository);
    }

    @Bean
    public MemberUpdateUseCase beanMemberUpdateUseCase(MemberRepository memberRepository) {
        return new MemberUpdateUseCase(memberRepository);
    }

    @Bean
    public MemberInsertUseCase beanMemberInsertUseCase(MemberRepository memberRepository) {
        return new MemberInsertUseCase(memberRepository);
    }

    @Bean
    public MemberRemoveUseCase beanMemberRemoveUseCase(MemberRepository memberRepository) {
        return new MemberRemoveUseCase(memberRepository);
    }
}