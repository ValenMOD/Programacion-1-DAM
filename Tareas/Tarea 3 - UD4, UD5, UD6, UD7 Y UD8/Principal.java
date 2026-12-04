package torresValentin;

import java.time.LocalDate;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Reserva prueba = new Reserva("Valen", 50, 4, LocalDate.now());
		System.out.println(prueba);
		
		Reserva prueba2 = new Reserva("Torres", 50, 4, LocalDate.of(2026, 11, 11));
		System.out.println(prueba2);
	
		
		System.out.println();
		
		
		Reserva rt1 = new ReservaTurismo("COD0", "Juan", 50, 4, LocalDate.of(2026, 11, 25));
		System.out.println(rt1);
		
		Reserva rf1 = new ReservaFurgoneta("Pablo", 50, 4, LocalDate.of(2026, 12, 5), 8000);
		System.out.println(rf1);
		
		Reserva re1 = new ReservaElectrico("ELEX", "Noa", 50, 4, LocalDate.of(2026, 11, 28), true);
		System.out.println(re1);
		
		Reserva rl1 = new ReservaLujo("Miguel", 50, 4, LocalDate.now(), "Javier");
		System.out.println(rl1);
		
		
		System.out.println();
		
		
		Reserva rPrueba = new Reserva("Valentin Torres", 50, 4, LocalDate.of(2026, 12, 2));
		System.out.println(rPrueba);
		System.out.println(rPrueba.getEstado());
		System.out.println(rPrueba.getFechaDevolucionReal());
		rPrueba.cerrarReserva(4, 12, 2026);;
		System.out.println(rPrueba.getEstado());
		System.out.println(rPrueba.getFechaDevolucionReal());

	}
}
