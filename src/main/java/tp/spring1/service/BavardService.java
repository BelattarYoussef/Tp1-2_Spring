package tp.spring1.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class BavardService {

    private String nom = "youssef";


    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String parler() {
        System.out.println("Je suis " + nom + " de la classe " + this.getClass().getSimpleName());
        return null;
    }

    @PostConstruct
    private void postConstruct() {
        System.out.println(">>> BavardService a été créé par Spring !");
    }
}
