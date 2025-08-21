/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulima.lab01;

/**
 *
 * @author Usuario
 */
public abstract class VehiculoElectrico extends Vehiculo {
    
    protected double capacidadBateria; // kWh
    protected double autonomia; // km
    
    public abstract void modoEcoActivar();
    
    public abstract double calcularEficiencia();

    public VehiculoElectrico(double capacidadBateria, double autonomia, String marca, String modelo, int año, double precio) {
        super(marca, modelo, año, precio);
        this.capacidadBateria = capacidadBateria;
        this.autonomia = autonomia;
    }

    public double getCapacidadBateria() {
        return capacidadBateria;
    }

    public void setCapacidadBateria(double capacidadBateria) {
        this.capacidadBateria = capacidadBateria;
    }

    public double getAutonomia() {
        return autonomia;
    }

    public void setAutonomia(double autonomia) {
        this.autonomia = autonomia;
    }
    
    public void cargarBatería() {
    System.out.println("Cargando batería...");
    }
    
}
