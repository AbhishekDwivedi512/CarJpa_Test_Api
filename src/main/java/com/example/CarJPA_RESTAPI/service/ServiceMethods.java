package com.example.CarJPA_RESTAPI.service;

import com.example.CarJPA_RESTAPI.entity.Car;

import java.util.List;
import java.util.Optional;

public interface ServiceMethods {

    Car Save(Car car);
    Optional<Car> findByID(int vid);
    List<Car> findAll();
    List<Car> findByBrand(String brand);
    List<Car> findAllByModal(String modal);

    Optional<Car> deleteById(int vid);
}
