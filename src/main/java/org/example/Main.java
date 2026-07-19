package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    int pin=1234;
    int enteredPin=0;
    double balance=2500.75;
    System.out.println("Please enter your 4 digit PIN number: ");
    Scanner input = new Scanner(System.in);


    for (int i = 0; i <=2; i++) {
        enteredPin = input.nextInt();
        if (pin == enteredPin) {
            System.out.println("PIN IS VALID");
            break;
        }
        else {
            if(i<2) {
                System.out.println("PIN IS INVALID \nPlease Reenter your 4 digit PIN number: ");
            }
        }
    }

    if (pin != enteredPin) {
        System.out.println("PIN IS INVALID \n3 failed attempts \nYour account has been locked");
    }
    else{
        int menuChoice;
        do{
            System.out.println(
                    "===========ATM=============\n" +
                    "1. Check Balance\n" +
                    "2. Deposit\n" +
                    "3. Withdraw\n" +
                    "4. Show Account Status\n" +
                    "5. Exit\n" +
                    "=====================");
            menuChoice = input.nextInt();
            switch (menuChoice){
                case 1:
                    System.out.println("Your account balance is " + balance);
                    break;
                case 2:
                    System.out.println("Enter the amount you want to deposit");
                    double depositAmount = input.nextDouble();
                    if (depositAmount<=0) {
                        System.out.println("Deposit amount must be greater than 0");
                    }
                    else {
                        balance += depositAmount;
                    }
                    break;
                case 3:
                    System.out.println("Enter the amount you want to withdraw");
                    double withdrawAmount = input.nextDouble();
                    if (withdrawAmount<=0) {
                        System.out.println("Withdraw amount must be greater than 0");
                    } else if (withdrawAmount>balance) {
                        System.out.println("Insufficient balance");
                    } else {
                        balance -= withdrawAmount;
                    }
                    break;
                case 4:
                    if (balance < 1000){
                        System.out.println("low balance");
                    } else if (balance >= 1000 && balance < 5000) {
                        System.out.println("regular customer");
                    } else if (balance >= 5000) {
                        System.out.println("VIP customer");
                    }
                    break;
                case 5:
                    System.out.println("Thank you for using our ATM");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }while (menuChoice !=5);
    }

    }
}