package ru.pokul.MyUiRestDbServiceLr8.service;

import ru.pokul.MyUiRestDbServiceLr8.dto.UserDto;
import ru.pokul.MyUiRestDbServiceLr8.entity.User;

import java.util.List;

public interface UserService {

    void saveUser(UserDto userDto);

    User findUserByEmail(String email);

    List<UserDto> findAllUsers();
}
