package org.sid.tpgraphql.dto;

import org.sid.tpgraphql.Genre;

public record EtudiantDTO (
        String nom,
        String prenom,
        Genre genre,
        Long centreId
){ }