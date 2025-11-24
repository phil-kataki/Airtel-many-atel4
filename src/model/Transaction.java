package model;

import service.ServicePortefeuille;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Transaction {
    protected final String id;
    protected final LocalDateTime dateHeure;
    protected final String idCompteSource;

    public Transaction(String idCompteSource) {
        this.id = UUID.randomUUID().toString();
        this.dateHeure = LocalDateTime.now();
        this.idCompteSource = idCompteSource;
    }

    public String getId() { return id; }
    public LocalDateTime getDateHeure() { return dateHeure; }
    public String getIdCompteSource() { return idCompteSource; }

    // Chaque type de transaction implémente son traitement
    public abstract boolean traiter(ServicePortefeuille service);

    public abstract String resume();
}
