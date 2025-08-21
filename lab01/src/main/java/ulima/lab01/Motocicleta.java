/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulima.lab01;

/**
 *
 * @author Usuario
 */
public class Motocicleta extends Vehiculo {
    
    private int cilindrada;
    private boolean tieneSidecar;

    public Motocicleta(int cilindrada, boolean tieneSidecar, String marca, String modelo, int año, double precio) {
        super(marca, modelo, año, precio);
        this.cilindrada = cilindrada;
        this.tieneSidecar = tieneSidecar;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public boolean isTieneSidecar() {
        return tieneSidecar;
    }

    public void setTieneSidecar(boolean tieneSidecar) {
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println(", Cilindrada: " + cilindrada + ", Tiene side car: " + tieneSidecar);
       
    }
    
    public void hacerCaballito() {
    System.out.println("!Haciendo caballito!");
    }
    
}
