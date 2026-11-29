package torresValentin;

import java.time.LocalDate;

public class ReservaTurismo extends Reserva {
	
	ReservaTurismo(String codigo, String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio) {
		super(codigo, cliente, tarifaDiaria, diasAlquiler, fechaInicio);
//		calcularImporteFinal();
		
	}

	@Override
	public float calcularImporteFinal() {
		
		float tarifa = this.getTarifaDiaria() * this.getDiasAlquiler();
		float ivaTarifa = tarifa * getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	
	@Override
	public String toString() {
		return "El cliente es: " + this.getCliente() + ". Su código de reserva es: " + this.getCodigo() + ". Rentó el TURISMO por " + this.getDiasAlquiler() + " días a un precio diario de " + this.getTarifaDiaria() + " euros el día " + this.getFechaInicio() + " lo tiene que devolver el día " + this.getFechaDevolucionPrevista() + " y pagar una tarifa de " + this.calcularImporteFinal() + "€." + " Quedan " + this.diasParaDevolucion() + " días para que el cliente devuelva el TURISMO.";
	}
	
}
