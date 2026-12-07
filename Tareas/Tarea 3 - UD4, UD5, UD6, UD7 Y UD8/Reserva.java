package torresValentin;

import java.time.LocalDate;
import java.time.Period;
import java.util.Random;

public class Reserva implements Exportable {

	//Creamos el enumerado con los tres estados distintos.
	enum EstadoReserva {RETRASADA , FINALIZADA , ACTIVA};
	
	//Creamos los diferentes atributos de la clase:
	private String codigo = "RES-";
	private String cliente;
	private float tarifaDiaria;
	private int diasAlquiler;
	private float importeFinal;
	private LocalDate fechaInicio;
	private LocalDate fechaDevolucionPrevista;
	private LocalDate fechaDevolucionReal;
	private EstadoReserva estado;
	private boolean devuelto;
	private final int margenEntregaCortesia = 0;
	private final static float iva = 0.21f;
	
	
	//Creamos el constructor de la clase.
	Reserva(String cliente , float tarifaDiaria , int diasAlquiler , LocalDate fechaInicio) {
		setCodigo();
		setCliente(cliente);
		setTarifaDiaria(tarifaDiaria);
		setDiasAlquiler(diasAlquiler);
		setFechaInicio(fechaInicio);
		getFechaDevolucionPrevista();
		
		if(!getFechaInicio().isAfter(LocalDate.now())) {
			
			setEstado();
			
			}
		
	}
	
	

	public int diasParaDevolucion() {
		
			Period diasParaDevolucion = Period.between(LocalDate.now(), fechaDevolucionPrevista);
			return diasParaDevolucion.getDays();
	}
	
	public float calcularImporteFinal() {
		
		float tarifa = this.tarifaDiaria * this.diasAlquiler;
		float ivaTarifa = tarifa * iva;
		float tarifaTotal = tarifa + ivaTarifa;
		return tarifaTotal;
		
	}
	
	public void cerrarReserva() {
		
		calcularImporteFinal();
		this.devuelto = true;
		this.estado = EstadoReserva.FINALIZADA;
		setFechaDevolucionReal(LocalDate.now());
		
	}
	
	public void cerrarReserva(int dia , int mes , int anyo) {
		
		if(!LocalDate.of(anyo, mes, dia).isBefore(LocalDate.now())) {
		
			calcularImporteFinal();
			this.devuelto = true;
			this.estado = EstadoReserva.FINALIZADA;
			setFechaDevolucionReal(LocalDate.of(anyo, mes, dia));

			System.out.println("Reserva cerrada correctamente.");

			}
		else {
			
			System.out.println("Por favor introduce una fecha válida.");
						
			}
		
		
	}

	
	//Creamos los setters y los getters.
	
	public String getCodigo() {
		return codigo;
	}

	public String setCodigo() {
		
		this.codigo = "RES-";
		
		char numeros[] = {'0' , '1' , '2' , '3' , '4' , '5' , '6' , '7' , '8' , '9'};
		char letras[] = {'A' , 'B' , 'C' , 'D', 'E' , 'F' , 'G' , 'H' , 'I' , 'J' , 'K' , 'L', 'M' , 'N' , 'O' , 'P', 'Q' , 'R' , 'S' , 'T', 'U' , 'V' , 'W' , 'X', 'Y' , 'Z'};
		
		Random aleatorio = new Random();
		
		for(int i = 0; i < 4; i++) {
			
			char valorNumero = numeros[aleatorio.nextInt(0 , numeros.length)];
			this.codigo = this.codigo + valorNumero;
			
			}
		
		this.codigo = this.codigo + "-";
		
		for(int i = 0; i < 2; i++) {
			
			char valorLetra = letras[aleatorio.nextInt(0 , letras.length)];
			this.codigo = this.codigo + valorLetra;
			
			}
		
		return this.codigo;
	}

	
	
	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	
	
	public float getTarifaDiaria() {
		return tarifaDiaria;
	}

	public void setTarifaDiaria(float tarifaDiaria) {
		this.tarifaDiaria = tarifaDiaria;
	}

	
	
	public int getDiasAlquiler() {
		return diasAlquiler;
	}

	public void setDiasAlquiler(int diasAlquiler) {
		this.diasAlquiler = diasAlquiler;
	}

	
	
	public float getImporteFinal() {
		return importeFinal;
	}

	public void setImporteFinal(float importeFinal) {
		this.importeFinal = importeFinal;
	}

	
	
	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	
	
	public LocalDate getFechaDevolucionPrevista() {
		fechaDevolucionPrevista = this.fechaInicio.plusDays(diasAlquiler);
		return fechaDevolucionPrevista;
	}
		
	
	
	public LocalDate getFechaDevolucionReal() {
		return fechaDevolucionReal;
	}

	public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) {
		this.fechaDevolucionReal = fechaDevolucionReal;
	}



	public EstadoReserva getEstado() {
		return estado;
	}

	
	//Programamos los estados:
	public void setEstado() {
		
		if(fechaDevolucionPrevista.isBefore(LocalDate.now()) && !devuelto) {
			
			this.estado = EstadoReserva.RETRASADA;
			
			}
		else if (!fechaDevolucionPrevista.isBefore(LocalDate.now()) && !devuelto) {
			
			this.estado = EstadoReserva.ACTIVA;
			
			}
		else {
			
			this.estado = EstadoReserva.FINALIZADA;
			
			}
		
	}

	
	
	public boolean isDevuelto() {
		return devuelto;
	}

	public void devolverVehiculo() {
		this.devuelto = true;
	}



	public float getIva() {
		return iva;
	}
	
	
	
	public int getMargenEntregaCortesia() {
		return margenEntregaCortesia;
	}
	
	
	//Programamos el metodo toString para poder imprimir toda la información del objeto en una línea de código.
	@Override
	public String toString() {
		return "Reserva procesada correctamente. El cliente es: " + getCliente() + ". Su código de reserva es: " + getCodigo() + ". Rentó el vehiculo por " + getDiasAlquiler() + " días a un precio diario de " + getTarifaDiaria() + " euros el día " + getFechaInicio().getDayOfMonth() + " de " + getFechaInicio().getMonth() + " de " + getFechaInicio().getYear() + " lo tiene que devolver el día " + getFechaDevolucionPrevista().getDayOfMonth() + " de " + getFechaDevolucionPrevista().getMonth() + " de " + getFechaDevolucionPrevista().getYear()  + " y pagar una tarifa de " + String.format("%.2f", calcularImporteFinal()) + "€." + " Quedan " + diasParaDevolucion() + " días para que el cliente devuelva el vehiculo.";
	}


	//Método de la interfaz "exportable".
	@Override
	public String exportar(Reserva reserva) {
		// TODO Auto-generated method stub
		return this.getCodigo() + "_" + this.getCliente() + "_" + this.getTarifaDiaria() + "_" + this.getDiasAlquiler() + "_" + this.getImporteFinal() + "_" + this.getFechaInicio() + "_" + this.getFechaDevolucionPrevista() + "_" + this.getFechaDevolucionReal() + "_" + this.getEstado();
	}




	
	
	
}
