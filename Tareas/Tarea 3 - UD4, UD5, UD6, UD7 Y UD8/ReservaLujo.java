package torresValentin;

import java.time.LocalDate;

public class ReservaLujo extends Reserva {

	
	private final int seguroPremium = 100;
	
	private String choferAsignado;
	
	private final int margenEntregaCortesia = 3;
	
	ReservaLujo(String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio, String choferAsignado) {
		super(cliente, tarifaDiaria, diasAlquiler, fechaInicio);
		
		//Igual que con la clase ReservaFurgoneta, ReservaLujo necesita saber quien es el chofer.
		//Fijaros que pide los mismos requisitos que "Reserva" (clase padre) pero aquí no pide el cable de carga como si lo hace la clase "ReservaElectrico".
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



	public int getMargenEntregaCortesia() {
		return margenEntregaCortesia;
	}





	@Override
	public float calcularImporteFinal() {
		
		float tarifa = super.getTarifaDiaria() * super.getDiasAlquiler();
		float ivaTarifa = tarifa * super.getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		tarifaTotal = tarifaTotal + getSeguroPremium();
		return tarifaTotal;
		
	}
	
	@Override
	public float getImporteFinal() {
		calcularImporteFinal();
		return calcularImporteFinal();
	}
	
	@Override
	public String toString() {
		return "Reserva de lujo gestionada correctamente. El cliente es: " + super.getCliente() + ". Su código de reserva es: " + super.getCodigo() + ". Rentó el vehículo de lujo por " + super.getDiasAlquiler() + " días a un precio diario de " + super.getTarifaDiaria() + " euros el día " + super.getFechaInicio().getDayOfMonth() + " de " + super.getFechaInicio().getMonth() + " de " + super.getFechaInicio().getYear()  + " lo tiene que devolver el día " + super.getFechaDevolucionPrevista().getDayOfMonth() + " de " + super.getFechaDevolucionPrevista().getMonth() + " de " + super.getFechaDevolucionPrevista().getYear()   + " pero tiene un margen de cortesía de " + getMargenEntregaCortesia() + " días. Deberá pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€. Ya que este incluye un seguro premium." + " Quedan " + super.diasParaDevolucion() + " días para que el cliente devuelva el vehículo de lujo. El chofer es " + getChoferAsignado() + ".";
	}





	@Override
	public String exportar(Reserva reserva) {
		// TODO Auto-generated method stub
		return super.getCodigo() + "_" + super.getCliente() + "_" + super.getTarifaDiaria() + "_" + super.getDiasAlquiler() + "_" + this.getImporteFinal() + "_" + super.getFechaInicio() + "_" + super.getFechaDevolucionPrevista() + "_" + super.getFechaDevolucionReal() + "_" + super.getEstado() + "_" + this.getChoferAsignado();
	}

	
}
