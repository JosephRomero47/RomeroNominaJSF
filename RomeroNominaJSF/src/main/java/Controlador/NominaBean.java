package Controlador;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import Modelo.Empleado;
import Modelo.Nomina;
import Modelo.RegistroNomina;
import Nominaservice.NominaService;

import jakarta.annotation.PostConstruct;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named("nominaBean")
@ViewScoped
public class NominaBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Empleado empleado;
    private Nomina nomina;
    private NominaService service;
    private boolean calculado;

    private List<SelectItem> opcionesSalario;
    private List<SelectItem> opcionesMes;

    private List<RegistroNomina> historial;

    @PostConstruct
    public void init() {
        empleado = new Empleado();
        service = new NominaService();
        calculado = false;
        historial = new ArrayList<>();

        inicializarOpcionesSalario();
        inicializarOpcionesMes();
    }

    private void inicializarOpcionesSalario() {
        opcionesSalario = new ArrayList<>();
        opcionesSalario.add(new SelectItem(0.0, "-- Seleccione --"));
        opcionesSalario.add(new SelectItem(1750000.0, "$ 1.750.000"));
        opcionesSalario.add(new SelectItem(2000000.0, "$ 2.000.000"));
        opcionesSalario.add(new SelectItem(2500000.0, "$ 2.500.000"));
        opcionesSalario.add(new SelectItem(3000000.0, "$ 3.000.000"));
        opcionesSalario.add(new SelectItem(4000000.0, "$ 4.000.000"));
        opcionesSalario.add(new SelectItem(5000000.0, "$ 5.000.000"));
    }

    private void inicializarOpcionesMes() {
        opcionesMes = new ArrayList<>();
        opcionesMes.add(new SelectItem("", "-- Seleccione --"));
        opcionesMes.add(new SelectItem("Enero", "Enero"));
        opcionesMes.add(new SelectItem("Febrero", "Febrero"));
        opcionesMes.add(new SelectItem("Marzo", "Marzo"));
        opcionesMes.add(new SelectItem("Abril", "Abril"));
        opcionesMes.add(new SelectItem("Mayo", "Mayo"));
        opcionesMes.add(new SelectItem("Junio", "Junio"));
        opcionesMes.add(new SelectItem("Julio", "Julio"));
        opcionesMes.add(new SelectItem("Agosto", "Agosto"));
        opcionesMes.add(new SelectItem("Septiembre", "Septiembre"));
        opcionesMes.add(new SelectItem("Octubre", "Octubre"));
        opcionesMes.add(new SelectItem("Noviembre", "Noviembre"));
        opcionesMes.add(new SelectItem("Diciembre", "Diciembre"));
    }

    public void calcular() {
        nomina = service.calcularNomina(empleado);
        historial.add(new RegistroNomina(empleado, nomina));
        calculado = true;
    }

    public void limpiar() {
        empleado = new Empleado();
        nomina = null;
        calculado = false;
    }

    public void limpiarHistorial() {
        historial.clear();
    }

    public String formatearPesos(double valor) {
        NumberFormat fmt = NumberFormat.getNumberInstance(new Locale("es", "CO"));
        fmt.setMaximumFractionDigits(2);
        fmt.setMinimumFractionDigits(0);
        return "$ " + fmt.format(valor);
    }

    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }

    public Nomina getNomina() { return nomina; }
    public void setNomina(Nomina nomina) { this.nomina = nomina; }

    public boolean isCalculado() { return calculado; }
    public void setCalculado(boolean calculado) { this.calculado = calculado; }

    public List<SelectItem> getOpcionesSalario() { return opcionesSalario; }
    public List<SelectItem> getOpcionesMes() { return opcionesMes; }

    public List<RegistroNomina> getHistorial() {
        return historial;
    }
}