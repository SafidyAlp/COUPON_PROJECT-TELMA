package mg.telma.coupon.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mg.telma.coupon.model.Agence;
import mg.telma.coupon.repository.AgenceRepository;


@Service
public class AgencyService {

	@Autowired
	private AgenceRepository agenceRepository;

	public Object ajoutAgence(Agence agence) {
		agence.setStatutA("ACTIVE");
		return agenceRepository.save(agence);
	}

	public void supprimerAgence(String idAgence) {
		Agence agence = agenceRepository.findByIdAgence(idAgence);
		agence.setStatutA("DELETED");
		agenceRepository.save(agence);
	}

	public Iterable<Agence> toutAgences() {
		return agenceRepository.findAll();
	}

	public Optional<Agence> retournerAgence(final String id) {
		return agenceRepository.findById(id);
	}

	public Object modifierAgence(Agence agence, String idAgence) {
		Agence existAgence = agenceRepository.findByIdAgence(idAgence);
		existAgence.setIdAgence(agence.getIdAgence());
		existAgence.setNomAgence(agence.getNomAgence());
		existAgence.setAddressAgence(agence.getAddressAgence());
		existAgence.setStatutA(agence.getStatutA());
		existAgence.setPays(agence.getPays());
		return agenceRepository.save(existAgence);
	}
}
