package mg.telma.coupon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import mg.telma.coupon.security.User;

import java.util.List;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    public void sendMail(List<String> adminEmails, User newUser) {
        if (adminEmails == null || adminEmails.isEmpty()) return;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(adminEmails.toArray(new String[0])); // Plusieurs destinataires
        message.setSubject("Nouvel utilisateur en attente d'activation");
        message.setText("Un nouvel utilisateur vient de s'enregistrer.\n\n" +
                "Nom d'utilisateur : " + newUser.getUserName() + "\n" +
                "Numéro : " + newUser.getNumber() + "\n\n" +
                "Merci de l’activer depuis l’interface admin.");

        mailSender.send(message);
    }
    public void envoyerMailActivation(User user) {
        if (user.getEmail() == null || user.getEmail().isEmpty()) return;

        String statut = user.isStatus() ? "activé" : "désactivé";
        String message = "Bonjour " + user.getUserName() + ",\n\n" +
                         "Votre compte a été " + statut + " par l'administrateur.\n" +
                         "Vous pouvez maintenant " + (user.isStatus() ? "vous connecter." : "ne plus accéder au service.") + "\n\n" +
                         "Merci.";

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setFrom(from); // déjà injecté avec @Value
        mail.setTo(user.getEmail());
        mail.setSubject("Mise à jour du statut de votre compte");
        mail.setText(message);

        mailSender.send(mail);
    }

}
