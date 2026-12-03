package torresValentin;

import java.time.LocalDate;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Reserva prueba = new Reserva("Valen", 50, 2, LocalDate.now());
		System.out.println(prueba);
		
		Reserva prueba2 = new Reserva("Torres", 80, 4, LocalDate.of(2026, 11, 11));
		System.out.println(prueba2);
	
		
		System.out.println();
		
		
		Reserva rt1 = new ReservaTurismo("COD0", "Juan", 60, 17, LocalDate.of(2026, 11, 25));
		System.out.println(rt1);
		
		Reserva re1 = new ReservaElectrico("ELEX", "Noa", 50, 3, LocalDate.of(2026, 11, 28), true);
		System.out.println(re1);
		
		Reserva rf1 = new ReservaFurgoneta("Pablo", 75.5f, 9, LocalDate.of(2026, 12, 2), 8000);
		System.out.println(rf1);
		
		Reserva rl1 = new ReservaLujo("Miguel", 120, 1, LocalDate.now(), "Javier");
		System.out.println(rl1);
		
		
		System.out.println();
		
		
		Reserva rPrueba = new Reserva("Valentin Torres", 60, 3, LocalDate.of(2026, 12, 1));
		System.out.println(rPrueba);
	}
}
