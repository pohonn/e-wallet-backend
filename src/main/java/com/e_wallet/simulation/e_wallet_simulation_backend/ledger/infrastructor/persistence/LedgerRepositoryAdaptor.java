package com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.application.port.LedgerRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.domain.Ledger;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.entity.LedgerJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.mapper.LedgerMapper;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.repository.LedgerJpaRepository;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.shared.domain.TypeLedger;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LedgerRepositoryAdaptor implements LedgerRepository {

    private final LedgerJpaRepository ledgerJpa;
    private final LedgerMapper ledgerMapper;

    private final static int PAGE_NUMBER = 0;
    private final static int PAGE_SIZE = 10;
    private final static int CURRENT_YEAR = LocalDate.now().getYear();

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Ledger insert(Ledger ledger) {

        LedgerJpaEntity save = ledgerJpa.save(ledgerMapper.toJpaEntity(ledger));

        return ledgerMapper.toDomain(save);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Ledger> findAllByWalletId(String walletId) {

        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Ledger> ledgers = ledgerJpa.findAllByWalletOwner(walletId, page).map(ledgerMapper::toDomain);

        return ledgers;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Ledger> findAllByMonthAndYear(int month) {

        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Ledger> ledgersByDate = ledgerJpa.findByMonthAndYear(month, CURRENT_YEAR, page)
                .map(ledgerMapper::toDomain);

        return ledgersByDate;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Ledger> findAllTypeLedgerByWalletId(TypeLedger typeLedger, String walletId) {

        PageRequest page = PageRequest.of(PAGE_NUMBER, PAGE_SIZE);
        Page<Ledger> ledgersbyType = ledgerJpa.findAllByTypeLedger(typeLedger, walletId, page)
                .map(ledgerMapper::toDomain);

        return ledgersbyType;
    }

    @Override
    @Transactional(readOnly = true)
    public Ledger findByLedgerId(String id) {

        LedgerJpaEntity ledgersJpa = ledgerJpa.findById(id).orElse(null);

        if (ledgersJpa != null) {
            return ledgerMapper.toDomain(ledgersJpa);

        } else {
            return null;
        }

    }

}
