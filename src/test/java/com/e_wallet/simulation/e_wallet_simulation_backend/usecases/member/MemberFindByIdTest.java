
package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.member;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberFindByIdUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberResponse;
import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;

@SpringBootTest
public class MemberFindByIdTest {

    @Autowired
    private MemberFindByIdUseCase memberFindById;

    @Test
    void testSuccess() {

        MemberResponse execute = memberFindById.execute("M02");

        Assertions.assertNotNull(execute);
        Assertions.assertEquals("Khairy", execute.getName());
    }

    @Test
    void testIdNotFound() {

        Assertions.assertThrows(NotFoundException.class, () -> {
            memberFindById.execute("M11");
        });
    }

    @Test
    void testIdBlank() {

        Assertions.assertThrows(RuntimeException.class, () -> {
            memberFindById.execute("   ");
        });
    }
}