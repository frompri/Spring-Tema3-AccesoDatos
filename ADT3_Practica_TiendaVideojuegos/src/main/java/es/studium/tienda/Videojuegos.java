package es.studium.tienda;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Clase POJO que representa un videojuego de la tienda.
 * Se mapea con la tabla videojuegos mediante anotaciones de Hibernate.
 */
@Entity
@Table(name = "videojuegos")
public class Videojuegos
{
	// Clave primaria. La genera MySQL con AUTO_INCREMENT
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idVideojuego")
	private int idVideojuego;

	@Column(name = "titulo", length = 100)
	private String titulo;

	@Column(name = "plataforma", length = 45)
	private String plataforma;

	@Column(name = "precio")
	private double precio;

	// Constructor por defecto (obligatorio en una clase POJO para Hibernate)
	public Videojuegos()
	{
		this.idVideojuego = 0;
		this.titulo = "";
		this.plataforma = "";
		this.precio = 0;
	}

	// Constructor sin id: para crear un videojuego nuevo (el id lo pone la BD)
	public Videojuegos(String titulo, String plataforma, double precio)
	{
		this.idVideojuego = 0;
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.precio = precio;
	}

	// Constructor con todos los atributos: para actualizar un videojuego
	public Videojuegos(int idVideojuego, String titulo, String plataforma, double precio)
	{
		this.idVideojuego = idVideojuego;
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.precio = precio;
	}

	// Constructor solo con el id: para eliminar un videojuego
	public Videojuegos(int idVideojuego)
	{
		this.idVideojuego = idVideojuego;
	}

	// Getters y setters
	public int getIdVideojuego()
	{
		return idVideojuego;
	}

	public void setIdVideojuego(int idVideojuego)
	{
		this.idVideojuego = idVideojuego;
	}

	public String getTitulo()
	{
		return titulo;
	}

	public void setTitulo(String titulo)
	{
		this.titulo = titulo;
	}

	public String getPlataforma()
	{
		return plataforma;
	}

	public void setPlataforma(String plataforma)
	{
		this.plataforma = plataforma;
	}

	public double getPrecio()
	{
		return precio;
	}

	public void setPrecio(double precio)
	{
		this.precio = precio;
	}

	// Muestra los datos del videojuego en una línea
	@Override
	public String toString()
	{
		return idVideojuego + " - " + titulo + " - " + plataforma + " - " + precio + " €";
	}
}