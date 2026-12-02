/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.apartment_complex_management;

public class Apartment_complex 
{
    private String service_required;
    private Apartment[] apartments=new Apartment[8];
    public Apartment_complex(int total_surface,Apartment[] apartments) 
    {      
        this.apartments=apartments;
        
    }
    public String getService_required() {
        return service_required;
    }
    public Apartment[] getApartments() {
        return apartments;
    }
    int perSquareMeter_surface()
    {
        int total_surface=0;
            for(int i=0;i<apartments.length;i++)
            {          
                total_surface+=apartments[i].getApartment_surface();
            }
        return total_surface;
    }
    
    void setCostStairs(Cleaning_agency c){
        
        double cost = c.getStair_price()/perSquareMeter_surface();
        for(int i=0;i<apartments.length;i++)
        {       
            double costiI = apartments[i].getApartment_surface() * cost;
            
        }
    }
    void Require_stairs()
    {
        service_required="stairs";
    }
    void Require_elevator()
    {
        service_required="elevator";
    }
    
    
}
