package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {

        /*
            Create two variables to represent the salary for Bob and Gary, name them
            bobSalary and garySalary. Create a new variable named
            highestSalary. Determine whose salary is greater using Math.max() and
            store the answer in highestSalary. Set the initial salary variables to any
            value you want. Print the answer (i.e "The highest salary is …")
         */

        //variables to represent bob and gary salary
        int bobSalary =  45000;
        int garySalary = 185000;

        //store the higher salary in the highestSalary variable
        int highestSalary = Math.max(bobSalary, garySalary);

        //print out a sentence with the highest salary
        System.out.println("The highest salary is " + highestSalary);

        /*
            Find and display the smallest of two variables named carPrice and
            truckPrice. Set the variables to any value you want.
            Find and display the area of a circle whose radius is 7.25
            Find and display the square root a variable after it is set to 5.0
            Find and display the distance between the points (5, 10) and (85, 50)
            Find and display the absolute (positive) value of a variable after it is set to -3.8
            Find and display a random number between 0 and 1
            Calculate how many minutes are in 24 days, use a variable for each value you
            calculate with. BONUS: How many milliseconds?
         */

        // 2.
        int carPrice = 24000;
        int truckPrice = 48000;

        int smallestPrice = Math.min(carPrice, truckPrice);
        System.out.println("The smallest salary is " + smallestPrice);

        // 3.
        double radius = 7.25;
        double circleArea = Math.PI * radius * radius;
        System.out.println("The circle area is " + circleArea);

        // 4.
        int squareIndices = 5;
        double squareRoot = Math.sqrt(squareIndices);
        System.out.println("The square root is " + squareRoot);

        // 5. Distance between points: sqrt of [(x2 - x1)^2 + (y2 - y1)^2] = Distance
        int x1 = 5, y1 = 10, x2 = 85, y2 = 50;
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("The distance between points (5,10) and (85, 50): " + distance);

        // 6. AV of -3.8
        double num = -3.8;
        double absValue = Math.abs(num);
        System.out.println("The absolute value of -3.8 is " + absValue);

        // 7. Random Number between 0 and 1
        double randomNum = Math.random();
        System.out.println("A random number between 0 and 1: " + randomNum);

        // 8. Total Minutes of 24 days, then milliseconds
        int days = 24;
        int hoursPerDay = 24;
        int minutesPerHour = 60;
        int secondsPerMinute = 60;
        int millisecondsPerSecond = 1000;

        int minutes = days * hoursPerDay * minutesPerHour;
        long milliseconds = (long) minutes * secondsPerMinute * millisecondsPerSecond;

        System.out.println("The amount of minutes in " + days + " days equates to " + minutes);
        System.out.println("The milliseconds in " + days + " days equals to " + milliseconds);

    }
}
