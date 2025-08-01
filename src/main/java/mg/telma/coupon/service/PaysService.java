package mg.telma.coupon.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mg.telma.coupon.model.Pays;
import mg.telma.coupon.repository.PaysRepository;


@Service
public class PaysService {

	@Autowired
	private PaysRepository paysRepository;

	public Object ajoutPays(Pays pays) {
		Pays existingPays = paysRepository.findByCodePays(pays.getCodePays());

		if (existingPays == null && pays.getCodePays() instanceof Long) {
			pays.setStatus("ACTIVE");
			return paysRepository.save(pays);
		} else {
			existingPays.setStatus("ACTIVE");
			return paysRepository.save(existingPays);
		}
	}

	public Iterable<Pays> toutPays() {
		return paysRepository.findAll();
	}

	public Optional<Pays> retournerPays(final Long codePays) {
		return paysRepository.findById(codePays);
	}

	public Object modifierPays(Pays nouveauPays, Long id) {
		Pays existePays = paysRepository.findByCodePays(id);
		if (existePays != null && nouveauPays.getStatus() !="DELETED") {
			existePays.setCodePays(nouveauPays.getCodePays());
			existePays.setStatus(nouveauPays.getStatus());
			existePays.setNomPays(nouveauPays.getNomPays());
			return paysRepository.save(existePays);
		} else {
			return "Country not found";
		}
	}

	public void supprimerPays(Long codePays) {
		Pays pays = paysRepository.findByCodePays(codePays);
		pays.setStatus("DELETED");
		paysRepository.save(pays);
	}

}
