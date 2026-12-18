package es.studium.tienda;

public class Principal
{
	public static void main(String[] args)
	{
		try
		{
			// 1. CREATE: se crea cuatro videojuegos
			System.out.println("===== 1. CREAR VIDEOJUEGOS =====");
			Videojuegos v1 = new Videojuegos("The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", 59.99);
			Videojuegos v2 = new Videojuegos("God of War Ragnarök", "PlayStation 5", 69.99);
			Videojuegos v3 = new Videojuegos("Forza Horizon 5", "Xbox Series X", 49.99);
			Videojuegos v4 = new Videojuegos("Videojuego de prueba", "PC", 9.99);
			VideojuegosManager.crear(v1);
			VideojuegosManager.crear(v2);
			VideojuegosManager.crear(v3);
			VideojuegosManager.crear(v4);

			// 2. READ: se muestra todos los videojuegos guardados
			System.out.println("\n===== 2. LEER TODOS LOS VIDEOJUEGOS =====");
			VideojuegosManager.leer();

			// 3. READ por id: se busca el videojuego v2 con el id que se le asigna la BD
			System.out.println("\n===== 3. LEER UN VIDEOJUEGO POR SU ID =====");
			Videojuegos buscado = VideojuegosManager.get(v2.getIdVideojuego());
			if (buscado != null)
			{
				System.out.println("Encontrado: " + buscado);
			}

			// 4. UPDATE: el precio de God of War pasa a 99.99 euros
			System.out.println("\n===== 4. ACTUALIZAR EL PRECIO A 99.99 EUROS =====");
			System.out.println("Antes:   " + VideojuegosManager.get(v2.getIdVideojuego()));
			Videojuegos modificado = new Videojuegos(v2.getIdVideojuego(), "God of War Ragnarök", "PlayStation 5", 99.99);
			VideojuegosManager.actualizar(modificado);
			System.out.println("Después: " + VideojuegosManager.get(v2.getIdVideojuego()));

			// 5. DELETE: se elimina el videojuego de prueba
			System.out.println("\n===== 5. ELIMINAR UN VIDEOJUEGO =====");
			VideojuegosManager.eliminar(new Videojuegos(v4.getIdVideojuego()));
			if (VideojuegosManager.get(v4.getIdVideojuego()) == null)
			{
				System.out.println("Comprobación: el videojuego " + v4.getIdVideojuego() + " ya no existe");
			}

			// 6. Estado final de la tabla
			System.out.println("\n===== 6. ESTADO FINAL =====");
			VideojuegosManager.leer();
		}
		catch (Exception e)
		{
			System.err.println("Error durante la operación con Hibernate: " + e.getMessage());
			e.printStackTrace();
		}
		finally
		{
			VideojuegosManager.cerrar();
		}
	}
}