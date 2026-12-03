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
		
		float tarifa = getTarifaDiaria() * getDiasAlquiler();
		float ivaTarifa = tarifa * getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		tarifaTotal = tarifaTotal + getSeguroPremium();
		return tarifaTotal;
		
	}
	
	
	
	@Override
	public String toString() {
		return "Reserva de lujo gestionada correctamente. El cliente es: " + getCliente() + ". Su código de reserva es: " + getCodigo() + ". Rentó el vehículo de lujo por " + getDiasAlquiler() + " días a un precio diario de " + getTarifaDiaria() + " euros el día " + getFechaInicio().getDayOfMonth() + " de " + getFechaInicio().getMonth() + " de " + getFechaInicio().getYear()  + " lo tiene que devolver el día " + getFechaDevolucionPrevista().getDayOfMonth() + " de " + getFechaDevolucionPrevista().getMonth() + " de " + getFechaDevolucionPrevista().getYear()   + " y pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€. Ya que este incluye un seguro premium." + " Quedan " + diasParaDevolucion() + " días para que el cliente devuelva el vehículo de lujo. El chofer es " + getChoferAsignado() + ".";
	}

	
}
