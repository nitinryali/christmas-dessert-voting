package com.christmas.dessert.voting.christmas_dessert_voting.voting.domain;

import java.util.UUID;

public record DessertResultDTO(
        UUID dessertId,
        String name,
        int numberOfVotes,
        int votePosition) {
}