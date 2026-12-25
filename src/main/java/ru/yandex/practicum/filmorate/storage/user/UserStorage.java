package ru.yandex.practicum.filmorate.storage.user;

import ru.yandex.practicum.filmorate.model.User;

import java.util.Collection;

/** Хранилище пользователей. */
public interface UserStorage {

    /** Сохраняет запись и возвращает её с присвоенным идентификатором. */
    User create(User user);

    /** Обновляет запись по её идентификатору и возвращает обновлённые данные. */
    User update(User user);

    /** Возвращает пользователя по идентификатору. */
    User findById(int id);

    /** Возвращает все записи из хранилища. */
    Collection<User> findAll();

    /** Удаляет пользователя по идентификатору. */
    void delete(int id);
}