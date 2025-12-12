package com.vini.controller;

import com.vini.exception.CarNotFoundExceptinon;
import com.vini.service.CarServiceImpl;

import java.util.Scanner;

public class CarController {
    CarServiceImpl carService = new CarServiceImpl();
    public void menu() throws CarNotFoundExceptinon {
        System.out.println("Welcome to Car Controller");
        boolean exit = false;
        while(!exit){
            Scanner input = new Scanner(System.in);
            System.out.println("1. Add Car");
            System.out.println("2. Update Car");
            System.out.println("3. Delete Car");
            System.out.println("4. Get all Car");
            System.out.println("5. Get Car by Id");
            System.out.println("6. Quit");

            try {
                switch (input.nextInt()){
                    case 1:
                        carService.addCar(input);
                        break;
                    case 2:
                        carService.updateCar(input);
                        break;
                    case 3:
                        carService.deleteCar(input);
                        break;
                    case 4:
                        carService.getCars();
                        break;
                    case 5:
                        carService.getCar(input);
                        break;
                    case 6:
                        System.out.println("Good Bye!");
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid input");
                }
            }  catch (CarNotFoundExceptinon e) {
                System.out.println(e.getMessage());
            }

        }
    }
}
