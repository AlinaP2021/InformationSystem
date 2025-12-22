package org.example.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Country {
    AUSTRALIA("AU", "Australia", "Australia"),
    RUSSIA("RU", "Russia", "Russian Federation"),
    USA ("US", "USA", "United States of America");

    private final String code;
    private final String shortName;
    private final String fullName;
}
