package com.example.CarJPA_RESTAPI.service.carserviceimplementation;

import com.example.CarJPA_RESTAPI.entity.Car;
import com.example.CarJPA_RESTAPI.repository.CarJpa;
import com.example.CarJPA_RESTAPI.service.ServiceMethods;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarServiceImplementation implements ServiceMethods {

    @Autowired
    CarJpa carJpa;

    @Override
    public Car Save(Car car) {
        return carJpa.save(car);
    }

    @Override
    public Optional<Car> findByID(int vid) {
        return carJpa.findById(vid);
    }

    @Override
    public List<Car> findAll() {
        return carJpa.findAll();
    }

    @Override
    public List<Car> findByBrand(String brand) {
        return carJpa.findByBrand(brand);
    }

    @Override
    public List<Car> findAllByModal(String modal) {
        return carJpa.findAllByModal(modal);
    }

    @Override
    public Optional<Car> deleteById(int vid) {

        return carJpa.deleteById(vid);


    }


}
