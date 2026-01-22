package com.braindata.bankmanagement.client;

import java.util.Scanner;
import com.braindata.bankmanagement.service.Rbi;
import com.braindata.bankmanagement.serviceImpl.Sbi;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rbi bank = new Sbi();
        int choice;

        do {
            System.out.println("===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Display Account Details");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Balance Check");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bank.createAccount();
                    break;
                case 2:
                    bank.displayAllDetails();
                    break;
                case 3:
                    bank.depositeMoney();
                    break;
                case 4:
                    bank.withdrawal();
                    break;
                case 5:
                    bank.balanceCheck();
                    break;
                case 6:
                    System.out.println("Thank you for using SBI Banking System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 6);
    }
}
