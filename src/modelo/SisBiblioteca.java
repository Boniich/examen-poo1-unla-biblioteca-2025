package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SisBiblioteca {

	private List<Estudiante> lstEstudiantes;
	private List<Libro> lstLibros;
	private List<Prestamo> lstPrestamos;
	
	
	
	public SisBiblioteca() {
		this.lstEstudiantes = new ArrayList<Estudiante>();
		this.lstLibros= new ArrayList<Libro>();
		this.lstPrestamos = new ArrayList<Prestamo>();
	}
	
	
	public boolean agregarEstudiante(String nombre, String apellido, long dni) {
		
		int id = 1;
		if(!lstEstudiantes.isEmpty()) id = lstEstudiantes.get(lstEstudiantes.size()-1).getId()+1;
		return lstEstudiantes.add(new Estudiante(id, nombre,apellido,dni));
	}
	
	public boolean agregarLibro(String titulo, String isbn, String autor, String editorial) throws Exception {
		
		int id = 1;
		if(!lstLibros.isEmpty()) id = lstLibros.get(lstLibros.size()-1).getId()+1;
		return lstLibros.add(new Libro(id, titulo,isbn,autor,editorial));
	}
	
	public Estudiante traer(long dni) {
		Estudiante estudianteBuscado = null;
		int index = 0;
		boolean encontrado = false;
		while(index < lstEstudiantes.size() && ! encontrado) {
			if(lstEstudiantes.get(index).getDni() == dni){
				estudianteBuscado = lstEstudiantes.get(index);
				encontrado = true;
				
			}
			index++;
		}
		
		return estudianteBuscado;
	}
	
	public Libro traer(String isbn) {
		Libro libroBuscado = null;
		int index = 0;
		boolean encontrado = false;
		while(index < lstLibros.size() && !encontrado) {
			if(lstLibros.get(index).getIsbn().equalsIgnoreCase(isbn)){
				libroBuscado = lstLibros.get(index);
				encontrado = true;
				
			}
			index++;
		}
		
		return libroBuscado;
	}
	
	public int traerCantPrestamo(Estudiante e) {
		int cantidad = 0;
		for(Prestamo p : lstPrestamos) {
			if(p.getEstudiante().equals(e) && !p.isDevolucion()) {
				cantidad++;
			}
		}
		return cantidad;
	}
	
	public boolean agregarPrestamo(LocalDate fechaPrestamo, Estudiante estudiante, Libro libro) throws Exception {
		
		if(this.traerCantPrestamo(estudiante) == 2) throw new Exception("Error: El estudiante tiene 2 prestamos");
		//Va en el set de fecha de devolucion (Corregir)
		LocalDate fechaDevolucion  = fechaPrestamo.plusDays(7);
		int id = 1;
		if(!lstPrestamos.isEmpty()) id = lstPrestamos.get(lstPrestamos.size()-1).getId()+1;
		return lstPrestamos.add(new Prestamo(id,fechaPrestamo,estudiante,libro,fechaDevolucion)); //No lleva el fechaDevolucion en el constructor
		
	}
	
	public List<Prestamo> traer(LocalDate fechaDevolucion, boolean devolucion){
		List<Prestamo> prestamosNoDevueltos = new ArrayList<Prestamo>();
		
		for(Prestamo p: lstPrestamos) {
			if(p.getFechaDevolucion().equals(fechaDevolucion) && ! devolucion) {
				prestamosNoDevueltos.add(p);
			}
		}
		
		return prestamosNoDevueltos;
	}



	public List<Estudiante> getLstEstudiantes() {
		return lstEstudiantes;
	}



	public void setLstEstudiantes(List<Estudiante> lstEstudiantes) {
		this.lstEstudiantes = lstEstudiantes;
	}



	public List<Libro> getLstLibros() {
		return lstLibros;
	}



	public void setLstLibros(List<Libro> lstLibros) {
		this.lstLibros = lstLibros;
	}



	public List<Prestamo> getLstPrestamos() {
		return lstPrestamos;
	}



	public void setLstPrestamos(List<Prestamo> lstPrestamos) {
		this.lstPrestamos = lstPrestamos;
	}
	
	
	
}
