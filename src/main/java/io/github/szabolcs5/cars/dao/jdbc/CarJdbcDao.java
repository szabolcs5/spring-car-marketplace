package io.github.szabolcs5.cars.dao.jdbc;

import com.mysql.jdbc.Statement;
import io.github.szabolcs5.cars.dao.CarDao;
import io.github.szabolcs5.cars.exception.RepositoryException;
import io.github.szabolcs5.cars.model.Car;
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
public class CarJdbcDao implements CarDao {
    @Autowired
    private DataSource dataSource;

    @Override
    public Car saveAndFlush(Car car) {
        try (Connection connection = dataSource.getConnection()) {
            if (Objects.isNull(car.getId())) {
                PreparedStatement preparedStatement = connection
                        .prepareStatement("INSERT INTO Car (id, make, model, city,"
                                + " number_of_vehicle_owners, price) "
                                + "VALUES(default, ?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS);
                preparedStatement.setString(1, car.getMake());
                preparedStatement.setString(2, car.getModel());
                preparedStatement.setString(3, car.getCity());
                preparedStatement.setInt(4, car.getNumberOfVehicleOwners());
                preparedStatement.setDouble(5, car.getPrice());
                preparedStatement.executeUpdate();
                ResultSet returnedKeys = preparedStatement.getGeneratedKeys();
                if (returnedKeys.next()) {
                    car.setId(returnedKeys.getLong(1));
                } else {
                    throw new SQLException("Car cannot be created!");
                }
                log.info("Car ad created in the database! {}", car);
            } else {
                PreparedStatement preparedStatement = connection.prepareStatement("UPDATE Car SET "
                        + "make = ?, model = ?, city = ?, number_of_vehicle_owners = ?, price = ?"
                        + "WHERE id = ?;");
                preparedStatement.setString(1, car.getMake());
                preparedStatement.setString(2, car.getModel());
                preparedStatement.setString(3, car.getCity());
                preparedStatement.setInt(4, car.getNumberOfVehicleOwners());
                preparedStatement.setDouble(5, car.getPrice());
                preparedStatement.setLong(6, car.getId());
                preparedStatement.executeUpdate();
                log.info("Car updated successful!");
            }
            return car;
        } catch (SQLException e) {
            log.error("Error when creating/updating car!", e);
            throw new RepositoryException("Error when creating/updating car!", e);
        }
    }

    @Override
    public Collection<Car> findAll() {
        Collection<Car> cars = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM Car;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Car car = new Car();
                car.setId(resultSet.getLong("id"));
                car.setMake(resultSet.getString("make"));
                car.setModel(resultSet.getString("model"));
                car.setCity(resultSet.getString("city"));
                car.setNumberOfVehicleOwners(resultSet.getInt("number_of_vehicle_owners"));
                car.setPrice(resultSet.getDouble("price"));
                cars.add(car);
            }
            log.info("Returning the list of cars!");
        } catch (SQLException e) {
            log.error("Error in findAll!", e);
            throw new RepositoryException("Error in findAll!", e);
        }
        return cars;
    }

    @Override
    public Optional<Car> findById(Long id) {
        Car car = null;
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM Car WHERE id = ?;");
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                car = new Car();
                car.setId(resultSet.getLong("id"));
                car.setMake(resultSet.getString("make"));
                car.setModel(resultSet.getString("model"));
                car.setCity(resultSet.getString("city"));
                car.setNumberOfVehicleOwners(resultSet.getInt("number_of_vehicle_owners"));
                car.setPrice(resultSet.getDouble("price"));
            }
            log.info("Giving back a car with the {} id!", id);
        } catch (SQLException e) {
            log.error("Error in findByID!", e);
            throw new RepositoryException("Error in findByID!", e);
        }
        return Objects.nonNull(car) ? Optional.of(car) : Optional.empty();
    }

    @Override
    public void deleteById(Long id) {
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM Car WHERE id = ?;");
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
            log.info("Car with the {} id has been deleted!", id);
        } catch (SQLException e) {
            log.error("Error in deleteById!", e);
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
    public Collection<Car> findByCity(String city) {
        Collection<Car> cars = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("SELECT * FROM Car WHERE city LIKE CONCAT('%', ?, '%');");
            preparedStatement.setString(1, city);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Car car = new Car();
                car.setId(resultSet.getLong("id"));
                car.setMake(resultSet.getString("make"));
                car.setModel(resultSet.getString("model"));
                car.setCity(resultSet.getString("city"));
                car.setNumberOfVehicleOwners(resultSet.getInt("number_of_vehicle_owners"));
                car.setPrice(resultSet.getDouble("price"));
                cars.add(car);
            }
            log.info("Giving back the cars list from a specific city!");
        } catch (SQLException e) {
            log.error("Error in findByCity!", e);
            throw new RepositoryException("Error in findByCity!", e);
        }
        return cars;
    }

    @Override
    public Collection<Car> findByLastModifiedAt(Date date) {
        return null;
    }
}
