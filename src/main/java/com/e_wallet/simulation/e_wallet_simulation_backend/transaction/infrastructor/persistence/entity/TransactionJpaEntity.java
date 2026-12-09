package com.e_wallet.simulation.e_wallet_simulation_backend.transaction.infrastructor.persistence.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.e_wallet.simulation.e_wallet_simulation_backend.ledger.infrastructor.persistence.entity.LedgerJpaEntity;
import com.e_wallet.simulation.e_wallet_simulation_backend.transaction.shared.domain.TransactionStatus;
import com.e_wallet.simulation.e_wallet_simulation_backend.wallet.infrastructor.persistence.entity.WalletJpaEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "transaction")
@Getter
@Setter
public class TransactionJpaEntity {

    @Id
    @Column(name = "transaction_no")
    private String transactionNo;

    private BigDecimal amount;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id", name = "destination_id")
    private WalletJpaEntity destinationId;

    @ManyToOne
    @JoinColumn(referencedColumnName = "id", name = "source_id")
    private WalletJpaEntity sourceId;

    private LocalDate date;

    @Enumerated(value = EnumType.STRING)
    private TransactionStatus transactionStatus;

    @OneToMany(mappedBy = "transaction")
    private List<LedgerJpaEntity> ledgers;

    public TransactionJpaEntity(String transactionNo, BigDecimal amount, WalletJpaEntity destinationId,
            WalletJpaEntity sourceId, LocalDate date, TransactionStatus transactionStatus) {
        this.transactionNo = transactionNo;
        this.amount = amount;
        this.destinationId = destinationId;
        this.sourceId = sourceId;
        this.date = date;
        this.transactionStatus = transactionStatus;
    }

    public TransactionJpaEntity() {
    }
}
