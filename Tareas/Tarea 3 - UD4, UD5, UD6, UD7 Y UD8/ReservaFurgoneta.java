package torresValentin;

import java.time.LocalDate;

public class ReservaFurgoneta extends Reserva {
	

	private int suplementoCarga;
	
	private double capacidadKg;
	
	
	ReservaFurgoneta(String codigo, String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio, double capacidadKg) {
		super(codigo, cliente, tarifaDiaria, diasAlquiler, fechaInicio);
		setCapacidadKg(capacidadKg);
	}
	
	
	public int getSuplementoCarga() {
		return suplementoCarga;
	}

	public void setSuplementoCarga(int suplementoCarga) {
		this.suplementoCarga = suplementoCarga;
	}

	
	
	public double getCapacidadKg() {
		return capacidadKg;
	}

	public void setCapacidadKg(double capacidadKg) {
		this.capacidadKg = capacidadKg;
	}

	
	@Override
	public float calcularImporteFinal() {
		//Hay que añadirle el suplemento.
		float tarifa = this.getTarifaDiaria() * this.getDiasAlquiler();
		float ivaTarifa = tarifa * this.getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	
	
	@Override
	public String toString() {
		return "Furgoneta reservada correctamente. El cliente es: " + this.getCliente() + ". Su código de reserva es: " + this.getCodigo() + ". RenStó la FURGONETA por " + this.getDiasAlquiler() + " días a un precio diario de " + this.getTarifaDiaria() + " euros el día " + this.getFechaInicio() + " lo tiene que devolver el día " + this.getFechaDevolucionPrevista() + " y pagar una tarifa de " + String.format("%.2f", this.calcularImporteFinal()) + "€." + " Quedan " + this.diasParaDevolucion() + " días para que el cliente devuelva la FURGONETA. La furgoneta tiene una capacidad máxima de " + this.getCapacidadKg() + " kilos.";
	}

	

}
