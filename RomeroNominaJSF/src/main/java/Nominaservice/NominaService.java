package Nominaservice;

import java.io.Serializable;

import Modelo.Empleado;
import Modelo.Nomina;

public class NominaService implements Serializable {

	private static final long serialVersionUID = 1L;

	// SMMLV 2025 Colombia
	private static final double SMMLV = 1750000.0;
	private static final double AUX_TRANSPORTE = 250000.0;
	private static final double TASA_SALUD = 0.04;
	private static final double TASA_PENSION = 0.04;
	private static final int DIAS_MES = 30;

	/**
	 * Calcula la nómina completa de un empleado.
	 */
	public Nomina calcularNomina(Empleado empleado) {
		double devengado = calcularDevengado(empleado.getSalarioBasico(), empleado.getDiasTrabajados());
		double auxilio = calcularAuxTransporte(empleado.getSalarioBasico(), empleado.getDiasTrabajados());
		double salud = calcDescuentoSalud(devengado);
		double pension = calcDescuentoPension(devengado);
		double neto = devengado - salud - pension + auxilio;

		return new Nomina(devengado, auxilio, salud, pension, neto);
	}

	/**
	 * Salario devengado = salarioBasico * diasTrabajados / 30
	 */
	public double calcularDevengado(double salarioBasico, int diasTrabajados) {
		return salarioBasico * diasTrabajados / DIAS_MES;
	}

	/**
	 * Auxilio de transporte proporcional a los días trabajados. Solo aplica si
	 * salarioBasico <= 2 SMMLV.
	 */
	public double calcularAuxTransporte(double salarioBasico, int diasTrabajados) {
		if (salarioBasico <= 2 * SMMLV) {
			return AUX_TRANSPORTE * diasTrabajados / DIAS_MES;
		}
		return 0.0;
	}

	/**
	 * Descuento salud = 4% del devengado
	 */
	public double calcDescuentoSalud(double devengado) {
		return devengado * TASA_SALUD;
	}

	/**
	 * Descuento pensión = 4% del devengado
	 */
	public double calcDescuentoPension(double devengado) {
		return devengado * TASA_PENSION;
	}
}
