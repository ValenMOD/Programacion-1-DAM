package torresValentin;

import java.time.LocalDate;

public class ReservaElectrico extends Reserva {

	private boolean incluyyeCableCarga;
	
	private final float descuentoEco = 0.10f;

	
	ReservaElectrico(String codigo, String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio, boolean incluyeCableCarga) {
		super(cliente, tarifaDiaria, diasAlquiler, fechaInicio);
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
		
		float tarifa = getTarifaDiaria() * getDiasAlquiler();
		float descuentoTarifa = tarifa * getDescuentoEco();
		float tarifaConDescuento = tarifa - descuentoTarifa;
		float ivaTarifa = tarifaConDescuento * getIva();
		float tarifaTotal = tarifaConDescuento + ivaTarifa;
		return tarifaTotal;
		
	}
	
	@Override
	public String toString() {
		return "Eléctrico reservado correctamente. El cliente es: " + getCliente() + ". Su código de reserva es: " + getCodigo() + ". Rentó el ELÉCTRICO por " + getDiasAlquiler() + " días a un precio diario de " + getTarifaDiaria() + " euros el día " + getFechaInicio().getDayOfMonth() + " de " + getFechaInicio().getMonth() + " de " + getFechaInicio().getYear() + " lo tiene que devolver el día " + getFechaDevolucionPrevista().getDayOfMonth() + " de " + getFechaDevolucionPrevista().getMonth() + " de " + getFechaDevolucionPrevista().getYear()   + " y pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + diasParaDevolucion() + " días para que el cliente devuelva el ELÉCTRICO." + " Incluye cable de carga? " + isIncluyyeCableCarga(incluyyeCableCarga);
	}
}
