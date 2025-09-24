/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.transporte;

/**
 *
 * @author ferlo
 */
public class Transporte {

    public static void main(String[] args) {
        
        Vehiculo v = new Vehiculo("Vehiculo ");
        v.Accionquehace();
        
        System.out.println("----------------------------------");
        
        Acuatico a = new Acuatico("Vehiculos acuaticos");
        a.navegar();
        a.Accionquehace();
        
        System.out.println("-----------------------------------");
        
        Aereo ae = new Aereo(" Vehiculos aereos");
        ae.volar();
        ae.Accionquehace();
        
        
        System.out.println("------------------------------------ ");
        
        Barco b = new Barco( " Barco");
        b.bar();
        b.navegar();
        b.Accionquehace();
        
        System.out.println("------------------------------------");
        
        Velero ve = new Velero( " Velero");
        ve.vel();
        ve.navegar();
        ve.Accionquehace();
        
        System.out.println("------------------------------------");
        
        Avion av = new Avion( " Avion");
        av.avi();
        av.volar();
        av.Accionquehace();
        
        System.out.println("------------------------------------");
        
        Helicoptero h = new Helicoptero( " Helicoptero");
        h.heli();
        h.volar();
        h.Accionquehace();
    }
}
