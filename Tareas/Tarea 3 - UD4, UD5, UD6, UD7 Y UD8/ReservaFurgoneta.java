package torresValentin;

import java.time.LocalDate;

public class ReservaFurgoneta extends Reserva {
	

	private final int suplementoCarga = 50;
	
	private static final double capacidadKg = 3500;
	
	private double capacidadKgReal;
	
	ReservaFurgoneta(String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio, double capacidadKgReal) {
		super(cliente, tarifaDiaria, diasAlquiler, fechaInicio);
		setCapacidadKgReal(capacidadKgReal);
	}
	
	
	
	
	public int getSuplementoCarga() {
		return suplementoCarga;
	}
	
	
	
	public double getCapacidadKg() {
		return capacidadKg;
	}

	
	
	public double getCapacidadKgReal() {
		return capacidadKgReal;
	}

	public void setCapacidadKgReal(double capacidadKgReal) {
		this.capacidadKgReal = capacidadKgReal;
	}



	@Override
	public float calcularImporteFinal() {
		float tarifa = getTarifaDiaria() * getDiasAlquiler();
		
		if(capacidadKgReal > getCapacidadKg()) {
			
			tarifa = tarifa + suplementoCarga;
			
			}
		
		float ivaTarifa = tarifa * getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	
	
	@Override
	public String toString() {
		if(capacidadKgReal > getCapacidadKg()) {
			
			return "Furgoneta reservada correctamente. El cliente es: " + getCliente() + ". Su código de reserva es: " + getCodigo() + ". Rentó la FURGONETA por " + getDiasAlquiler() + " días a un precio diario de " + getTarifaDiaria() + " euros el día " + getFechaInicio().getDayOfMonth() + " de " + getFechaInicio().getMonth() + " de " + getFechaInicio().getYear()  + " lo tiene que devolver el día " + getFechaDevolucionPrevista().getDayOfMonth() + " de " + getFechaDevolucionPrevista().getMonth() + " de " + getFechaDevolucionPrevista().getYear()  + " y pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + diasParaDevolucion() + " días para que el cliente devuelva la FURGONETA. La furgoneta tiene una capacidad máxima de " + getCapacidadKgReal() + " kilos. Pero el máximo permitido es de " + getCapacidadKg() + " kilos por lo que se le sumó un importe de " + getSuplementoCarga() + "€.";
			
			}
		
		else {
			
			return "Furgoneta reservada correctamente. El cliente es: " + getCliente() + ". Su código de reserva es: " + getCodigo() + ". Rentó la FURGONETA por " + getDiasAlquiler() + " días a un precio diario de " + getTarifaDiaria() + " euros el día " + getFechaInicio().getDayOfMonth() + " de " + getFechaInicio().getMonth() + " de " + getFechaInicio().getYear()  + " lo tiene que devolver el día " + getFechaDevolucionPrevista().getDayOfMonth() + " de " + getFechaDevolucionPrevista().getMonth() + " de " + getFechaDevolucionPrevista().getYear()   + " y pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + diasParaDevolucion() + " días para que el cliente devuelva la FURGONETA. La furgoneta tiene una capacidad máxima de " + getCapacidadKgReal() + " kilos.";

			}
	}

	

}
