package ru.yandex.practicum.filmorate.storage.user;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.handler.exceptions.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@Component
public class InMemoryUserStorage implements UserStorage {

    private final Map<Integer, User> users = new LinkedHashMap<>();
    private int nextId = 1;

    @Override
    public User create(User user) {
        user.setId(nextId++);
        users.put(user.getId(), user);

        log.info("Создание пользователя: {}", user.getLogin());

        return user;
    }

    @Override
    public User update(User user) {
        User existingUser = findById(user.getId());

        user.setFriends(new HashSet<>(existingUser.getFriends()));
        users.put(user.getId(), user);

        log.info("Обновление пользователя с id={}", user.getId());

        return user;
    }

    @Override
    public User findById(int id) {
        User user = users.get(id);

        if (user == null) {
            throw new NotFoundException(
                    "Пользователь с id=" + id + " не найден"
            );
        }

        return user;
    }

    @Override
    public Collection<User> findAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public void delete(int id) {
        findById(id);
        users.remove(id);

        log.info("Удаление пользователя с id={}", id);
    }
}
