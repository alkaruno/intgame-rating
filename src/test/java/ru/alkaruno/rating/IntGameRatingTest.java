package ru.alkaruno.rating;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class IntGameRatingTest {

    private final IntGameRating rating = new IntGameRating();

    @Test
    void emptyList() {
        assertThat(rating.getPlaces(null))
            .isInstanceOf(List.class)
            .isEmpty();
        assertThat(rating.getPlaces(List.of()))
            .isInstanceOf(List.class)
            .isEmpty();
    }

    @ParameterizedTest
    @CsvSource(value = {"1,80", "2,78", "3,76", "4,74", "5,73", "6,72", "7,71", "77,1", "78,0", "80,0"})
    void testGetPoints(int place, int points) {
        assertThat(rating.getPoints(place)).isEqualTo(points);
    }

    @ParameterizedTest
    @CsvSource(value = {
        "25 24 24 23 23 23 22 20 20,1 2-3 2-3 4-6 4-6 4-6 7 8-9 8-9",
        "25.5 25.5 25.5 25 22,1-3 1-3 1-3 4 5"
    })
    void testGetPlaces(String pointsValue, String placesValue) {
        List<BigDecimal> points = Arrays.stream(StringUtils.split(pointsValue, " ")).map(BigDecimal::new).toList();
        List<String> places = List.of(StringUtils.split(placesValue, " "));

        assertThat(rating.getPlaces(points)).isEqualTo(places);
    }

    @Test
    void testCityPattern() {
        List.of("Грозный", "г Грозный", "г. Грозный", "г.Грозный")
            .forEach(cityName -> assertThat(rating.getCity(cityName)).isEqualTo("Грозный"));
    }

}
