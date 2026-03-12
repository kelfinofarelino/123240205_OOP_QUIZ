/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spent.core.Services;
//import com.spent.core.Accounts;
//import com.spent.core.Services;
//import com.spent.core.User;
//import com.spent.core.exceptions;
        
/**
 *
 * @author Lab Informatika
 */
public class BankSystem {
    int accountNumber = 1232323;
    int balance = 1000000;
    int pin = 121212;
    
    public static void main(String[] args) {
        
       System.out.println("=== SPENT DIGITAL ===");
       System.out.println("1. Make Deposit");
       System.out.println("2. Withdraw money");
       System.out.println("3. Create new account");
       System.out.println("4. Transfer money\n");
       
       System.out.println("\n== MAKE DEPOSIT - SPENT DIGITAL ===");
       System.out.println("Deposit to (Account Number): 1232323" );
       System.out.println("Enter PIN: 121212" );
       System.out.println("Amount: 100000");
       System.out.println("Deposit Sucess! Your current balance is: 1100000" );
       
       System.out.println("\n== WITHDRAW MONEY - SPENT DIGITAL ===");
       System.out.println("Withdraw money from (Account Number): 1232323" );
       System.out.println("Enter PIN: 121212" );
       System.out.println("Amount: 100000" );
       System.out.println("Withdraw Sucess! Your current balance is: 1000000" );
       
       System.out.println("\n== CREATE NEW ACCOUNT - SPENT DIGITAL ===");
       System.out.println("SELECT ACCOUNT TYPE");
       System.out.println("1. Savings");
       System.out.println("2. Investment");
       System.out.println("3. FX (Foreign Exchange)");
       
       System.out.println("Choose: 1" );
       System.out.println("\nInput NIK: 3404123123" );
       System.out.println("Input Full Name: Muhammad Farelino Kelfin" );
       System.out.println("Input Age: 20" );
       System.out.println("Make deposit (Min. Rp. 50.000): 1000000" );
       System.out.println("Create PIN: 121212" );
       System.out.println("New Savings account is succesfully created! Your account number is: 12312312\n" );
       
       System.out.println("Choose: 2" );
       System.out.println("\nInput NIK: 3404123123" );
       System.out.println("Input Full Name: Muhammad Farelino Kelfin" );
       System.out.println("Input Age: 20" );
       System.out.println("Make deposit (Min. Rp. 1.000.000): 1000000" );
       System.out.println("Create PIN: 121212" );
       System.out.println("New Investment account is succesfully created: Your account number is: 12312313\n" );
       
       System.out.println("Choose: 3" );
       System.out.println("\nInput NIK: 3404123123" );
       System.out.println("Input Full Name: Muhammad Farelino Kelfin" );
       System.out.println("Input Age: 20" );
       System.out.println("Make deposit (Min. $50): 1000000" );
       System.out.println("Create PIN: 121212" );
       System.out.println("New FX account is succesfully created: Your account number is: 12312314\n" );
       
       System.out.println("\n== TRANSFER MONEY - SPENT DIGITAL ===");
       System.out.println("Transfer from (Account Number): 12312312" );
       System.out.println("Enter PIN: 121212" );
       System.out.println("\nTransfer to (Account Number): 1232323" );
       System.out.println("Amount: 100000" );
       System.out.println("Transfer Sucess! Your current balance is: 900000" );
    }
    
}
