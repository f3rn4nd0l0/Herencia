/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.transporte;

/**
 *
 * @author ferlo
 */
public class Barco extends Acuatico{
    
    public Barco(String NombredelVehiculo){
        super(NombredelVehiculo);
    }
    
    @Override
    public void Accionquehace(){
        System.out.println(" Prender Motor");
    }
    
    public void bar(){
        System.out.println(super.getNombredelVehiculo());
    }
    
}
