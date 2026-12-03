package torresValentin;

import java.time.LocalDate;

public class ReservaTurismo extends Reserva {
	
	ReservaTurismo(String codigo, String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio) {
		super(cliente, tarifaDiaria, diasAlquiler, fechaInicio);
		
	}

	@Override
	public float calcularImporteFinal() {
		
		float tarifa = getTarifaDiaria() * getDiasAlquiler();
		float ivaTarifa = tarifa * getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	
	@Override
	public String toString() {
		return "Turismo reservado correctamente. El cliente es: " + getCliente() + ". Su código de reserva es: " + getCodigo() + ". Rentó el TURISMO por " + getDiasAlquiler() + " días a un precio diario de " + getTarifaDiaria() + " euros el día " + getFechaInicio() + " lo tiene que devolver el día " + getFechaDevolucionPrevista() + " y pagar una tarifa de " +  String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + diasParaDevolucion() + " días para que el cliente devuelva el TURISMO.";
	}
	
}
