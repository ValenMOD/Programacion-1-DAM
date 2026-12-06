package torresValentin;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Reserva> reservas = new ArrayList<Reserva>();
		
		String ruta = System.getProperty("user.dir") + File.separator + "reservas.txt";
		System.out.println(ruta);
		FileReader lector;
				
		try {
			lector = new FileReader(ruta);
			BufferedReader bfLector = new BufferedReader(lector);
			
			String linea = "";
			
			
			while(linea!=null) {
				linea = bfLector.readLine();
				if(linea!=null) {
					System.out.println(linea);
				}
			}
			
			lector.close();
			bfLector.close();
			
		} catch (FileNotFoundException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		
		try {
			
			FileWriter escritor = new FileWriter(ruta, true);
			BufferedWriter bfEscritor = new BufferedWriter(escritor);
			
			String registro = "xddd";
			
			bfEscritor.newLine();
			bfEscritor.write(registro);
			
			bfEscritor.close();
			escritor.close();
		
		} catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		
		
		Reserva prueba = new Reserva("Valen", 50, 4, LocalDate.now());
	
		
		System.out.println();
		
		
		Reserva rt1 = new ReservaTurismo("Juan", 50, 4, LocalDate.of(2026, 11, 25));
		
		Reserva rf1 = new ReservaFurgoneta("Pablo", 50, 4, LocalDate.of(2026, 12, 5), 8000);
		
		Reserva re1 = new ReservaElectrico("Noa", 50, 4, LocalDate.of(2026, 11, 28), true);
		
		Reserva rl1 = new ReservaLujo("Miguel", 50, 4, LocalDate.now(), "Javier");
		
		
		System.out.println();		

		
		reservas.add(rt1);
		reservas.add(rf1);
		reservas.add(re1);
		reservas.add(rl1);
		reservas.add(prueba);

		Scanner leer = new Scanner(System.in);
		
		String salir = null;
		do {
			
			for(Reserva res : reservas) {
				System.out.println(res);
			}
			
			System.out.println("Elige una opción.");
			System.out.println("1. Registrar nueva reserva.");
			System.out.println("2. Finalizar/ Devolver vehículo.");
			System.out.println("3. Listar reservas por tipo.");
			System.out.println("4. Mostrar reservas retrasadas");
			System.out.println("5. Calcular facturación total.");
			
			Scanner leer = new Scanner(System.in);
			
			int opcion = leer.nextInt();
			
			switch(opcion) {
			
				case 1: 
					
					System.out.println("Introduzca el tipo de vehículo:");
					System.out.println("1. Turismo");
					System.out.println("2. Furgoneta");
					System.out.println("3. Eléctrico");
					System.out.println("4. Lujo");
					
					int opcionRes = leer.nextInt();
					
					switch(opcionRes) {
					
						case 1:
							
							String cliente = IO.readln("Introduzca el nombre del cliente: ");
							float tarifaDiaria = Float.parseFloat(IO.readln("Introduzca la tarifa diaria: "));
							int diasAlquiler = Integer.parseInt(IO.readln("Introduzca los días de alquiler: "));	
							String fechaInicio = IO.readln("Introduzca la fecha en la que alquila el vehículo (dd/mm/aaaa): ");

							DateTimeFormatter formatoEntrada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
							LocalDate fechaInicioL = LocalDate.parse(fechaInicio , formatoEntrada);

							Reserva r = new ReservaTurismo(cliente, tarifaDiaria, diasAlquiler, fechaInicioL);
							
							reservas.add(r);
							
							int i = 1;
							
							for(Reserva res : reservas) {
								
								System.out.println("--- RESERVA N°" + i + " ---");
								System.out.println(res);
								i++;
								
								}
							break;
							
							
							
						case 2: 
							
							cliente = IO.readln("Introduzca el nombre del cliente: ");
							tarifaDiaria = Float.parseFloat(IO.readln("Introduzca la tarifa diaria: "));
							diasAlquiler = Integer.parseInt(IO.readln("Introduzca los días de alquiler: "));	
							fechaInicio = IO.readln("Introduzca la fecha en la que alquila el vehículo (dd/mm/aaaa): ");
							double capacidadRealKg = Double.parseDouble(IO.readln("Introduzca la capacidad de la furgoneta: "));
							
							formatoEntrada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
							fechaInicioL = LocalDate.parse(fechaInicio , formatoEntrada);

							r = new ReservaFurgoneta(cliente, tarifaDiaria, diasAlquiler, fechaInicioL, capacidadRealKg);
							
							reservas.add(r);
							
							i = 1;
							
							for(Reserva res : reservas) {
								
								System.out.println("--- RESERVA N°" + i + " ---");
								System.out.println(res);
								i++;
								
								}
							break;
							

							
						case 3:
							
							cliente = IO.readln("Introduzca el nombre del cliente: ");
							tarifaDiaria = Float.parseFloat(IO.readln("Introduzca la tarifa diaria: "));
							diasAlquiler = Integer.parseInt(IO.readln("Introduzca los días de alquiler: "));	
							fechaInicio = IO.readln("Introduzca la fecha en la que alquila el vehículo (dd/mm/aaaa): ");
							boolean incluyeCableCarga = Boolean.parseBoolean(IO.readln("Incluye cable de carga? (true/false): "));
							
							formatoEntrada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
							fechaInicioL = LocalDate.parse(fechaInicio , formatoEntrada);

							r = new ReservaElectrico(cliente, tarifaDiaria, diasAlquiler, fechaInicioL, incluyeCableCarga);
							
							reservas.add(r);
							
							i = 1;
							
							for(Reserva res : reservas) {
								
								System.out.println("--- RESERVA N°" + i + " ---");
								System.out.println(res);
								i++;
								
								}
							break;
							
							
							
						case 4:
							
							cliente = IO.readln("Introduzca el nombre del cliente: ");
							tarifaDiaria = Float.parseFloat(IO.readln("Introduzca la tarifa diaria: "));
							diasAlquiler = Integer.parseInt(IO.readln("Introduzca los días de alquiler: "));	
							fechaInicio = IO.readln("Introduzca la fecha en la que alquila el vehículo (dd/mm/aaaa): ");
							String choferAsignado = IO.readln("Introduce el nombre del chofer: ");
							
							formatoEntrada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
							fechaInicioL = LocalDate.parse(fechaInicio , formatoEntrada);

							r = new ReservaLujo(cliente, tarifaDiaria, diasAlquiler, fechaInicioL, choferAsignado);
							
							reservas.add(r);
							
							i = 1;
							
							for(Reserva res : reservas) {
								
								System.out.println("--- RESERVA N°" + i + " ---");
								System.out.println(res);
								i++;
								
								}
							break;
							
							
							
						default:
							break;
						}
					
					
					
				case 2:
					
					String codigo = IO.readln("Introduce el código de la reserva a cerrar");
					
					boolean encontrado = false;
					for(Reserva res : reservas) {
						
						if(codigo.equals(res.getCodigo())) {
							
							System.out.println("El importe total a pagar es de " + res.calcularImporteFinal() + " euros.");
							System.out.println("1. Cerrar reserva ahora.");
							System.out.println("2. Cerrar reserva para otro día.");
							
							int cerrarRes = leer.nextInt();
							
							if(cerrarRes == 1) {
								
								String confirmacion = IO.readln("Deseas confirmar el pago? S/N");
								
								if(confirmacion.charAt(0) == 'S') {
									
									res.cerrarReserva();
									System.out.println("Reserva finalizada.");
									
									}
								else {
									System.out.println("No se pudo procesar el pago.");
								}
								
								}
							else if(cerrarRes == 2) {
								
								String fechaCerrar = IO.readln("Introduzca la fecha para cerrar la reserva (dd/mm/aaaa): ");
								DateTimeFormatter formatoCerrar = DateTimeFormatter.ofPattern("dd/MM/yyyy");
								LocalDate fechaCerrarLD = LocalDate.parse(fechaCerrar , formatoCerrar);
								
								if(!fechaCerrarLD.isBefore(LocalDate.now())) {
									
									res.cerrarReserva(Integer.parseInt(fechaCerrar.split("/")[0]), Integer.parseInt(fechaCerrar.split("/")[1]), Integer.parseInt(fechaCerrar.split("/")[2]));
									
									}
								
								
								String confirmacion = IO.readln("Deseas confirmar el pago? S/N");
								
								if(confirmacion.charAt(0) == 'S') {
									
									res.cerrarReserva();
									System.out.println("Reserva finalizada.");
									
									}
								else {
									System.out.println("No se pudo procesar el pago.");
								}
								}
							
							
							res.cerrarReserva();
							
							encontrado = true;
							
							System.out.println("Reserva cerrada correctamente.");
							break;
							}
						
						}
					
					if(!encontrado) {
						
						System.out.println("No se ha encontrado ninguna reserva con ese código.");
						
						}
					
			default:
				break;
			
				}
			}
		while(salir!="s");


	}
}
