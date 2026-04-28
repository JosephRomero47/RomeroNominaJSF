package Modelo;

import java.io.Serializable;

public class Nomina implements Serializable {

    private static final long serialVersionUID = 1L;

    private double salarioDevengado;
    private double auxilioTransporte;
    private double descuentoSalud;
    private double descuentoPension;
    private double netoPagar;

    public Nomina() {
    }

    public Nomina(double salarioDevengado, double auxilioTransporte,
                  double descuentoSalud, double descuentoPension, double netoPagar) {
        this.salarioDevengado = salarioDevengado;
        this.auxilioTransporte = auxilioTransporte;
        this.descuentoSalud = descuentoSalud;
        this.descuentoPension = descuentoPension;
        this.netoPagar = netoPagar;
    }

    public double getSalarioDevengado() { return salarioDevengado; }
    public void setSalarioDevengado(double salarioDevengado) { this.salarioDevengado = salarioDevengado; }

    public double getAuxilioTransporte() { return auxilioTransporte; }
    public void setAuxilioTransporte(double auxilioTransporte) { this.auxilioTransporte = auxilioTransporte; }

    public double getDescuentoSalud() { return descuentoSalud; }
    public void setDescuentoSalud(double descuentoSalud) { this.descuentoSalud = descuentoSalud; }

    public double getDescuentoPension() { return descuentoPension; }
    public void setDescuentoPension(double descuentoPension) { this.descuentoPension = descuentoPension; }

    public double getNetoPagar() { return netoPagar; }
    public void setNetoPagar(double netoPagar) { this.netoPagar = netoPagar; }
}

