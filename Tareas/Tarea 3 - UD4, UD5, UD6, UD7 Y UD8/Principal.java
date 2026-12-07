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

import torresValentin.Reserva.EstadoReserva;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//Creamos el ArrayList "reservas". Aquí se guardarán las reservas.
		ArrayList<Reserva> reservas = new ArrayList<Reserva>();
		
		
		
		//LEER EN UN FICHERO.
		//Definimos la ruta del fichero en la carpeta raíz.
		String ruta = System.getProperty("user.dir") + File.separator + "reservas.txt";
		System.out.println(ruta);
		FileReader lector;
				
		try {
			lector = new FileReader(ruta);
			BufferedReader bfLector = new BufferedReader(lector);
			
			String linea = "";
			
			//Leemos el fichero línea por línea hasta que no tenga más contenido.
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
		
		//ESCRIBIR EN UN FICHERO
		
		try {
			
			FileWriter escritor = new FileWriter(ruta, true);
			BufferedWriter bfEscritor = new BufferedWriter(escritor);
			
			//Cada vez que ejecutemos el programa, se escribirá en el fichero el siguiente mensaje:
			String registro = "hola. esto es una prueba.";
			
			bfEscritor.newLine();
			bfEscritor.write(registro);
			
			bfEscritor.close();
			escritor.close();
		
		} catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		
		
		
		//Creamos unas reservas para poder experimentar con el programa.
		
		Reserva prueba = new Reserva("Valen", 50, 4, LocalDate.now());
	
		
		System.out.println();
		
		
		Reserva rt1 = new ReservaTurismo("Juan", 50, 4, LocalDate.of(2026, 11, 25));
		
		Reserva rf1 = new ReservaFurgoneta("Pablo", 50, 4, LocalDate.of(2026, 12, 5), 8000);
		
		Reserva re1 = new ReservaElectrico("Noa", 50, 4, LocalDate.of(2026, 11, 28), true);
		
		Reserva rl1 = new ReservaLujo("Miguel", 50, 4, LocalDate.now(), "Javier");
		
		
		System.out.println();		

		//Agregamos las reservas al ArrayList.
		reservas.add(rt1);
		reservas.add(rf1);
		reservas.add(re1);
		reservas.add(rl1);
		reservas.add(prueba);

		Scanner leer = new Scanner(System.in);
		
		String salir = null;
		
		int i = 0;
		
		do {
			
			//Mostramos por pantalla todas las reservas guardadas.
			for(Reserva res : reservas) {
				System.out.println(res);
			}
			
			System.out.println();
			System.out.println();
			System.out.println("Elige una opción.");
			System.out.println("1. Registrar nueva reserva.");
			System.out.println("2. Finalizar/ Devolver vehículo.");
			System.out.println("3. Listar reservas por tipo.");
			System.out.println("4. Mostrar reservas retrasadas");
			System.out.println("5. Calcular facturación total.");
			
			
			int opcion = leer.nextInt();
			
			switch(opcion) {
			
				case 1: 
					
					//Introducir una reserva nueva al ArrayList.
					
					System.out.println("Introduzca el tipo de vehículo:");
					System.out.println("1. Turismo");
					System.out.println("2. Furgoneta");
					System.out.println("3. Eléctrico");
					System.out.println("4. Lujo");
					
					int opcionRes = leer.nextInt();
					
					switch(opcionRes) { //Le damos a elegir al usuario que tipo de vehículo quiere reservar.
					
						case 1:
							
							String cliente = IO.readln("Introduzca el nombre del cliente: ");
							float tarifaDiaria = Float.parseFloat(IO.readln("Introduzca la tarifa diaria: "));
							int diasAlquiler = Integer.parseInt(IO.readln("Introduzca los días de alquiler: "));	
							String fechaInicio = IO.readln("Introduzca la fecha en la que alquila el vehículo (dd/mm/aaaa): ");

							DateTimeFormatter formatoEntrada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
							LocalDate fechaInicioL = LocalDate.parse(fechaInicio , formatoEntrada);

							//Creamos una reserva nueva con la información que nos pasa el usuario.
							Reserva r = new ReservaTurismo(cliente, tarifaDiaria, diasAlquiler, fechaInicioL);
							
							//Una vez creada la reserva la reserva, la agregamos al ArrayList.
							reservas.add(r);
							
							i = 1;
							
							//Imprimimos las reservas.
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
							
							System.out.println("Introduce una opción válida.");
							
							break;
						}
					
					break;
					
				case 2:
					
					String codigo = IO.readln("Introduce el código de la reserva a cerrar");
					
					boolean encontrado = false;
					for(Reserva res : reservas) {
						
						//Recorremos el ArrayList y si se cumple la condición calculamos el importe final.
						if(codigo.equals(res.getCodigo())) {
							
							System.out.println("El importe total a pagar es de " + res.calcularImporteFinal() + " euros.");
							System.out.println("1. Cerrar reserva ahora.");
							System.out.println("2. Cerrar reserva para otro día.");
							
							int cerrarRes = leer.nextInt();
							
							switch(cerrarRes) {
							
								case 1:
									
									String confirmacion = IO.readln("Deseas confirmar el pago? S/N");
									
									if(confirmacion.charAt(0) == 'S') {
										
										res.cerrarReserva();
										System.out.println("Reserva finalizada.");
										
										}
									else {
										System.out.println("No se pudo procesar el pago.");
									}
							
									break;
									
								
								case 2:
									
									String fechaCerrar = IO.readln("Introduzca la fecha para cerrar la reserva (dd/mm/aaaa): ");
									DateTimeFormatter formatoCerrar = DateTimeFormatter.ofPattern("dd/MM/yyyy");
									LocalDate fechaCerrarLD = LocalDate.parse(fechaCerrar , formatoCerrar);
									
									
									confirmacion = IO.readln("Deseas confirmar el pago? S/N");
									
									if(confirmacion.charAt(0) == 'S') {
										
										res.cerrarReserva(Integer.parseInt(fechaCerrar.split("/")[0]), Integer.parseInt(fechaCerrar.split("/")[1]), Integer.parseInt(fechaCerrar.split("/")[2]));
										
										}
									else {
										System.out.println("No se pudo procesar el pago.");
										}
									break;
									
									
								default:
									
									System.out.println("Selecciona una opción válida.");
								}
							
							
							
							
							encontrado = true;
							break;
							}
						
						}
					
					
					//En caso de que se introduzca mal el código, el programa avisará.
					if(!encontrado) {
						
						System.out.println("No se ha encontrado ninguna reserva con ese código.");
						
						}
					
					break;
					
				case 3:
					
					//Volvemos a preguntarle al usuario que tipo de reservas quiere ver.
					
					System.out.println("Introduzca el tipo de vehículo:");
					System.out.println("1. Turismo");
					System.out.println("2. Furgoneta");
					System.out.println("3. Eléctrico");
					System.out.println("4. Lujo");
					
					opcionRes = leer.nextInt();
					
					switch(opcionRes) {
					
						case 1: 
							
							System.out.println("Reservas de turismos:");
							
							i = 1;
							
							for(Reserva res : reservas) {
								
								if(res instanceof ReservaTurismo) {
									
									System.out.println(i + ". " + res);
									i++;
									
									}
								
								}
							
							break;
							
							
						
						case 2:
							
							System.out.println("Reservas de furgoetas:");
							
							i = 1;
							
							for(Reserva res : reservas) {
								
								if(res instanceof ReservaFurgoneta) {
									
									System.out.println(i + ". " + res);
									i++;
									
									}
								
								}
							
							break;
							
							
							
						case 3:
							
							System.out.println("Reservas de eléctricos.");
							
							i = 1;
							
							for(Reserva res : reservas) {
								
								if(res instanceof ReservaElectrico) {
									
									System.out.println(i + ". " + res);
									i++;
									
									}
								
								}
							
							break;
							
							
							
						case 4:
							
							System.out.println("Reservas de lujo:");
							
							i = 1;
							
							for(Reserva res : reservas) {
								
								if(res instanceof ReservaLujo) {
									
									System.out.println(i + ". " + res);
									i++;
									
									}
								
								}
							
							break;
							
							
							
						default:
							
							//En caso de que se introduzca mal la opción se informará.
							
							System.out.println("Introduce una opción válida.");
							break;
						}
					
					break;
					
				case 4:
					
					System.out.println("Reservas retrasadas:");
					
					i = 1;
					
					//Recorremos las reservas y las que tengan de estado "RETRASADA" se imprimiran.
					
					for(Reserva res : reservas) {
						
						if(res.getEstado().equals(EstadoReserva.RETRASADA)) {
							
							System.out.println(i + ". " + res);
							i++;
							
							}
						
						}
					break;
					
					
					
				case 5:
					
					System.out.println("Facturación total: ");
					
					i = 1;
					
					double facturacion = 0;
					
					//Igual que antes, las que tengan de estado "FINALIZADA" se imprimiran y ademas se sumará su importe final.
					
					for(Reserva res : reservas) {
						
						if(res.getEstado().equals(EstadoReserva.FINALIZADA)) {
							
							facturacion = facturacion + res.calcularImporteFinal();
							
							System.out.println(i + ". " + res);
							i++;
							
							}
						
						}
					
					System.out.println("La facturación total es de: " + facturacion + " euros.");
					
					break;
					
					
					
				default:
				
				//En caso de que el usuario introduzca una opción no valida, el programa le informará.
					
				System.out.println("Por favor, selecciona una opción válida.");
				
				break;
			
				}
			
			salir = IO.readln("Escriba \'s\' para salir.");
			
			}
		while(salir.charAt(0)!='s');


	}
}
