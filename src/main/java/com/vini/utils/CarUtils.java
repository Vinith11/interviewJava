package com.vini.utils;

import com.vini.model.Car;

import java.util.*;

public class CarUtils {
    public boolean isCarExist(List<Car> car, int id) {
        for (Car c : car) {
            if (c.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public Optional<Car> getCarById(List<Car> car, int id) {
        for (Car c : car) {
            if (c.getId() == id) {
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }
}
