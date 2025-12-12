package com.vini.service;

import com.vini.exception.CarNotFoundExceptinon;
import com.vini.model.Car;
import com.vini.utils.CarUtils;

import java.util.*;

public class CarServiceImpl implements CarService {

    List<Car> carList;
    static int count = 1;
    CarUtils carUtils;

    public CarServiceImpl() {
        carList = new ArrayList<>();
        carList.add(new Car(count++, "Honda", "Red", 800));
        carList.add(new Car(count++, "BMW", "Blue", 700));
        carUtils = new CarUtils();

    }
    @Override
    public boolean addCar(Scanner scanner) {
        System.out.print("Enter car's name: ");
        String name = scanner.next();
        System.out.print("Enter car's color: ");
        String color = scanner.next();
        System.out.print("Enter car's price: ");
        int year = scanner.nextInt();
        System.out.print("Enter car's price: ");
        System.out.println();
        System.out.print("Car added successfully!\n");
        carList.add(new  Car(count++, name, color, year));
        return true;
    }

    @Override
    public void updateCar(Scanner scanner) throws CarNotFoundExceptinon {
        System.out.print("Enter car's id: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Optional<Car> carOpt = carUtils.getCarById(carList, id);

        if (carOpt.isEmpty()) {
            throw new CarNotFoundExceptinon("Car not found");
        }

        Car car = carOpt.get();

        System.out.print("Enter car's name [" + car.getName() + "]: ");
        String name = scanner.nextLine();
        if (!name.isBlank()) {
            car.setName(name);
        }

        System.out.print("Enter car's color [" + car.getColor() + "]: ");
        String color = scanner.nextLine();
        if (!color.isBlank()) {
            car.setColor(color);
        }

        System.out.print("Enter car's price [" + car.getPrice() + "]: ");
        String priceInput = scanner.nextLine();
        if (!priceInput.isBlank()) {
            try {
                int price = Integer.parseInt(priceInput);
                car.setPrice(price);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price. Value not updated.");
            }
        }

        System.out.println("Updated");
    }


    @Override
    public void deleteCar(Scanner scanner) throws CarNotFoundExceptinon{
        System.out.print("Enter car's id: ");
        int id = scanner.nextInt();
        Optional<Car> car = carUtils.getCarById(carList, id);
        if(car.isPresent()){
            carList.remove(car.get());
            System.out.print("Car deleted successfully!\n");
        } else{
            throw new CarNotFoundExceptinon("Car not found");
        }
    }

    @Override
    public void getCar(Scanner scanner) throws CarNotFoundExceptinon{
        System.out.print("Enter car's id: ");
        int id = scanner.nextInt();
        Optional<Car> car = carUtils.getCarById(carList, id);
        if(car.isPresent()){
            System.out.println(car.get());
        } else{
            throw new CarNotFoundExceptinon("Car not found");
        }
    }

    @Override
    public void getCars() {
        for(Car car : carList){
            System.out.println(car);
        }
    }

}
