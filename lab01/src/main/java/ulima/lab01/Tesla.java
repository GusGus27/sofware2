/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulima.lab01;

/**
 *
 * @author Usuario
 */
public abstract class Tesla extends VehiculoElectrico {
    
    private boolean autopilot;

    public Tesla(boolean autopilot, double capacidadBateria, double autonomia, String marca, String modelo, int año, double precio) {
        super(capacidadBateria, autonomia, marca, modelo, año, precio);
        this.autopilot = autopilot;
    }

    public boolean isAutopilot() {
        return autopilot;
    }

    public void setAutopilot(boolean autopilot) {
        this.autopilot = autopilot;
    }

    @Override
    public abstract double calcularEficiencia();

    @Override
    public abstract void modoEcoActivar();
    
    public void activarAutopilot() {
    System.out.println("Cargando batería...");
    }
    
}
