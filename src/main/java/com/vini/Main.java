package com.vini;

import com.vini.controller.CarController;
import com.vini.exception.CarNotFoundExceptinon;


public class Main {

    public static void main(String[] args) throws CarNotFoundExceptinon {
        CarController carController = new CarController();
        carController.menu();
    }
}
