package ru.yandex.practicum.catsgram.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import ru.yandex.practicum.catsgram.exception.ConditionsNotMetException;
import ru.yandex.practicum.catsgram.exception.DuplicatedDataException;
import ru.yandex.practicum.catsgram.exception.NotFoundException;
import ru.yandex.practicum.catsgram.model.User;

import java.time.Instant;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
public class UserService {
    private final Map<Long, User> users = new HashMap<>();

    public Collection<User> findAll() {
        return users.values();
    }

    public User create(@RequestBody User user) {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new ConditionsNotMetException("Имейл должен быть указан");
        } else if (users.containsValue(user.getEmail())) {
            throw new DuplicatedDataException("Этот имейл уже используется");
        }
        user.setId(getNextId());
        user.setRegistrationDate(Instant.now());
        users.put(user.getId(), user);
        return user;
    }

    public User update(@RequestBody User newUser) {
        if (newUser.getId() == null) {
            throw new ConditionsNotMetException("Id должен быть указан");
        }
        if (users.containsKey(newUser.getId())) {
            User oldUser = users.get(newUser.getId());
            if (users.containsValue(newUser.getEmail())) {
                throw new DuplicatedDataException("Этот имейл уже используется");
            }
            if (newUser.getEmail() == null || newUser.getEmail().isBlank() ||
                    newUser.getUsername() == null || newUser.getUsername().isBlank() ||
                    newUser.getPassword() == null || newUser.getPassword().isBlank()) {
                return oldUser;
            }
            oldUser.setEmail(newUser.getEmail());
            return oldUser;
        }
        throw new NotFoundException("Пользователь с id = " + newUser.getId() + " не найден");
    }

/*    public Optional<Long> findUserById(Long id) {
        log.info("===============================================================================================");
        if (users.containsKey(id)) {
            log.info("findUserById. user id = {}", id);
            return Optional.of(id);
        } else {
            log.info("findUserById. Not user with id = {}", id);
            return Optional.empty();
        }
    }*/

    // 2nd implementation
    public Optional<User> findUserById(long id) {
        // 1 option
        //return Optional.ofNullable(users.get(id));
        // 2 option
        return users.containsKey(id) ? Optional.of(users.get(id)) : Optional.empty();
    }

    private long getNextId() {
        long currentMaxId = users.keySet()
                .stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0);
        return ++currentMaxId;
    }


}
