package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.member;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberInsertUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberInsertRequest;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberResponse;

@SpringBootTest
public class MemberInsertTest {

    @Autowired
    private MemberInsertUseCase memberInsert;

    @Test
    void testSuccess() {

        MemberResponse execute = memberInsert.execute(new MemberInsertRequest("Syakir",
                "kir", "syakir123"));

        Assertions.assertNotNull(execute);
        Assertions.assertEquals("kir", execute.getUsername());
    }

    @Test
    void testMemberNull() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            memberInsert.execute(null);
        });
    }

    @Test
    void testMemberDataBlank() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            memberInsert.execute(new MemberInsertRequest("Irfan", "", "ipan123"));
        });
    }
}