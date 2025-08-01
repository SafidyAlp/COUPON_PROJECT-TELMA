package mg.telma.coupon.model;

import javax.validation.constraints.Size;

import jakarta.persistence.*;

@Entity
public class Destinataire {
    @Id
    @Size(max = 10)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "destinataire_sequence")
    @SequenceGenerator(name = "destinataire_sequence", sequenceName = "destinataire_sequence", allocationSize = 1, initialValue = 1000)
    private Long idDestinataire;

    @Size(max = 20)
    private String nomDestinataire;
    @Size(max = 30)
    private String prenomDestinataire;

    public Long getIdDestinataire() {
        return idDestinataire;
    }

    public void setIdDestinataire(Long idDestinataire) {
        this.idDestinataire = idDestinataire;
    }

    public String getNomDestinataire() {
        return nomDestinataire;
    }

    public void setNomDestinataire(String nomDestinataire) {
        this.nomDestinataire = nomDestinataire;
    }

    public String getPrenomDestinataire() {
        return prenomDestinataire;
    }

    public void setPrenomDestinataire(String prenomDestinataire) {
        this.prenomDestinataire = prenomDestinataire;
    }
}
