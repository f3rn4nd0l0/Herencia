/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.transporte;


public class Acuatico extends Vehiculo{
    
    public Acuatico (String NombredelVehiculo){
        super(NombredelVehiculo);
    }
    
    @Override
    public void Accionquehace(){
        System.out.println("Navegar");
    }
    
    public void navegar(){
        System.out.println(super.getNombredelVehiculo() + " Navega");
    }
}
