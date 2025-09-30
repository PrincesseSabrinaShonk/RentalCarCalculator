package com.pluralsight;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       // what are  my known values
        double priceOfBasicCarRentalPerDay = 29.99;
        double priceOptionTollTag = 3.95;
        double priceOfOptionGPS = 2.95;
        double priceOptionRoadsideAssistance = 3.95;
        float percentSurchargeForUnderage =0.30f;
        int userAgeLimit = 25;


        // what value do i need to get from the user
        System.out.println(" When do you want to rent the car?:");
        String pickupDate= scanner.nextLine();


        System.out.println("how many days do you need to rent it for?:");
        int numberOfDays = scanner.nextInt();
        scanner.nextLine();


        System.out.println("Do you want a toll tag?: (Y/N");
        boolean optionTollTag = scanner.nextLine().equalsIgnoreCase("y");


        System.out.println("Do you want GPS (Y/N)");
        boolean optionGPS = scanner.nextLine().equalsIgnoreCase("y");


        System.out.println("Would you like some road assistance?: (Y/N)");
        boolean optionsRoadsideAssistance =scanner.nextLine().equalsIgnoreCase("y");

        System.out.println("how old are you?:");
        int age = scanner.nextInt();
        scanner.nextLine();


        // what needs to be calculated
        double basicCarRentalAmount =numberOfDays * priceOfBasicCarRentalPerDay;

        double optionPerDayCumulative = (optionTollTag) ? priceOptionTollTag: 0;
        optionPerDayCumulative += (optionGPS) ? priceOfOptionGPS: 0;
        optionPerDayCumulative += (optionsRoadsideAssistance) ? priceOptionRoadsideAssistance: 0;

        double optionsAmount = optionPerDayCumulative * numberOfDays;

        double underageSurcharge =0;
                if (age < userAgeLimit){
                    underageSurcharge = basicCarRentalAmount * percentSurchargeForUnderage;
                }
        double totalCost = basicCarRentalAmount + optionsAmount + underageSurcharge;


        // display the result
        System.out.println("Here is the quote for your rental:");

        System.out.printf ("Basic Car Rental:         %.2f\n", basicCarRentalAmount);
        System.out.printf("Options Amount:            %.2f\n", optionsAmount);
        System.out.printf("Underage Surcharge:        %.2f\n", underageSurcharge);
        System.out.printf("Total:                     %.2f\n", totalCost);



    }
}