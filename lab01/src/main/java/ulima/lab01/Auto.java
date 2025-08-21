/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulima.lab01;

/**
 *
 * @author Usuario
 */
public class Auto extends Vehiculo {
    
    private int numeroPuertas;
    private String tipoTransmision;

    public Auto(int numeroPuertas, String tipoTransmision, String marca, String modelo, int año, double precio) {
        super(marca, modelo, año, precio);
        this.numeroPuertas = numeroPuertas;
        this.tipoTransmision = tipoTransmision;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public String getTipoTransmision() {
        return tipoTransmision;
    }

    public void setTipoTransmision(String tipoTransmision) {
        this.tipoTransmision = tipoTransmision;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println(", Puertas: " + numeroPuertas + ", Transmisión: " + tipoTransmision);
    }
    
    public void activarAireAcondicionado() {
    System.out.println("Aire acondicionado activado.");
    }
    
}
