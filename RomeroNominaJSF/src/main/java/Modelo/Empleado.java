package Modelo;

import java.io.Serializable;

public class Empleado implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombres;
    private String apellidos;
    private String correo;
    private String identificacion;
    private double salarioBasico;
    private int diasTrabajados;
    private String mesNomina;

    public Empleado() {
    }

    public Empleado(String nombres, String apellidos, String correo,
                    String identificacion, double salarioBasico,
                    int diasTrabajados, String mesNomina) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.identificacion = identificacion;
        this.salarioBasico = salarioBasico;
        this.diasTrabajados = diasTrabajados;
        this.mesNomina = mesNomina;
    }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public double getSalarioBasico() { return salarioBasico; }
    public void setSalarioBasico(double salarioBasico) { this.salarioBasico = salarioBasico; }

    public int getDiasTrabajados() { return diasTrabajados; }
    public void setDiasTrabajados(int diasTrabajados) { this.diasTrabajados = diasTrabajados; }

    public String getMesNomina() { return mesNomina; }
    public void setMesNomina(String mesNomina) { this.mesNomina = mesNomina; }
}


	
	

