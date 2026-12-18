package ru.yandex.practicum.filmorate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.filmorate.handler.exceptions.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.service.FilmService;
import ru.yandex.practicum.filmorate.service.UserService;
import ru.yandex.practicum.filmorate.storage.film.InMemoryFilmStorage;
import ru.yandex.practicum.filmorate.storage.user.InMemoryUserStorage;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {

    private UserService userService;
    private FilmService filmService;

    @BeforeEach
    void setUp() {
        InMemoryUserStorage userStorage = new InMemoryUserStorage();
        InMemoryFilmStorage filmStorage = new InMemoryFilmStorage();

        userService = new UserService(userStorage);
        filmService = new FilmService(filmStorage, userStorage);
    }

    @Test
    void friendshipShouldBeMutual() {
        User first = createUser("first");
        User second = createUser("second");

        userService.addFriend(first.getId(), second.getId());

        assertTrue(first.getFriends().contains(second.getId()));
        assertTrue(second.getFriends().contains(first.getId()));
    }

    @Test
    void shouldNotDuplicateFriends() {
        User first = createUser("first");
        User second = createUser("second");

        userService.addFriend(first.getId(), second.getId());
        userService.addFriend(first.getId(), second.getId());

        assertEquals(1, first.getFriends().size());
        assertEquals(1, second.getFriends().size());
    }

    @Test
    void shouldRemoveFriendship() {
        User first = createUser("first");
        User second = createUser("second");

        userService.addFriend(first.getId(), second.getId());
        userService.removeFriend(first.getId(), second.getId());

        assertTrue(first.getFriends().isEmpty());
        assertTrue(second.getFriends().isEmpty());
    }

    @Test
    void shouldFindCommonFriends() {
        User first = createUser("first");
        User second = createUser("second");
        User third = createUser("third");

        userService.addFriend(first.getId(), third.getId());
        userService.addFriend(second.getId(), third.getId());

        assertEquals(
                List.of(third),
                userService.findCommonFriends(
                        first.getId(), second.getId()
                )
        );
    }

    @Test
    void shouldNotDuplicateLikes() {
        User user = createUser("first");
        Film film = createFilm("Film");

        filmService.addLike(film.getId(), user.getId());
        filmService.addLike(film.getId(), user.getId());

        assertEquals(1, film.getLikes().size());
    }

    @Test
    void shouldRemoveLike() {
        User user = createUser("first");
        Film film = createFilm("Film");

        filmService.addLike(film.getId(), user.getId());
        filmService.removeLike(film.getId(), user.getId());

        assertTrue(film.getLikes().isEmpty());
    }

    @Test
    void shouldFindPopularFilms() {
        User user = createUser("first");

        Film first = createFilm("First film");
        Film second = createFilm("Second film");

        filmService.addLike(second.getId(), user.getId());

        assertEquals(
                List.of(second, first),
                filmService.findPopular(10)
        );

        assertEquals(
                List.of(second),
                filmService.findPopular(1)
        );
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        assertThrows(
                NotFoundException.class,
                () -> userService.findById(999)
        );
    }

    @Test
    void shouldThrowExceptionWhenFilmNotFound() {
        assertThrows(
                NotFoundException.class,
                () -> filmService.findById(999)
        );
    }

    private User createUser(String login) {
        User user = new User();
        user.setLogin(login);
        user.setEmail(login + "@mail.com");
        user.setBirthday(LocalDate.of(2000, 1, 1));

        return userService.create(user);
    }

    private Film createFilm(String name) {
        Film film = new Film();
        film.setName(name);
        film.setDescription("Описание фильма");
        film.setDuration(120);
        film.setReleaseDate(LocalDate.of(2000, 1, 1));

        return filmService.create(film);
    }
}