package ru.kpfu.itis.group400.amirova.entity;

public class User {

    private Integer id;
    private String name;
    private String lastName;
    private String login;
    private String password;
    private String imagePath;

    public User() {
    }

    public User(Integer id, String name, String lastName, String login, String password, String imagePath) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.login = login;
        this.password = password;
        this.imagePath = imagePath;
    }

    public User(String name, String lastName, String login, String password, String imagePath) {
        this.name = name;
        this.lastName = lastName;
        this.login = login;
        this.password = password;
        this.imagePath = imagePath;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getImagePath() {
        return imagePath;
    }
}
