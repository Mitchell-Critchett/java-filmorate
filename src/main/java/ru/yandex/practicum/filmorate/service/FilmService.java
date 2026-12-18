package ru.yandex.practicum.filmorate.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.handler.exceptions.ValidationException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.storage.film.FilmStorage;
import ru.yandex.practicum.filmorate.storage.user.UserStorage;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

@Slf4j
@Service
public class FilmService {

    private final FilmStorage filmStorage;
    private final UserStorage userStorage;

    @Autowired
    public FilmService(FilmStorage filmStorage,
                       UserStorage userStorage) {
        this.filmStorage = filmStorage;
        this.userStorage = userStorage;
    }

    public Film create(Film film) {
        return filmStorage.create(film);
    }

    public Film update(Film film) {
        return filmStorage.update(film);
    }

    public Film findById(int id) {
        return filmStorage.findById(id);
    }

    public Collection<Film> findAll() {
        return filmStorage.findAll();
    }

    public void addLike(int id, int userId) {
        Film film = filmStorage.findById(id);
        userStorage.findById(userId);

        film.getLikes().add(userId);

        log.info("Пользователь {} поставил лайк фильму {}", userId, id);
    }

    public void removeLike(int id, int userId) {
        Film film = filmStorage.findById(id);
        userStorage.findById(userId);

        film.getLikes().remove(userId);

        log.info("Пользователь {} удалил лайк фильма {}", userId, id);
    }

    public List<Film> findPopular(int count) {
        if (count < 0) {
            throw new ValidationException(
                    "Количество фильмов не может быть отрицательным"
            );
        }

        log.debug("Получение {} популярных фильмов", count);

        return filmStorage.findAll()
                .stream()
                .sorted(Comparator
                        .comparingInt((Film film) -> film.getLikes().size())
                        .reversed()
                        .thenComparingInt(Film::getId))
                .limit(count)
                .toList();
    }
}