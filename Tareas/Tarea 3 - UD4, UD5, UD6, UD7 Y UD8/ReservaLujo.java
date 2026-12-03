package torresValentin;

import java.time.LocalDate;

public class ReservaLujo extends Reserva {

	
	private final int seguroPremium = 100;
	
	private String choferAsignado;
	
	
	ReservaLujo(String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio, String choferAsignado) {
		super(cliente, tarifaDiaria, diasAlquiler, fechaInicio);
		setChoferAsignado(choferAsignado);
	}

	
	

	
	public int getSeguroPremium() {
		return seguroPremium;
	}
	

	
	public String getChoferAsignado() {
		return choferAsignado;
	}

	public void setChoferAsignado(String choferAsignado) {
		this.choferAsignado = choferAsignado;
	}



	@Override
	public float calcularImporteFinal() {
		
		float tarifa = getTarifaDiaria() * getDiasAlquiler() + (getSeguroPremium());
		float ivaTarifa = tarifa * getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	
	
	@Override
	public String toString() {
		return "Reserva de lujo gestionada correctamente. El cliente es: " + getCliente() + ". Su código de reserva es: " + getCodigo() + ". Rentó el vehículo de lujo por " + getDiasAlquiler() + " días a un precio diario de " + getTarifaDiaria() + " euros el día " + getFechaInicio() + " lo tiene que devolver el día " + getFechaDevolucionPrevista() + " y pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€. Ya que este incluye un seguro premium." + " Quedan " + diasParaDevolucion() + " días para que el cliente devuelva el vehículo de lujo. El chofer es " + getChoferAsignado() + ".";
	}

	
}
