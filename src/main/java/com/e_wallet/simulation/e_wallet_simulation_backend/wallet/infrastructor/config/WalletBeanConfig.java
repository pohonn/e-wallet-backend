package com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.port.MemberRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.port.WalletRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletFindByIdOrUsernameUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletFindByIdUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletInsertUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletRemoveUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.application.usecase.WalletUpdateUseCase;

@Configuration
public class WalletBeanConfig {

    @Bean
    public WalletFindByIdOrUsernameUseCase beanWalletFindByIdOrUsernameUseCase(WalletRepository walletRepository) {

        return new WalletFindByIdOrUsernameUseCase(walletRepository);
    }

    @Bean
    public WalletFindByIdUseCase beanWalletFindByIdUseCase(WalletRepository walletRepository) {

        return new WalletFindByIdUseCase(walletRepository);
    }

    @Bean
    public WalletInsertUseCase beanWalletInsertUseCase(WalletRepository walletRepository,
            MemberRepository memberRepository) {

        return new WalletInsertUseCase(walletRepository, memberRepository);
    }

    @Bean
    public WalletRemoveUseCase beanWalletRemoveUseCase(WalletRepository walletRepository) {

        return new WalletRemoveUseCase(walletRepository);
    }

    @Bean
    public WalletUpdateUseCase beanWalletUpdateUseCase(WalletRepository walletRepository) {

        return new WalletUpdateUseCase(walletRepository);
    }

}