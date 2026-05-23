package io.github.szabolcs5.cars.model;

import lombok.*;
import org.hibernate.annotations.Check;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import java.sql.Timestamp;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Car")
@Check(constraints = "price >= 0")
public class Car extends BaseEntity {
    @Column(nullable = false)
    private String make;
    @Column(nullable = false)
    private String model;
    @Column(nullable = false)
    private String city;
    private Integer numberOfVehicleOwners;
    private Double price;
    private Timestamp lastViewedAt;
    private Timestamp lastModifiedAt;
    @ManyToOne
    private User user;
}
