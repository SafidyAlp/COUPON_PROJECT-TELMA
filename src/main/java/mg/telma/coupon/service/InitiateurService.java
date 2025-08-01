package mg.telma.coupon.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mg.telma.coupon.model.Initiateur;
import mg.telma.coupon.repository.InitiateurRepository;


@Service
public class InitiateurService {

	@Autowired
	private InitiateurRepository initiateurRepository;

	public Initiateur ajoutInitiateur(Initiateur initiateur) {
		String nomMaj = initiateur.getNomInitiateur().toUpperCase();
		initiateur.setNomInitiateur(nomMaj);
		return initiateurRepository.save(initiateur);
	}

	public Iterable<Initiateur> toutInitiateur(){
		return initiateurRepository.findAll();
	}

	public Optional<Initiateur> retournerInitiateur(String id){
		return initiateurRepository.findById(id);
	}

	public void supprimerInitiateur(String id) {
		initiateurRepository.deleteById(id);
	}

	public Object modifierInitiateur(String cinInitiateur, Initiateur initiateur) {
		Initiateur existInitiateur = initiateurRepository.findByCinInitiateur(cinInitiateur);
		if(existInitiateur!= null) {
			existInitiateur.setCinInitiateur(initiateur.getCinInitiateur());
			existInitiateur.setNomInitiateur(initiateur.getNomInitiateur().toUpperCase());
			existInitiateur.setPrenomInitiateur(initiateur.getPrenomInitiateur());
			return initiateurRepository.save(existInitiateur);
		} else {
			return "Sender not found";
		}
	}
}
