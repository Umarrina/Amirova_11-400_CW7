package ru.kpfu.itis.group400.amirova.dao.impl;

import ru.kpfu.itis.group400.amirova.dao.UserDao;
import ru.kpfu.itis.group400.amirova.entity.User;
import ru.kpfu.itis.group400.amirova.util.DatabaseConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao {

    private final Connection connection = DatabaseConnectionUtil.getConnection();
    @Override
    public List<User> getAll() {
        String sql = "select * from users";
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            List<User> users = new ArrayList<>();
            if (resultSet != null) {
                while (resultSet.next()) {
                    users.add(
                            new User(
                                    resultSet.getInt("id"),
                                    resultSet.getString("name"),
                                    resultSet.getString("lastName"),
                                    resultSet.getString("login"),
                                    resultSet.getString("password"),
                                    resultSet.getString("profilePhoto")
                            ));
                }
            }
            return users;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void save(User user) {
        String sql = "insert into users (name, lastname, login, password, profilePhoto) values (?, ?, ?, ?, ?)";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getLastName());
            preparedStatement.setString(3, user.getLogin());
            preparedStatement.setString(4, user.getPassword());
            preparedStatement.setString(5, user.getImagePath());
            preparedStatement.execute();
        } catch  (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public User getById(Integer id) {
        return null;
    }
@Override
    public User getByLogin(String login) {
        String sql = "select * from users where login = ?";
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, login);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return new User(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("lastName"),
                        resultSet.getString("login"),
                        resultSet.getString("password"),
                        resultSet.getString("profilePhoto")
                );
            }

            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



    }
}
