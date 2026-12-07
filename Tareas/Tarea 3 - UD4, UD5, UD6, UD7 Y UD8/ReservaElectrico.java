package torresValentin;

import java.time.LocalDate;

public class ReservaElectrico extends Reserva {

	private boolean incluyyeCableCarga;
	
	private final float descuentoEco = 0.10f;

	private final int margenEntregaCortesia = 1;
	
	ReservaElectrico(String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio, boolean incluyeCableCarga) {
		super(cliente, tarifaDiaria, diasAlquiler, fechaInicio);
		
		//Ademas de inicializar los atributos "basicos" para crear una reserva, una reserva de esta clase necesita saber si el obejto incluye o no cable de carga por lo que
		// lo añade al constructor en esta clase.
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

	
	
	public int getMargenEntregaCortesia() {
		return margenEntregaCortesia;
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
	public float getImporteFinal() {
		calcularImporteFinal();
		return calcularImporteFinal();
	}
	
	@Override
	public String toString() {
		return "Eléctrico reservado correctamente. El cliente es: " + super.getCliente() + ". Su código de reserva es: " + super.getCodigo() + ". Rentó el ELÉCTRICO por " + super.getDiasAlquiler() + " días a un precio diario de " + super.getTarifaDiaria() + " euros el día " + super.getFechaInicio().getDayOfMonth() + " de " + super.getFechaInicio().getMonth() + " de " + super.getFechaInicio().getYear() + " lo tiene que devolver el día " + super.getFechaDevolucionPrevista().getDayOfMonth() + " de " + super.getFechaDevolucionPrevista().getMonth() + " de " + super.getFechaDevolucionPrevista().getYear() + " pero tiene un margen de cortesía de " + getMargenEntregaCortesia() + " días. Deberá pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + super.diasParaDevolucion() + " días para que el cliente devuelva el ELÉCTRICO." + " Incluye cable de carga? " + isIncluyyeCableCarga(incluyyeCableCarga);
	}




	@Override
	public String exportar(Reserva reserva) {
		// TODO Auto-generated method stub
		return super.getCodigo() + "_" + super.getCliente() + "_" + super.getTarifaDiaria() + "_" + super.getDiasAlquiler() + "_" + this.getImporteFinal() + "_" + super.getFechaInicio() + "_" + super.getFechaDevolucionPrevista() + "_" + super.getFechaDevolucionReal() + "_" + super.getEstado() + "_" + this.isIncluyyeCableCarga(incluyyeCableCarga);
	}
}
