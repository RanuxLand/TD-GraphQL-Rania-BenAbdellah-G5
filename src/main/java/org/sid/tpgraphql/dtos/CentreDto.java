package org.sid.tpgraphql.dtos;


import java.util.List;

public record CentreDto(
        String nom,
        String adresse,
        List<Long> etudiantsIds
) { }
