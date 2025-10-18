package ru.kpfu.itis.group400.amirova.service;

import ru.kpfu.itis.group400.amirova.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> getAll();
}
