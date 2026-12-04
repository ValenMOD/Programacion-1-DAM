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
		
		float tarifa = super.getTarifaDiaria() * super.getDiasAlquiler();
		float descuentoTarifa = tarifa * getDescuentoEco();
		float tarifaConDescuento = tarifa - descuentoTarifa;
		float ivaTarifa = tarifaConDescuento * super.getIva();
		float tarifaTotal = tarifaConDescuento + ivaTarifa;
		return tarifaTotal;
		
	}
	
	@Override
	public String toString() {
		return "Eléctrico reservado correctamente. El cliente es: " + super.getCliente() + ". Su código de reserva es: " + super.getCodigo() + ". Rentó el ELÉCTRICO por " + super.getDiasAlquiler() + " días a un precio diario de " + super.getTarifaDiaria() + " euros el día " + super.getFechaInicio().getDayOfMonth() + " de " + super.getFechaInicio().getMonth() + " de " + super.getFechaInicio().getYear() + " lo tiene que devolver el día " + super.getFechaDevolucionPrevista().getDayOfMonth() + " de " + super.getFechaDevolucionPrevista().getMonth() + " de " + super.getFechaDevolucionPrevista().getYear()   + " y pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + super.diasParaDevolucion() + " días para que el cliente devuelva el ELÉCTRICO." + " Incluye cable de carga? " + isIncluyyeCableCarga(incluyyeCableCarga);
	}
}
