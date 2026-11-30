package torresValentin;

import java.time.LocalDate;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
//		Reserva r1 = new ReservaElectrico("ABC123", "Manuel");
//		
//		System.out.println(r1.getIva());
//		
//		if(r1 instanceof ReservaElectrico) {
//			ReservaElectrico e1 = (ReservaElectrico) r1;
//			System.out.printf("%.2f%n" , e1.getDescuentoEco());
//			}
//		
//		
//		Reserva r2 = new ReservaElectrico("987ZXY", "Iago");
//		
//		if(r2 instanceof ReservaElectrico) {
//			
//			System.out.println(((ReservaElectrico) r2).isIncluyyeCableCarga());
//			((ReservaElectrico) r2).setTRUEIncluyyeCableCarga();
//			System.out.println(((ReservaElectrico) r2).isIncluyyeCableCarga());
//			
//			ReservaElectrico e2 = (ReservaElectrico)r2;
//			System.out.println(e2.isIncluyyeCableCarga());
//			e2.setTRUEIncluyyeCableCarga();
//			System.out.println(e2.isIncluyyeCableCarga());
//			
//			}
//		
//		
//		ReservaElectrico r3 = new ReservaElectrico("QWERTY", "Alguien");
//		System.out.println(r3.isIncluyyeCableCarga());
//		System.out.println(r3.getIva());
//		
//		
//		ReservaFurgoneta f1 = new ReservaFurgoneta("FURG0", "Antonio", 24, 5);
//		f1.setCapacidadKg(45.5035);
//		System.out.println(f1.getCapacidadKg());
		
		
//		ReservaTurismo t1 = new ReservaTurismo("T1T2T3", "Yo");
//		System.out.println(t1.getIva());
		
//		ReservaLujo l1 = new ReservaLujo("V1P", "Famosete", "Pepe");
//		System.out.println(l1.getChoferAsignado());
//		System.out.println(l1.getSeguroPremium());
		
		
		
		
		
		Reserva prueba = new Reserva("Valen", 50, 2, LocalDate.now());
		System.out.println(prueba.getFechaInicio());
		System.out.println(prueba.calcularImporteFinal());
		System.out.println(prueba.getFechaDevolucionPrevista());
		
		Reserva prueba2 = new Reserva("Torres", 80, 4, LocalDate.of(2026, 11, 11));
		System.out.println(prueba);
		System.out.println(prueba2);
		
		System.out.println(prueba.diasParaDevolucion());
		
		Reserva rt1 = new ReservaTurismo("COD0", "Juan", 60, 17, LocalDate.of(2026, 11, 25));
		System.out.println(rt1);
		
		Reserva re1 = new ReservaElectrico("ELEX", "Noa", 50, 3, LocalDate.of(2026, 11, 28), true);
		System.out.println(re1);
		
		Reserva rf1 = new ReservaFurgoneta("Pablo", 75.5f, 9, LocalDate.of(2026, 12, 2), 8000);
		System.out.println(rf1);
		
		Reserva rl1 = new ReservaLujo("Miguel", 120, 1, LocalDate.now(), "Javier");
		System.out.println(rl1);
		
		Reserva rPrueba = new Reserva("Valentin Torres", 60, 3, LocalDate.of(2026, 12, 1));
		System.out.println(rPrueba);
	}
}
