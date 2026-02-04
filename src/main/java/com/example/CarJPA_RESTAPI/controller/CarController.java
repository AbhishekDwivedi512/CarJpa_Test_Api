package com.example.CarJPA_RESTAPI.controller;

import com.example.CarJPA_RESTAPI.entity.Car;
import com.example.CarJPA_RESTAPI.service.ServiceMethods;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class CarController {

    @Autowired
    ServiceMethods serviceMethods;

    @PostMapping("/save")

    public Car save(@RequestBody Car car){

        return serviceMethods.Save(car);
    }

    @GetMapping("/findById/{vid}")

    public Optional<Car> findById(@PathVariable int vid){
        return serviceMethods.findByID(vid);
    }
    @GetMapping("/findByAll")
    public List<Car> findByALl(){
        return serviceMethods.findAll();
    }
    @GetMapping("/findByBrand/{brand}")
    public List<Car> findByBrand(@PathVariable String brand){
        return serviceMethods.findByBrand(brand);
    }
    @GetMapping("/findByModal/{modal}")
    public List<Car> findByModal(@PathVariable String modal){
        return serviceMethods.findAllByModal(modal);
    }

    @DeleteMapping("/car/delete/{vid}")
    public Optional<Car> deleteById(@PathVariable int vid){
        return serviceMethods.deleteById(vid);
    }

}
