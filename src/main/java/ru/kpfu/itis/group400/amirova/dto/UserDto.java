package ru.kpfu.itis.group400.amirova.dto;

public class UserDto {
    private String name;
    private String lastName;
    private String login;

    public UserDto(String name, String lastName, String login) {
        this.name = name;
        this.login = login;
    }

    public String getName() {
        return name;
    }


    public String getLogin() {
        return login;
    }
}
