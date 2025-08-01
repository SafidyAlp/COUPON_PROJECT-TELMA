package mg.telma.coupon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mg.telma.coupon.model.Destinataire;


public interface DestinataireRepository extends JpaRepository< Destinataire, Long> {

	mg.telma.coupon.model.Destinataire findByidDestinataire(long idDestinataire);

	Destinataire findByidDestinataire(Destinataire destinataire);
}
