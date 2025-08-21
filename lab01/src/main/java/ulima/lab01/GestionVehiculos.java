/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ulima.lab01;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class GestionVehiculos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        List<Vehiculo> vehiculos = new ArrayList<>();
        
        vehiculos.add(new Auto(4, "Automático", "Toyota", "Corolla", 2023, 25000));
        
        vehiculos.add(new Motocicleta(10, true, "Honda", "Model 1", 2024, 15000));
        
        for (Vehiculo v : vehiculos) {
            v.mostrarInfo();
            v.encender();
            System.out.println("Precio: " + v.getPrecio());
        }
    }
    
};
