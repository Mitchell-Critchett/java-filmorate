package ru.yandex.practicum.filmorate.storage.film;

import ru.yandex.practicum.filmorate.model.Film;

import java.util.Collection;

/** Хранилище фильмов. */
public interface FilmStorage {

    /** Сохраняет запись и возвращает её с присвоенным идентификатором. */
    Film create(Film film);

    /** Обновляет запись по её идентификатору и возвращает обновлённые данные. */
    Film update(Film film);

    /** Возвращает фильм по идентификатору. */
    Film findById(int id);

    /** Возвращает все записи из хранилища. */
    Collection<Film> findAll();

    /** Удаляет фильм по идентификатору. */
    void delete(int id);
}