package projectdavid;

import java.util.Scanner;

public class MyClass {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter owner's name: ");
        String owner = input.nextLine();

        System.out.print("Enter bicycle type/brand: ");
        String type = input.nextLine();

        System.out.print("Enter starting cadence (RPM): ");
        int cadence = input.nextInt();

        System.out.print("Enter starting speed (MPH): ");
        int speed = input.nextInt();

        System.out.print("Enter current gear: ");
        int gear = input.nextInt();

        // Create object
        Bicycle bike = new Bicycle(cadence, speed, gear, type, owner);

        // Output info
        System.out.println("\n--- Bicycle Info ---");
        System.out.println(bike.getInfo());

        System.out.println("\n--- Suggestions ---");

        if (bike.cadence < 60) {
            System.out.println("Your cadence is low.");
        } else if (bike.cadence > 100) {
            System.out.println("Your cadence is high.");
        } else {
            System.out.println("Your cadence is good.");
        }

        if (bike.speed < 10) {
            System.out.println("You are going slow.");
        } else if (bike.speed > 50) {
            System.out.println("You are going fast!");
        } else {
            System.out.println("Your speed is good.");
        }
    }
}


    
    