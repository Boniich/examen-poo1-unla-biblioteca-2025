package test;

import java.time.LocalDate;

import modelo.SisBiblioteca;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SisBiblioteca sistema = new SisBiblioteca();
		
		System.out.println("Test 1");
		sistema.agregarEstudiante("Lucia'", "Vazquez", 11111111);
		sistema.agregarEstudiante("Marcos'", "Rodriguez", 22222222);
		sistema.agregarEstudiante("Juan'", "Martinez", 33333333);
		System.out.println(sistema.getLstEstudiantes());
		
		try {
			System.out.println("Test 2");
			sistema.agregarLibro("Fundamentos de Programacion", "9786071514684", "Luis Joyanes", "Pearson Educacion");
			sistema.agregarLibro("Lenguaje Unificado de Modelado", "9788478290765", "Booch-Rumbaugh-Jacobson", "Pearson Educacion");
			sistema.agregarLibro("UML y Patrones", "9788420534381", "Erich Gamma", "Pearson Educacion");
			sistema.agregarLibro("Patrones de diseño", "9788478290598", "Erich Gamma", "Pearson Educacion");
			sistema.agregarLibro("Estructuras de datos en Java", "9788448156312", "Joyanes Aguilar", "McGraw-Hill");
			System.out.println(sistema.getLstLibros());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		
		System.out.println("Test 3");
		System.out.println(sistema.traer(11111111));
		
		System.out.println("Test 4");
		System.out.println(sistema.traer("9788420534381"));
		
		try {
			System.out.println("Test 5");
			sistema.agregarPrestamo(
					LocalDate.of(2025, 9, 8), 
					sistema.traer(11111111), 
					sistema.traer("9788420534381"));
			
			sistema.agregarPrestamo(
					LocalDate.of(2025, 9, 10), 
					sistema.traer(11111111), 
					sistema.traer("9786071514684"));
			System.out.println(sistema.getLstPrestamos());
			
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		try {
			System.out.println("Test 6");
			sistema.agregarPrestamo(
					LocalDate.of(2025, 9, 11), 
					sistema.traer(11111111), 
					sistema.traer("9788748290765"));
			
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Test 7");
		System.out.println(sistema.traer(LocalDate.of(2025, 9, 17), false));
		
		try {
			System.out.println("Test 8");
			sistema.agregarLibro("Estructuras de datos en Java", "9788448156317", "Joyanes Aguilar", "MacGraw-Hll");

			System.out.println(sistema.getLstLibros());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println("Test 9");
			sistema.agregarLibro("Estructuras de datos en Java", "9788448156312", "Joyanes Aguilar", "MacGraw-Hll");

			System.out.println(sistema.getLstLibros());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

}
