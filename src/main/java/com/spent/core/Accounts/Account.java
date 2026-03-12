/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spent.core.Accounts;

/**
 *
 * @author Lab Informatika
 */
public abstract class Account {
    private String fullName;
    private String nik;
    private int age;
    private int accountNumber;
    private String balance;
    
    public Account(String name, String nik) {
        this.fullName = fullName;
        this.nik = nik;
        this.age = age;
        this.accountNumber = accountNumber;
    }
}
