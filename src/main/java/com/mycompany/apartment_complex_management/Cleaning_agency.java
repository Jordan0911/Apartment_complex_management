/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.apartment_complex_management;
import java.util.Random;

/**
 *
 * @author colombo.jordan
 */
public class Cleaning_agency 
{
    private String name;
    int stair_price;
    int elevator_price;

   
    public Cleaning_agency(String name, int stair_price, int elevator_price) {
        Random r = new Random();
        this.name = name;
        this.stair_price = stair_price;
        stair_price=r.nextInt(500, 1000);
        this.elevator_price = elevator_price;
         elevator_price=r.nextInt(1500, 2000);
    }
    
     public String getName() {
        return name;
    }

    public int getStair_price() {
        return stair_price;
    }

    public int getElevator_price() {
        return elevator_price;
    }

}
