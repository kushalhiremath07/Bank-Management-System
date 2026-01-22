package com.braindata.bankmanagement.serviceImpl;

import java.util.Scanner;
import com.braindata.bankmanagement.model.Account;
import com.braindata.bankmanagement.service.Rbi;

public class Sbi implements Rbi {

    Scanner sc = new Scanner(System.in);
    Account acc = new Account();

    @Override
    public void createAccount() {
        System.out.println("=== CREATE ACCOUNT ===");

        // Account Number Validation
        while (true) {
            System.out.print("Enter 8-digit Account Number: ");
            String input = sc.next();
            if (input.matches("\\d{8}")) {
                acc.setAccNo(Integer.parseInt(input));
                break;
            } else {
                System.out.println(" Invalid! Account number must be 8 digits.");
            }
        }

        // Name Validation
        while (true) {
            System.out.print("Enter Name: ");
            sc.nextLine(); 
            String name = sc.nextLine();
            if (name.matches("[a-zA-Z ]+")) {
                acc.setName(name);
                break;
            } else {
                System.out.println("Invalid! Name should only contain alphabets and spaces.");
            }
        }

        // Mobile No Validation
        while (true) {
            System.out.print("Enter 10-digit Mobile Number: ");
            String mob = sc.next();
            if (mob.matches("\\d{10}")) {
                acc.setMobNo(mob);
                break;
            } else {
                System.out.println(" Invalid! Mobile number must be 10 digits.");
            }
        }

        // Aadhaar Validation
        while (true) {
            System.out.print("Enter 12-digit Aadhaar Number: ");
            String adhar = sc.next();
            if (adhar.matches("\\d{12}")) {
                acc.setAdharNo(adhar);
                break;
            } else {
                System.out.println(" Invalid! Aadhaar must be 12 digits.");
            }
        }

        // Gender Validation
        while (true) {
            System.out.print("Enter Gender (MALE/FEMALE): ");
            String gender = sc.next().toUpperCase();
            if (gender.equals("MALE") || gender.equals("FEMALE")) {
                acc.setGender(gender);
                break;
            } else {
                System.out.println(" Invalid! Gender must be MALE or FEMALE.");
            }
        }

        // Age Validation
        while (true) {
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            if (age >= 18) {
                acc.setAge(age);
                break;
            } else {
                System.out.println(" Age must be 18 or above.");
            }
        }

        // Initial Balance Validation
        while (true) {
            System.out.print("Enter Initial Balance (>=500): ");
            double bal = sc.nextDouble();
            if (bal >= 500) {
                acc.setBalance(bal);
                break;
            } else {
                System.out.println(" Minimum balance should be 500 or more.");
            }
        }

        System.out.println(" Account Created Successfully!\n");
    }

    @Override
    public void displayAllDetails() {
        System.out.println("=== ACCOUNT DETAILS ===");
        System.out.println("Account No: " + acc.getAccNo());
        System.out.println("Name: " + acc.getName());
        System.out.println("Mobile No: " + acc.getMobNo());
        System.out.println("Aadhaar No: " + acc.getAdharNo());
        System.out.println("Gender: " + acc.getGender());
        System.out.println("Age: " + acc.getAge());
        System.out.println("Balance: " + acc.getBalance());
        System.out.println("========================\n");
    }

    @Override
    public void depositeMoney() {
        System.out.print("Enter amount to deposit (100 - 100000): ");
        double amt = sc.nextDouble();

        if (amt >= 100 && amt <= 100000) {
            acc.setBalance(acc.getBalance() + amt);
            System.out.println(" Deposited Successfully!");
            System.out.println("Updated Balance: " + acc.getBalance() + "\n");
        } else {
            System.out.println(" Deposit must be between 100 and 1,00,000.\n");
        }
    }

    @Override
    public void withdrawal() {
        System.out.print("Enter amount to withdraw (500 - 20,000): ");
        double amt = sc.nextDouble();

        if (amt < 500 || amt > 20000) {
            System.out.println(" Withdrawal must be between 500 and 20,000.\n");
            return;
        }

        if (acc.getBalance() - amt >= 500) {
            acc.setBalance(acc.getBalance() - amt);
            System.out.println(" Withdrawal Successful!");
            System.out.println("Remaining Balance: " + acc.getBalance() + "\n");
        } else {
            System.out.println(" Insufficient balance! Minimum 500 must remain.\n");
        }
    }

    @Override
    public void balanceCheck() {
        System.out.println("Current Balance: " + acc.getBalance() + "\n");
    }
}