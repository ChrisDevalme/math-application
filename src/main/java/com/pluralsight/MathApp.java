package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        // 1)
        double bobSalary = 60000;
        double garySalary = 70000;

        double highestSalary = Math.max(bobSalary, garySalary);
        System.out.println(highestSalary);

        // 2)
        double carPrice = 22000;
        double truckPrice = 35000;
        double cheaperVehicle = Math.min(carPrice, truckPrice);
        System.out.println(cheaperVehicle);

        // 3)
        double radius = 7.25;
        double area = Math.PI * (radius * radius);
        System.out.println("The area is " + area);

        // 4)
        double number = 5;
        double squareRoot = Math.sqrt(number);
        System.out.println("The square root of " + number + " is: " + squareRoot);

        // 5)
        double x1 = 3, y1 = 4;
        double x2 = 7, y2 = 7;
        double distance = Math.hypot(x2 - x1, y2 - y1);
        System.out.println("Distance: " + distance);

        // 6)
        double negativeNum = -3.8;
        negativeNum = Math.abs(negativeNum);
        System.out.println(negativeNum);
        
        // 7)
        double randomNum = Math.random();
        System.out.println(randomNum);

        //8)
        double numOfDays = 24;
        double numOfhours = numOfDays * 24;
        double minutes = numOfhours * 60;
        System.out.println("There are " + minutes + " minutes in " + numOfDays + " days.");

    }
}
