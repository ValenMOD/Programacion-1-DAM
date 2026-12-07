package torresValentin;

import java.time.LocalDate;

public class ReservaTurismo extends Reserva {
	
	ReservaTurismo(String cliente, float tarifaDiaria, int diasAlquiler, LocalDate fechaInicio) {
		super(cliente, tarifaDiaria, diasAlquiler, fechaInicio);
		
		//La clase "ReservaTurismo" no difiere mucho con la clase "Reserva" en lo que respecta al constructor y la sobreescritura de sus métodos.
	}

	@Override
	public float calcularImporteFinal() {
		
		float tarifa = super.getTarifaDiaria() * super.getDiasAlquiler();
		float ivaTarifa = tarifa * super.getIva();
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	@Override
	public float getImporteFinal() {
		calcularImporteFinal();
		return calcularImporteFinal();
	}
	
	@Override
	public String toString() {
		return "Turismo reservado correctamente. El cliente es: " + super.getCliente() + ". Su código de reserva es: " + super.getCodigo() + ". Rentó el TURISMO por " + super.getDiasAlquiler() + " días a un precio diario de " + super.getTarifaDiaria() + " euros el día " + super.getFechaInicio().getDayOfMonth() + " de " + super.getFechaInicio().getMonth() + " de " + super.getFechaInicio().getYear()  + " lo tiene que devolver el día " + super.getFechaDevolucionPrevista().getDayOfMonth() + " de " + super.getFechaDevolucionPrevista().getMonth() + " de " + super.getFechaDevolucionPrevista().getYear()   + " y pagar una tarifa de " +  String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + super.diasParaDevolucion() + " días para que el cliente devuelva el TURISMO.";
	}

	@Override
	public String exportar(Reserva reserva) {
		// TODO Auto-generated method stub
		return super.getCodigo() + "_" + super.getCliente() + "_" + super.getTarifaDiaria() + "_" + super.getDiasAlquiler() + "_" + this.getImporteFinal() + "_" + super.getFechaInicio() + "_" + super.getFechaDevolucionPrevista() + "_" + super.getFechaDevolucionReal() + "_" + super.getEstado();
	}
	
}
