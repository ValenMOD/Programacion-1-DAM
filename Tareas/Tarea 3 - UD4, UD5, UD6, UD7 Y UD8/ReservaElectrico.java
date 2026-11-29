package torresValentin;

import java.time.LocalDate;

public class ReservaElectrico extends Reserva {

	
	
	ReservaElectrico(String codigo, String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio) {
		super(codigo, cliente, tarifaDiaria, diasAlquiler, fechaInicio);
	
	}



	private final float descuentoEco = 0.10f;

	public float getDescuentoEco() {
		return descuentoEco;
	}
	
	
	
	private boolean incluyyeCableCarga;

	public void setTRUEIncluyyeCableCarga() {
		incluyyeCableCarga = true;
	}
	
	public void setFALSEIncluyyeCableCarga() {
		incluyyeCableCarga = false;
	}

	public boolean isIncluyyeCableCarga() {
		return incluyyeCableCarga;
	}

	
	
	
	
	
}
