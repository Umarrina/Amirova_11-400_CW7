package ru.kpfu.itis.group400.amirova.service.impl;

import ru.kpfu.itis.group400.amirova.dao.UserDao;
import ru.kpfu.itis.group400.amirova.dao.impl.UserDaoImpl;
import ru.kpfu.itis.group400.amirova.dto.UserDto;
import ru.kpfu.itis.group400.amirova.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {

    private final UserDao userDao = new UserDaoImpl();

    @Override
    public List<UserDto> getAll() {
        return userDao.getAll().stream().map(
                 u -> new UserDto(u.getName(), u.getLastName(), u.getLogin())
        ).toList();
    }
}
