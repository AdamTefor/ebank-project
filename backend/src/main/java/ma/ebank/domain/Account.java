package ma.ebank.domain;

import jakarta.persistence.*;
import ma.ebank.domain.enums.AccountStatus;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String rib;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus status = AccountStatus.OUVERT;

    @Column(nullable = false)
    private BigDecimal solde = BigDecimal.ZERO;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id")
    private Client client;

    public Account() {}

    public Long getId() { return id; }

    public String getRib() { return rib; }
    public void setRib(String rib) { this.rib = rib; }

    public AccountStatus getStatus() { return status; }
    public void setStatus(AccountStatus status) { this.status = status; }

    public BigDecimal getSolde() { return solde; }
    public void setSolde(BigDecimal solde) { this.solde = solde; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}
