package com.example.CarJPA_RESTAPI.repository;

import com.example.CarJPA_RESTAPI.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarJpa extends JpaRepository<Car,Integer> {
    Optional<Car> findById(int vid);

    List<Car> findByBrand(String brand);

    List<Car> findAllByModal(String modal);


    Optional<Car> deleteById(int vid);
}
