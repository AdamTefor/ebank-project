package ma.ebank.domain;

import jakarta.persistence.*;
import ma.ebank.domain.enums.OperationType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "operations")
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OperationType type;

    @Column(nullable = false)
    private BigDecimal montant;

    @Column(nullable = false)
    private String label;

    @Column(nullable = false)
    private LocalDateTime dateOperation = LocalDateTime.now();

    @ManyToOne(optional = false)
    @JoinColumn(name = "account_id")
    private Account account;

    public Operation() {}

    public Long getId() { return id; }

    public OperationType getType() { return type; }
    public void setType(OperationType type) { this.type = type; }

    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public LocalDateTime getDateOperation() { return dateOperation; }
    public void setDateOperation(LocalDateTime dateOperation) { this.dateOperation = dateOperation; }

    public Account getAccount() { return account; }
    public void setAccount(Account account) { this.account = account; }
}
