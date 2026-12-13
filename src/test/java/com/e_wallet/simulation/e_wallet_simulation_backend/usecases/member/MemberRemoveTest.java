package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.member;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberFindByIdUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberRemoveUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;

@SpringBootTest
public class MemberRemoveTest {

    @Autowired
    private MemberRemoveUseCase memberRemove;

    @Autowired
    private MemberFindByIdUseCase memberFindById;

    @Test
    void testSuccess() {
        memberRemove.excute("c48decae-a");

        Assertions.assertThrows(NotFoundException.class, () -> {
            memberFindById.execute("M03");
        });
    }

    @Test
    void testIdBlank() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            memberRemove.excute("");
        });
    }

    @Test
    void testIdNull() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            memberRemove.excute(null);
        });
    }

    @Test
    void testIdNotFound() {
        Assertions.assertThrows(NotFoundException.class, () -> {
            memberRemove.excute("M11");
        });
    }
}