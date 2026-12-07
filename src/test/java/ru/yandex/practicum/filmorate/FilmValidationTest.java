package ru.yandex.practicum.filmorate;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.filmorate.model.Film;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FilmValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUp() {
        ValidatorFactory factory =
                Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldPassValidationWhenFilmIsValid() {
        Film film = new Film();
        film.setName("Интерстеллар");
        film.setDescription("Фантастический фильм");
        film.setReleaseDate(LocalDate.of(2014, 11, 7));
        film.setDuration(169);

        assertTrue(validator.validate(film).isEmpty());
    }

    @Test
    void shouldFailWhenNameIsBlank() {
        Film film = new Film();
        film.setName(" ");
        film.setDescription("Описание");
        film.setReleaseDate(LocalDate.of(2014, 11, 7));
        film.setDuration(120);

        assertFalse(validator.validate(film).isEmpty());
    }

    @Test
    void shouldFailWhenDescriptionIsTooLong() {
        Film film = new Film();
        film.setName("Фильм");
        film.setDescription("a".repeat(201));
        film.setReleaseDate(LocalDate.of(2014, 11, 7));
        film.setDuration(120);

        assertFalse(validator.validate(film).isEmpty());
    }

    @Test
    void shouldPassWhenDescriptionHas200Characters() {
        Film film = new Film();
        film.setName("Фильм");
        film.setDescription("a".repeat(200));
        film.setReleaseDate(LocalDate.of(2014, 11, 7));
        film.setDuration(120);

        assertTrue(validator.validate(film).isEmpty());
    }

    @Test
    void shouldFailWhenReleaseDateIsBeforeMinimum() {
        Film film = new Film();
        film.setName("Фильм");
        film.setDescription("Описание");
        film.setReleaseDate(LocalDate.of(1895, 12, 27));
        film.setDuration(120);

        assertFalse(validator.validate(film).isEmpty());
    }

    @Test
    void shouldPassWhenReleaseDateIsMinimum() {
        Film film = new Film();
        film.setName("Фильм");
        film.setDescription("Описание");
        film.setReleaseDate(LocalDate.of(1895, 12, 28));
        film.setDuration(120);

        assertTrue(validator.validate(film).isEmpty());
    }

    @Test
    void shouldFailWhenDurationIsZeroOrNegative() {
        Film film = new Film();
        film.setName("Фильм");
        film.setDescription("Описание");
        film.setReleaseDate(LocalDate.of(2014, 11, 7));
        film.setDuration(0);

        assertFalse(validator.validate(film).isEmpty());

        film.setDuration(-10);

        assertFalse(validator.validate(film).isEmpty());
    }
}
