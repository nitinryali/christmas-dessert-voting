package com.christmas.dessert.voting.christmas_dessert_voting.voting.domain;

import java.util.List;
import java.util.UUID;

public record VotingResultsDTO(
        UUID votingId,
        String votingName,
        List<DessertResultDTO> results) {
}