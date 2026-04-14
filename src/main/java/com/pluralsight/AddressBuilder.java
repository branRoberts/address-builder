package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StringBuilder address = new StringBuilder();

        System.out.println("Please provide the following information:");

        System.out.print("Full name: ");
        String fullName = input.nextLine().trim();

        System.out.print("Billing Street: ");
        String billingStreet = input.nextLine().trim();
        System.out.print("Billing City: ");
        String billingCity = input.nextLine().trim();
        System.out.print("Billing State: ");
        String billingState = input.nextLine().trim();
        System.out.print("Billing Zip: ");
        int billingZip = input.nextInt();
        input.nextLine();

        System.out.print("Shipping Street: ");
        String shippingStreet = input.nextLine().trim();
        System.out.print("Shipping City: ");
        String shippingCity = input.nextLine().trim();
        System.out.print("Shipping State: ");
        String shippingState = input.nextLine().trim();
        System.out.print("Shipping Zip: ");
        int shippingZip = input.nextInt();

        spiltName(fullName);

        address.append("Full name: " + fullName + "\n" +"\n");

        address.append("Billing Street: " + billingStreet + "\n");
        address.append("Billing City: " + billingCity + "\n");
        address.append("Billing State: " + billingState + "\n");
        address.append("Billing Zip: " + billingZip + "\n" + "\n");

        address.append("Shipping Street: " + shippingStreet + "\n");
        address.append("Shipping City: " + shippingCity + "\n");
        address.append("Shipping State: " + shippingState + "\n");
        address.append("Shipping Zip: " + shippingZip + "\n" + "\n");

        String combinedAddress = address.toString();
        System.out.println(combinedAddress);




    }
   public static String spiltName (String name){
        int spaceIndex = name.indexOf(" ");
        String firstName = name.substring(0, 1).toUpperCase() + name.substring(1, spaceIndex);
        String lastName = name.substring(spaceIndex + 1).toUpperCase() + name.substring(spaceIndex + 2) ;
        String formattedName = firstName + lastName;
       return formattedName;
   }


}
