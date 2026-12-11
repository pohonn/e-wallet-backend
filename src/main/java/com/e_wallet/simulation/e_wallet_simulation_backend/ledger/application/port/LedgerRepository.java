package com.e_wallet.simulation.e_wallet_simulation_backend.ledger.application.port;

import org.springframework.data.domain.Page;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.domain.Ledger;
import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.shared.domain.TypeLedger;

public interface LedgerRepository {

    Ledger insert(Ledger ledger);

    Page<Ledger> findAllByWalletId(String walletId);

    Page<Ledger> findAllByMonthAndYear(int month);

    Page<Ledger> findAllTypeLedgerByWalletId(TypeLedger typeLedge, String WalletId);

    Ledger findByLedgerId(String id);

}
