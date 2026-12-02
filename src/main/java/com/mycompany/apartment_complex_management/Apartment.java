/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.apartment_complex_management;

/**
 *
 * @author colombo.jordan
 */
public class Apartment
{
   private String owner_name;
   private double apartment_surface;
   private int floor;
   private double[] cleaning_quotas=new double[2];
   
    public Apartment(String owner_name, double apartment_surface, int floor) 
    {
        this.owner_name = owner_name;
        this.apartment_surface = apartment_surface;
        this.floor = floor;
    }
    public String getOwner_name() 
    {
        return owner_name;
    }
    public double getApartment_surface() 
    {
        return apartment_surface;
    }
    public int getFloor() 
    {
        return floor;
    }
    public double[] getCleaning_quotas() 
    {
        return cleaning_quotas;
    }
    public double Find_quota_stairs()
    {
        int total_surface=0;
        total_surface=Apartment_
        double result=0;
        
        return 0;
   }
}
