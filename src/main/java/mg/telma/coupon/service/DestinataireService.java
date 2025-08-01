package mg.telma.coupon.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mg.telma.coupon.model.Destinataire;
import mg.telma.coupon.repository.DestinataireRepository;


@Service
public class DestinataireService {

	@Autowired
	private DestinataireRepository destinataireRepository;

	public Destinataire ajoutDestinataire(Destinataire destinataire) {
		String nomMaj = destinataire.getNomDestinataire();
		destinataire.setNomDestinataire(nomMaj);
		return destinataireRepository.save(destinataire);
	}

	public Iterable<Destinataire> toutDestinataire() {
		return destinataireRepository.findAll();
	}

	public Optional<Destinataire> retournerDestinataire(final Long idDestinataire) {
		return destinataireRepository.findById(idDestinataire);
	}

	public void supprimerDestinataire(Long idDestinataire) {
		destinataireRepository.deleteById(idDestinataire);
	}

	public Object modifierDestinataire(Destinataire destinataire, long idDestinataire) {
		Destinataire existDesti = destinataireRepository.findByidDestinataire(idDestinataire);
		if (existDesti != null) {
			existDesti.setNomDestinataire(destinataire.getNomDestinataire().toUpperCase());
			existDesti.setPrenomDestinataire(destinataire.getPrenomDestinataire());
			return destinataireRepository.save(existDesti);
		} else {
			return "Receiver not found";
		}
	}
}
