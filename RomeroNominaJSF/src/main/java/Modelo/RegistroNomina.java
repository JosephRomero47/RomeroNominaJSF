package Modelo;

import java.io.Serializable;

public class RegistroNomina implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombres;
    private String apellidos;
    private String identificacion;
    private String correo;
    private double salarioBasico;
    private int diasTrabajados;
    private String mesNomina;

    private double salarioDevengado;
    private double auxilioTransporte;
    private double descuentoSalud;
    private double descuentoPension;
    private double netoPagar;

    public RegistroNomina() {
    }

    public RegistroNomina(Empleado empleado, Nomina nomina) {
        this.nombres = empleado.getNombres();
        this.apellidos = empleado.getApellidos();
        this.identificacion = empleado.getIdentificacion();
        this.correo = empleado.getCorreo();
        this.salarioBasico = empleado.getSalarioBasico();
        this.diasTrabajados = empleado.getDiasTrabajados();
        this.mesNomina = empleado.getMesNomina();

        this.salarioDevengado = nomina.getSalarioDevengado();
        this.auxilioTransporte = nomina.getAuxilioTransporte();
        this.descuentoSalud = nomina.getDescuentoSalud();
        this.descuentoPension = nomina.getDescuentoPension();
        this.netoPagar = nomina.getNetoPagar();
    }

    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getIdentificacion() { return identificacion; }
    public String getCorreo() { return correo; }
    public double getSalarioBasico() { return salarioBasico; }
    public int getDiasTrabajados() { return diasTrabajados; }
    public String getMesNomina() { return mesNomina; }
    public double getSalarioDevengado() { return salarioDevengado; }
    public double getAuxilioTransporte() { return auxilioTransporte; }
    public double getDescuentoSalud() { return descuentoSalud; }
    public double getDescuentoPension() { return descuentoPension; }
    public double getNetoPagar() { return netoPagar; }
}