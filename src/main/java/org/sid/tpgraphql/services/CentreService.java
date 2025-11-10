package org.sid.tpgraphql.services;

import org.sid.tpgraphql.model.Centre;
import org.sid.tpgraphql.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {

    @Autowired
    private CentreRepository centreRepository;

    public List<Centre> centres() {
        return centreRepository.findAll();
    }

    public Centre getCentre(Long id) {
        return centreRepository.findById(id).orElse(null);
    }

    public Centre addCentre(Centre centre) {
        return centreRepository.save(centre);
    }

    public Centre updateCentre(Long id, Centre newCentre) {
        return centreRepository.findById(id)
                .map(existingCentre -> {
                    existingCentre.setNom(newCentre.getNom());
                    existingCentre.setAdresse(newCentre.getAdresse());
                    return centreRepository.save(existingCentre);
                })
                .orElse(null);
    }

    public String deleteCentre(Long id) {
        if (centreRepository.findById(id).isPresent()) {
            centreRepository.deleteById(id);
            return String.format("Le centre %s a été supprimé avec succès.", id);
        } else {
            return String.format("Le centre %s n'existe pas.", id);
        }
    }
}