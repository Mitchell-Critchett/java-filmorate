package ru.yandex.practicum.filmorate.storage.film;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.handler.exceptions.NotFoundException;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@Component
public class InMemoryFilmStorage implements FilmStorage {

    private final Map<Integer, Film> films = new LinkedHashMap<>();
    private int nextId = 1;

    @Override
    public Film create(Film film) {
        film.setId(nextId++);
        films.put(film.getId(), film);

        log.info("Создание фильма: {}", film.getName());

        return film;
    }

    @Override
    public Film update(Film film) {
        Film existingFilm = findById(film.getId());

        film.setLikes(new HashSet<>(existingFilm.getLikes()));
        films.put(film.getId(), film);

        log.info("Обновление фильма с id={}", film.getId());

        return film;
    }

    @Override
    public Film findById(int id) {
        Film film = films.get(id);

        if (film == null) {
            throw new NotFoundException(
                    "Фильм с id=" + id + " не найден"
            );
        }

        return film;
    }

    @Override
    public Collection<Film> findAll() {
        return new ArrayList<>(films.values());
    }

    @Override
    public void delete(int id) {
        findById(id);
        films.remove(id);

        log.info("Удаление фильма с id={}", id);
    }
}