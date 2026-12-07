package torresValentin;

import java.time.LocalDate;

public class ReservaFurgoneta extends Reserva {
	

	private final int suplementoCarga = 50;
	
	private static final double capacidadKg = 3500;
	
	private double capacidadKgReal;
	
	private final int margenEntregaCortesia = 2;
	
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



	public int getMargenEntregaCortesia() {
		return margenEntregaCortesia;
	}




	@Override
	public float calcularImporteFinal() {
		float tarifa = super.getTarifaDiaria() * super.getDiasAlquiler();
		
		if(capacidadKgReal > getCapacidadKg()) {
			
			tarifa = tarifa + suplementoCarga;
			
			}
		
		float ivaTarifa = tarifa * super.getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	@Override
	public float getImporteFinal() {
		calcularImporteFinal();
		return calcularImporteFinal();
	}
	
	@Override
	public String toString() {
		
		//Si la capacidad máxima es inferior a la que el usuario argumenta, se le cobrará un recargo en su tarifa.
		if(capacidadKgReal > getCapacidadKg()) {
			
			return "Furgoneta reservada correctamente. El cliente es: " + super.getCliente() + ". Su código de reserva es: " + super.getCodigo() + ". Rentó la FURGONETA por " + super.getDiasAlquiler() + " días a un precio diario de " + super.getTarifaDiaria() + " euros el día " + super.getFechaInicio().getDayOfMonth() + " de " + super.getFechaInicio().getMonth() + " de " + super.getFechaInicio().getYear()  + " lo tiene que devolver el día " + super.getFechaDevolucionPrevista().getDayOfMonth() + " de " + super.getFechaDevolucionPrevista().getMonth() + " de " + super.getFechaDevolucionPrevista().getYear()  + " pero tiene un margen de cortesía de " + getMargenEntregaCortesia() + " días. Deberá pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + super.diasParaDevolucion() + " días para que el cliente devuelva la FURGONETA. La furgoneta tiene una capacidad máxima de " + getCapacidadKgReal() + " kilos. Pero el máximo permitido es de " + getCapacidadKg() + " kilos por lo que se le sumó un importe de " + getSuplementoCarga() + "€.";
			
			}
		
		else {
			
			return "Furgoneta reservada correctamente. El cliente es: " + super.getCliente() + ". Su código de reserva es: " + super.getCodigo() + ". Rentó la FURGONETA por " + super.getDiasAlquiler() + " días a un precio diario de " + super.getTarifaDiaria() + " euros el día " + super.getFechaInicio().getDayOfMonth() + " de " + super.getFechaInicio().getMonth() + " de " + super.getFechaInicio().getYear()  + " lo tiene que devolver el día " + super.getFechaDevolucionPrevista().getDayOfMonth() + " de " + super.getFechaDevolucionPrevista().getMonth() + " de " + super.getFechaDevolucionPrevista().getYear()   + " pero tiene un margen de cortesía de " + getMargenEntregaCortesia() + " días. Deberá pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + super.diasParaDevolucion() + " días para que el cliente devuelva la FURGONETA. La furgoneta tiene una capacidad máxima de " + getCapacidadKgReal() + " kilos.";

			}
	}




	@Override
	public String exportar(Reserva reserva) {
		// TODO Auto-generated method stub
		return super.getCodigo() + "_" + super.getCliente() + "_" + super.getTarifaDiaria() + "_" + super.getDiasAlquiler() + "_" + this.getImporteFinal() + "_" + super.getFechaInicio() + "_" + super.getFechaDevolucionPrevista() + "_" + super.getFechaDevolucionReal() + "_" + super.getEstado() + "_" + this.getCapacidadKgReal();
	}

	

}
