package com.vini.service;

import com.vini.exception.CarNotFoundExceptinon;

import java.util.Scanner;

public interface CarService {
    boolean addCar(Scanner scanner);
    void updateCar(Scanner scanner) throws CarNotFoundExceptinon;
    void deleteCar(Scanner scanner) throws CarNotFoundExceptinon;
    void getCar(Scanner scanner) throws CarNotFoundExceptinon;
    void getCars();
}
