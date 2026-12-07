package ru.yandex.practicum.filmorate;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.filmorate.model.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUp() {
        ValidatorFactory factory =
                Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldPassValidationWhenUserIsValid() {
        User user = new User();
        user.setEmail("test@mail.com");
        user.setLogin("testuser");
        user.setName("Тестовый пользователь");
        user.setBirthday(LocalDate.of(2000, 1, 1));

        assertTrue(validator.validate(user).isEmpty());
    }

    @Test
    void shouldFailWhenEmailIsBlank() {
        User user = createValidUser();
        user.setEmail(" ");

        assertFalse(validator.validate(user).isEmpty());
    }

    @Test
    void shouldFailWhenEmailIsInvalid() {
        User user = createValidUser();
        user.setEmail("testmail.com");

        assertFalse(validator.validate(user).isEmpty());
    }

    @Test
    void shouldFailWhenLoginIsBlank() {
        User user = createValidUser();
        user.setLogin(" ");

        assertFalse(validator.validate(user).isEmpty());
    }

    @Test
    void shouldFailWhenLoginContainsSpaces() {
        User user = createValidUser();
        user.setLogin("test user");

        assertFalse(validator.validate(user).isEmpty());
    }

    @Test
    void shouldPassWhenNameIsEmpty() {
        User user = createValidUser();
        user.setName(null);

        assertTrue(validator.validate(user).isEmpty());
    }

    @Test
    void shouldFailWhenBirthdayIsInFuture() {
        User user = createValidUser();
        user.setBirthday(LocalDate.now().plusDays(1));

        assertFalse(validator.validate(user).isEmpty());
    }

    @Test
    void shouldPassWhenBirthdayIsToday() {
        User user = createValidUser();
        user.setBirthday(LocalDate.now());

        assertTrue(validator.validate(user).isEmpty());
    }

    @Test
    void shouldFailWhenBirthdayIsNull() {
        User user = createValidUser();
        user.setBirthday(null);

        assertFalse(validator.validate(user).isEmpty());
    }

    private User createValidUser() {
        User user = new User();
        user.setEmail("test@mail.com");
        user.setLogin("testuser");
        user.setName("Тестовый пользователь");
        user.setBirthday(LocalDate.of(2000, 1, 1));
        return user;
    }
}
