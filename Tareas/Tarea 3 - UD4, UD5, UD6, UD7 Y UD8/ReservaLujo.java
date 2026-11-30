package torresValentin;

import java.time.LocalDate;

public class ReservaLujo extends Reserva {

	
	private final int seguroPremium = 100;
	
	private String choferAsignado;
	
	
	ReservaLujo(String codigo, String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio, String choferAsignado) {
		super(codigo, cliente, tarifaDiaria, diasAlquiler, fechaInicio);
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
		
		float tarifa = this.getTarifaDiaria() * this.getDiasAlquiler() + (this.getSeguroPremium());
		float ivaTarifa = tarifa * this.getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	
	
	@Override
	public String toString() {
		return "Reserva de lujo gestionada correctamente. El cliente es: " + this.getCliente() + ". Su código de reserva es: " + this.getCodigo() + ". Rentó el vehículo de lujo por " + this.getDiasAlquiler() + " días a un precio diario de " + this.getTarifaDiaria() + " euros el día " + this.getFechaInicio() + " lo tiene que devolver el día " + this.getFechaDevolucionPrevista() + " y pagar una tarifa de " + String.format("%.2f", this.calcularImporteFinal()) + "€. Ya que este incluye un seguro premium." + " Quedan " + this.diasParaDevolucion() + " días para que el cliente devuelva el vehículo de lujo. El chofer es " + this.getChoferAsignado() + ".";
	}

	
}
