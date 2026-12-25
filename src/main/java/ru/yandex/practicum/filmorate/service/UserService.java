package ru.yandex.practicum.filmorate.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.handler.exceptions.ValidationException;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.storage.user.UserStorage;

import java.util.Collection;
import java.util.List;

@Slf4j
@Service
public class UserService {

    private final UserStorage userStorage;

    @Autowired
    public UserService(UserStorage userStorage) {
        this.userStorage = userStorage;
    }

    public User create(User user) {
        setDefaultName(user);
        return userStorage.create(user);
    }

    public User update(User user) {
        setDefaultName(user);
        return userStorage.update(user);
    }

    public User findById(int id) {
        return userStorage.findById(id);
    }

    public Collection<User> findAll() {
        return userStorage.findAll();
    }

    //Перенёс проверку выше чтобы сразу проверять самого себя
    public void addFriend(int id, int friendId) {
        if (id == friendId) {
            throw new ValidationException(
                    "Нельзя добавить самого себя в друзья"
            );
        }

        User user = userStorage.findById(id);
        User friend = userStorage.findById(friendId);

        user.getFriends().add(friendId);
        friend.getFriends().add(id);

        log.info("Пользователи {} и {} стали друзьями", id, friendId);
    }

    public void removeFriend(int id, int friendId) {
        User user = userStorage.findById(id);
        User friend = userStorage.findById(friendId);

        user.getFriends().remove(friendId);
        friend.getFriends().remove(id);

        log.info("Дружба между {} и {} удалена", id, friendId);
    }

    public List<User> findFriends(int id) {
        User user = userStorage.findById(id);

        return user.getFriends()
                .stream()
                .map(userStorage::findById)
                .toList();
    }

    public List<User> findCommonFriends(int id, int otherId) {
        User user = userStorage.findById(id);
        User other = userStorage.findById(otherId);

        return user.getFriends()
                .stream()
                .filter(other.getFriends()::contains)
                .map(userStorage::findById)
                .toList();
    }

    private void setDefaultName(User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            user.setName(user.getLogin());
        }
    }
}
