package io.github.szabolcs5.cars.dao.jdbc;

import com.mysql.jdbc.Statement;
import io.github.szabolcs5.cars.dao.UserDao;
import io.github.szabolcs5.cars.exception.RepositoryException;
import io.github.szabolcs5.cars.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

@Repository
@Profile("jdbc")
@Slf4j
public class UserJdbcDao implements UserDao {
    @Autowired
    private DataSource dataSource;

    @Override
    public User saveAndFlush(User user) {
        try (Connection connection = dataSource.getConnection()) {
            if (Objects.isNull(user.getId())) {
                PreparedStatement preparedStatement = connection
                        .prepareStatement("INSERT INTO User(id, full_name, password, email) VALUES(default, ?, ?, ?);",
                                Statement.RETURN_GENERATED_KEYS);
                preparedStatement.setString(1, user.getFullName());
                preparedStatement.setString(2, user.getPassword());
                preparedStatement.setString(3, user.getEmail());
                preparedStatement.executeUpdate();
                ResultSet returnedKeys = preparedStatement.getGeneratedKeys();
                if (returnedKeys.next()) {
                    user.setId(returnedKeys.getLong(1));
                } else {
                    throw new SQLException("Car cannot be created!");
                }
            } else {
                PreparedStatement preparedStatement = connection.prepareStatement("UPDATE User SET "
                        + "full_name = ?, password = ?, email = ?"
                        + "WHERE id = ?;");
                preparedStatement.setString(1, user.getFullName());
                preparedStatement.setString(2, user.getPassword());
                preparedStatement.setString(3, user.getEmail());
                preparedStatement.setLong(4, user.getId());
                preparedStatement.executeUpdate();
            }
            return user;
        } catch (SQLException e) {
            log.error("Error when creating/updating user!", e);
            throw new RepositoryException("Error when creating/updating user!", e);
        }
    }

    @Override
    public Collection<User> findAll() {
        Collection<User> users = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("SELECT * FROM User;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getLong("id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setPassword(resultSet.getString("password"));
                user.setEmail(resultSet.getString("email"));
                users.add(user);
            }
            return users;
        } catch (SQLException e) {
            log.error("Error when findall user!");
            throw new RepositoryException("Error when findall user!", e);
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        User user = null;
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("SELECT * FROM User WHERE id = ?;");
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                user = new User();
                user.setId(resultSet.getLong("id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setPassword(resultSet.getString("password"));
                user.setEmail(resultSet.getString("email"));
            }
        } catch (SQLException e) {
            log.error("Error when findbyid user!");
            throw new RepositoryException("Error when findbyid user!", e);
        }
        return Objects.nonNull(user) ? Optional.of(user) : Optional.empty();
    }

    @Override
    public void deleteById(Long id) {
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM User WHERE id = ?;");
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            log.error("Error in deleteById!");
            throw new RepositoryException("Error in deleteById!", e);
        }
    }

    @Override
    public void updateByLastViewedAt(Timestamp lastViewedAt, Long id) {

    }

    @Override
    public void updateByLastModifiedAt(Timestamp lastModifiedAt, Long id) {

    }


    @Override
    public Collection<User> findByFullName(String fullName) {
        Collection<User> users = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("SELECT * FROM User WHERE full_name LIKE CONCAT('%', ?, '%');");
            preparedStatement.setString(1, fullName);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getLong("id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setPassword(resultSet.getString("password"));
                user.setEmail(resultSet.getString("email"));
                users.add(user);
            }
            return users;
        } catch (SQLException e) {
            log.error("Error in findByFullName!");
            throw new RepositoryException("Error in findByFullName!", e);
        }
    }

    @Override
    public Collection<User> findByEmail(String email) {
        Collection<User> users = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("SELECT * FROM User WHERE email = ?;");
            preparedStatement.setString(1, email);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getLong("id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setPassword(resultSet.getString("password"));
                user.setEmail(resultSet.getString("email"));
                user.setId(resultSet.getLong("id"));
                users.add(user);
            }
            return users;
        } catch (SQLException e) {
            log.error("Error in findByEmail!");
            throw new RepositoryException("Error in findByEmail!", e);
        }
    }

    @Override
    public Collection<User> findByLastModifiedAt(Date date) {
        return null;
    }
}
