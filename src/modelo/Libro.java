package modelo;

import java.util.Objects;

public class Libro {

	private int id;
	private String titulo;
	private String isbn;
	private String autor;
	private String editorial;
	
	public Libro(int id, String titulo, String isbn, String autor, String editorial) throws Exception {
		super();
		this.id = id;
		this.titulo = titulo;
		this.setIsbn(isbn);
		this.autor = autor;
		this.editorial = editorial;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) throws Exception {
		
		String[] digito = isbn.split("");
		
		int sumaDigIndPar = 0;
		int sumaDigIndImpar = 0;
		int suma = 0;
		for(int i = 0; i < digito.length-1;i++) {
			int d = Integer.parseInt(digito[i]);
			if(i==0 || i%2 == 0) {
				sumaDigIndPar += d*1;
			}else {
				sumaDigIndImpar += d*1;
			}
			
		}
		
		int ultimoDigito = 10-(sumaDigIndPar+(3*sumaDigIndImpar))%10;
		
		if(ultimoDigito != Integer.parseInt(digito[digito.length-1])) 
			throw new Exception("Error: ISBN invalido");
		
		this.isbn = isbn;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getEditorial() {
		return editorial;
	}

	public void setEditorial(String editorial) {
		this.editorial = editorial;
	}
	
	

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Libro other = (Libro) obj;
		return Objects.equals(autor, other.autor) && Objects.equals(editorial, other.editorial) && id == other.id
				&& Objects.equals(isbn, other.isbn) && Objects.equals(titulo, other.titulo);
	}

	@Override
	public String toString() {
		return "Libro [id=" + id + ", titulo=" + titulo + ", isbn=" + isbn + ", autor=" + autor + ", editorial="
				+ editorial + "]\n";
	}
	
	
	
}
