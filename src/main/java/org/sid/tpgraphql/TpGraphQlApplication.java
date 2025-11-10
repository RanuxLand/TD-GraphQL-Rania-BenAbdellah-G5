package org.sid.tpgraphql;

import org.sid.tpgraphql.enums.Genre;
import org.sid.tpgraphql.model.Centre;
import org.sid.tpgraphql.model.Etudiant;
import org.sid.tpgraphql.repositories.CentreRepository;
import org.sid.tpgraphql.repositories.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpGraphQlApplication implements CommandLineRunner {

    private final EtudiantRepository etudiantRepository;
    private final CentreRepository centreRepository;


    public TpGraphQlApplication(EtudiantRepository etudiantRepository,
                                CentreRepository centreRepository) {
        this.etudiantRepository = etudiantRepository;
        this.centreRepository = centreRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(TpGraphQlApplication.class, args);
    }

    @Override
    public void run(String... args) {

        Centre centre1 = Centre.builder()
                .nom("Maarif")
                .adresse("Biranzarane")
                .build();
        centreRepository.save(centre1);

        Centre centre2 = Centre.builder()
                .nom("Oranges")
                .adresse("Oulfa")
                .build();
        centreRepository.save(centre2);

        Etudiant et1 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Brahim")
                .genre(Genre.Homme)
                .centre(centre1)
                .build();
        etudiantRepository.save(et1);
    }
}
