package io.github.szabolcs5.cars.dao;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

@Configuration
@Profile("jdbc")
public class DataSourceFactory {
    @Value("${poolSize:10}")
    private Integer poolSize;
    @Value("${dbDriver}")
    private String driver;
    @Value("${dbUrl}")
    private String url;
    @Value("${dbUser:cars_app}")
    private String username;
    @Value("${dbPass}")
    private String password;

    @Bean
    public DataSource getDataSource() {
        HikariDataSource hikariDataSource = new HikariDataSource();
        hikariDataSource.setMaximumPoolSize(poolSize);
        hikariDataSource.setDriverClassName(driver);
        hikariDataSource.setJdbcUrl(url);
        hikariDataSource.setUsername(username);
        hikariDataSource.setPassword(password);

        return hikariDataSource;
    }
}
