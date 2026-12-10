package com.e_wallet.simulation.e_wallet_simulation_backend.adaptor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.e_wallet.simulation.e_wallet_simulation_backend.member.domain.Member;
import com.e_wallet.simulation.e_wallet_simulation_backend.member.infrastructor.persistence.MemberRepositoryAdaptor;
import com.e_wallet.simulation.e_wallet_simulation_backend.shared.NotFoundException;

@SpringBootTest
public class MemberRepositoryTest {

    @Autowired
    private MemberRepositoryAdaptor memberAdaptor;

    @Test
    void testInsertSuccess() {

        Member test = new Member("M02", "Khairy", "ayie.longoi", "ayie_123");
        Member result = memberAdaptor.insert(test);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(test.getName(), result.getName());
    }

    @Test
    void testInsertFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Member test = new Member("M04", "", "aidil.longoi", "aidil_123");
            memberAdaptor.insert(test);
        });
    }

    @Test
    void testUpdateSuccess() {

        Member member = new Member("M01", "aidil", "aidil@saleh", "aidil_123");
        Member result = memberAdaptor.update(member);

        Assertions.assertEquals(member.getUsername(), result.getUsername());
    }

    @Test
    void testUpdateFail() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Member member = new Member("M01", "aidil", "", "aidil_123");
            memberAdaptor.update(member);
        });
    }

    @Test
    void testUpdateIdNotFound() {

        Assertions.assertThrows(NotFoundException.class, () -> {
            Member member = new Member("M02", "who", "aidil@saleh", "aidil_123");
            memberAdaptor.update(member);
        });
    }

    @Test
    void testFIndByIdSuccess() {

        Member exist = memberAdaptor.findById("M01");
        Assertions.assertEquals("aidil", exist.getName());
    }

    @Test
    void testFIndByIdFail() {

        Assertions.assertThrows(NotFoundException.class, () -> {
            memberAdaptor.findById("M04");
        });
    }

    @Test
    void testRemoveSuccess() {
        memberAdaptor.remove("M01");
    }

    @Test
    void testRemoveFail() {

        Assertions.assertThrows(NotFoundException.class, () -> {
            memberAdaptor.remove("M01");
        });
    }
}
