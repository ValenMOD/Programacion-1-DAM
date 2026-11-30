package torresValentin;

import java.time.LocalDate;

public class ReservaElectrico extends Reserva {

	private boolean incluyyeCableCarga;
	
	private final float descuentoEco = 0.10f;

	
	ReservaElectrico(String codigo, String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio, boolean incluyeCableCarga) {
		super(cliente, tarifaDiaria, diasAlquiler, fechaInicio);
		this.setCodigo();
		isIncluyyeCableCarga(incluyeCableCarga);
	
	}




	public float getDescuentoEco() {
		return descuentoEco;
	}
	
	
	
	

	public void setTRUEIncluyyeCableCarga() {
		incluyyeCableCarga = true;
	}
	
	public void setFALSEIncluyyeCableCarga() {
		incluyyeCableCarga = false;
	}

	public boolean isIncluyyeCableCarga(boolean incluyeCableCarga) {
		this.incluyyeCableCarga = incluyeCableCarga;
		return this.incluyyeCableCarga;
	}

	
	
	@Override
	public float calcularImporteFinal() {
		
		float tarifa = this.getTarifaDiaria() * this.getDiasAlquiler();
		float descuentoTarifa = tarifa * this.getDescuentoEco();
		float tarifaConDescuento = tarifa - descuentoTarifa;
		float ivaTarifa = tarifaConDescuento * getIva();
		float tarifaTotal = tarifaConDescuento + ivaTarifa;
		return tarifaTotal;
		
	}
	
	@Override
	public String toString() {
		return "Eléctrico reservado correctamente. El cliente es: " + this.getCliente() + ". Su código de reserva es: " + this.getCodigo() + ". Rentó el ELÉCTRICO por " + this.getDiasAlquiler() + " días a un precio diario de " + this.getTarifaDiaria() + " euros el día " + this.getFechaInicio() + " lo tiene que devolver el día " + this.getFechaDevolucionPrevista() + " y pagar una tarifa de " + String.format("%.2f", this.calcularImporteFinal()) + "€." + " Quedan " + this.diasParaDevolucion() + " días para que el cliente devuelva el ELÉCTRICO." + " Incluye cable de carga? " + this.isIncluyyeCableCarga(incluyyeCableCarga);
	}
}
