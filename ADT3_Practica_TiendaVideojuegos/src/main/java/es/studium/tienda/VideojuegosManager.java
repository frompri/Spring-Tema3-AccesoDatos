package es.studium.tienda;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * CRUD (Create, Read, Update y Delete) de los videojuegos en la base de datos usando Hibernate.
 */
public class VideojuegosManager
{
	// Fábrica de sesiones. Lee hibernate.cfg.xml y la clase con anotaciones
	private static SessionFactory sessionFactory = new Configuration()
			.addAnnotatedClass(Videojuegos.class).configure().buildSessionFactory();

	// Abre una sesión nueva con la base de datos
	private static Session getSession()
	{
		return sessionFactory.openSession();
	}

	// CREATE: guarda un videojuego nuevo en la base de datos
	public static void crear(Videojuegos v)
	{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		session.persist(v); // Marca el objeto para guardarlo
		tx.commit();        // Se guarda en la base de datos
		session.close();
		System.out.println("Videojuego insertado: " + v);
	}
	
	// READ: devuelve todos los videojuegos con una consulta HQL
	public static List<Videojuegos> leer()
	{
		Session session = getSession();
		List<Videojuegos> lista = session.createQuery("FROM Videojuegos", Videojuegos.class).list();
		session.close();
		System.out.println("Listado de videojuegos:");
		for (Videojuegos v : lista)
		{
			System.out.println("   " + v);
		}
		return lista;
	}
	
	// READ: busca un videojuego por su id (devuelve null si no existe)
	public static Videojuegos get(int id)
	{
		Session session = getSession();
		Videojuegos v = session.get(Videojuegos.class, id);
		session.close();
		return v;
	}
	
	// UPDATE: modifica un videojuego a partir de su id
	public static void actualizar(Videojuegos v)
	{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		session.merge(v); // Actualiza la fila que tiene ese id
		tx.commit();
		session.close();
		System.out.println("Actualizado correctamente el videojuego de id: " + v.getIdVideojuego());
	}
	
	// DELETE: elimina un videojuego a partir de su id
	public static void eliminar(Videojuegos v)
	{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		// Primero se busca en la BD para que Hibernate lo tenga en la sesión
		Videojuegos encontrado = session.get(Videojuegos.class, v.getIdVideojuego());
		if (encontrado != null)
		{
			session.remove(encontrado);
			System.out.println("Eliminado correctamente el videojuego de id: " + v.getIdVideojuego());
		}
		else
		{
			System.out.println("No existe ningún videojuego con id: " + v.getIdVideojuego());
		}
		tx.commit();
		session.close();
	}
	
	// Cierra la fábrica de sesiones al terminar el programa
	public static void cerrar()
	{
		sessionFactory.close();
	}
}