/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.transporte;

/**
 *
 * @author ferlo
 */
public class Vehiculo {
    
    private String NombredelVehiculo;

    public Vehiculo(String NombredelVehiculo) {
        this.NombredelVehiculo = NombredelVehiculo;
    }

    public String getNombredelVehiculo() {
        return NombredelVehiculo;
    }

    public void setNombredelVehiculo(String NombredelVehiculo) {
        this.NombredelVehiculo = NombredelVehiculo;
    }
    
    public void Accionquehace(){
        System.out.println(NombredelVehiculo + " Transportar");
    }
    
}
