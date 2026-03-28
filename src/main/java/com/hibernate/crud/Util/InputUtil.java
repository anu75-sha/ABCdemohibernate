package com.hibernate.crud.Util;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.enums.Gender;
import com.hibernate.crud.enums.PetType;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

public class InputUtil {
    public static void menus() {
        System.out.println("1.save Owner");
        System.out.println("2.find Owner");
        System.out.println("3.update pet details");
        System.out.println("4.update Owner");
        System.out.println("5.find all Owner");
    }

    public static int getInput(Scanner sc) {
        int option = sc.nextInt();
        if (option == 1 || option == 2 || option == 3 || option == 4 || option == 5) {
            return option;
        } else {
            return getInput(sc);
        }
    }

    public static boolean wantToContinue(Scanner sc) {
        System.out.println("Y TO CONTINUE N TO EXIT");
        char option = sc.nextLine().toUpperCase().charAt(0);
        return option == 'Y';
    }

    public static OwnerDTO getOwner(Scanner sc) {
        OwnerDTO ownerDTO = new OwnerDTO();

        System.out.println("Enter Owner Id");
        int ownerId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter First Name");
        String firstName = sc.nextLine();

        System.out.println("Enter Last Name");
        String lastName = sc.nextLine();

        System.out.println("Enter the Gender" + Arrays.asList(Gender.values()));
        String gender = sc.nextLine().toUpperCase();

        System.out.println("Enter city");
        String city = sc.nextLine();

        System.out.println("Enter State");
        String state = sc.nextLine();

        System.out.println("Enter Mobile Number");
        String mobileNumber = sc.nextLine();

        System.out.println("Enter Email ID ");
        String emailId = sc.nextLine();

        System.out.println("Pet Id");
        int petId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Pet Name");
        String petName = sc.nextLine();

        System.out.println("Enter Pet Birth Date(dd-MM-yyyy)");
        String petBirthDate = sc.nextLine();

        System.out.println("Enter the Pet Gender" + Arrays.asList(Gender.values()));
        String petGender = sc.nextLine().toUpperCase();

        System.out.println("Enter the Pet Type" + Arrays.asList(PetType.values()));
        String petType = sc.nextLine().toUpperCase();

        try {
            ownerDTO.setId(ownerId);
            ownerDTO.setFirstName(firstName);
            ownerDTO.setLastName(lastName);
            ownerDTO.setGender(Gender.valueOf(gender));
            ownerDTO.setCity(city);
            ownerDTO.setState(state);
            ownerDTO.setMobileNumber(mobileNumber);
            ownerDTO.setEmailId(emailId);
            ownerDTO.setPetId(petId);
            ownerDTO.setPetName(petName);
            ownerDTO.setPetBirthDate(convertDate(petBirthDate));
            ownerDTO.setPetGender(Gender.valueOf(gender));
            ownerDTO.setPetType(PetType.valueOf(petType));

        } catch (Exception e) {
            System.out.println("Enter valid details");
            return getOwner(sc);
        }
        return ownerDTO;
    }

    public static LocalDate convertDate(String petDateOfBirth) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(petDateOfBirth, format);
    }

    public static int getOwnerId(Scanner sc) {
        int ownerId = sc.nextInt();
        if (ownerId < 1) {
            return getOwnerId(sc);
        } else {
            return ownerId;
        }
    }

    public static String getPetName(Scanner sc) {
        System.out.println("enter pet name");
        return sc.nextLine();
    }
}