package com.e_wallet.simulation.e_wallet_simulation_backend.usecases.member;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.application.usecase.MemberUpdateUseCase;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberRequest;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.web.dto.MemberResponse;
import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;

@SpringBootTest
public class MemberUpdateTest {

    @Autowired
    private MemberUpdateUseCase memberUpdate;

    @Test
    void testUpdateSuccess() {

        MemberRequest memberRequest = new MemberRequest("", "Aidil Saleh", "", "", null);
        MemberResponse execute = memberUpdate.execute("M01", memberRequest);

        Assertions.assertNotNull(execute);
        Assertions.assertEquals(memberRequest.getName(), execute.getName());
    }

    @Test
    void testUpdateIdNotFound() {
        Assertions.assertThrows(NotFoundException.class, () -> {
            MemberRequest memberRequest = new MemberRequest("", "Aidil Syahmi", "", "", null);
            memberUpdate.execute("M11", memberRequest);
        });
    }

    @Test
    void testUpdateAllBlank() {
        MemberRequest memberRequest = new MemberRequest("", "", "", "", null);
        MemberResponse execute = memberUpdate.execute("M02", memberRequest);

        Assertions.assertEquals("Khairy", execute.getName());
    }

    @Test
    void testUpdateNullMember() {
        Assertions.assertThrows(RuntimeException.class, () -> {
            memberUpdate.execute("M01", null);
        });
    }
}