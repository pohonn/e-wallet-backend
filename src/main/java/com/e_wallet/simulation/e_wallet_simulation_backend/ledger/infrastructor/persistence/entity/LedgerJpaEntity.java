package com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.shared.domain.TypeLedger;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity.TransactionJpaEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ledger")
@Getter
@Setter
public class LedgerJpaEntity {

    @Id
    private String id;

    private BigDecimal amount;

    @Column(name = "balance_before")
    private BigDecimal balanceBefore;

    @Column(name = "balance_after")
    private BigDecimal balanceAfter;

    @Enumerated(value = EnumType.STRING)
    private TypeLedger typeLedger;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(referencedColumnName = "transaction_no", name = "transaction")
    private TransactionJpaEntity transaction;

    public LedgerJpaEntity(String id, BigDecimal amount, BigDecimal balanceBefore, BigDecimal balanceAfter,
            TypeLedger typeLedger, LocalDate date, TransactionJpaEntity transaction) {
        this.id = id;
        this.amount = amount;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.typeLedger = typeLedger;
        this.transaction = transaction;
        this.date = date;
    }

    public LedgerJpaEntity() {
    }

}
