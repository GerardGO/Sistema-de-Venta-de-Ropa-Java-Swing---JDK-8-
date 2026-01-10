package arreglos;

import entidad.ClaseVendedor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ArregloVendedor {
	// ATRIBUTO PRIVADO
	private ArrayList<ClaseVendedor> ven;

	// CONSTRUCTOR
	public ArregloVendedor() {
		ven = new ArrayList<ClaseVendedor>();
		// AGREGAR DATOS

		listarPersonas();
	}

	// OPERACIONES B�SICAS
	public void adicionar(ClaseVendedor v) {
		ven.add(v);
	}

	public int tamanio() {
		return ven.size();
	}

	public ClaseVendedor obtener(int posi) {
		return ven.get(posi);
	}

	public ClaseVendedor buscar(int codigo) {
		for (int i = 0; i < tamanio(); i++)
			if (obtener(i).getCodVendedor() == codigo)
				return obtener(i);
		return null;
	}

	public ClaseVendedor buscarPorNombre(String nombre) {
		for (int i = 0; i < tamanio(); i++)
			if ((obtener(i).getNombres() + " " + obtener(i).getApellidos()).equals(nombre))
				return obtener(i);
		return null;
	}

	public void eliminar(ClaseVendedor x) {
		ven.remove(x);
	}

	// METODO REGISTRAR EN ARCHIVO DE TXT
	public void GrabarPersonas() {
		// obligatorio
		try {
			// Primero declarar un objeto para pw
			PrintWriter pw;
			// Declarar un objeto basado a la clase Persona
			ClaseVendedor objP;
			// Declarar una variable de tipo String
			String fila;
			// Crear el objeto pw
			pw = new PrintWriter(new FileWriter("Vendedor.txt"));

			// FileWriter... abrir el archivo en modo de escritura

			// uso del for para hacer el recorrido del Arraylist
			for (int x = 0; x < tamanio(); x++) {
				// cargar los datos al objeto objP
				objP = ven.get(x);
				// enviar los datos que tiene objP a fila
				fila = objP.getCodVendedor() + ";" +
						objP.getCategoria() + ";" +
						objP.getNombres() + ";" +
						objP.getApellidos() + ";" +
						objP.getTelef() + ";" +
						objP.getDni();
				// ESCRIBIR EN pw lo que tiene fila
				pw.println(fila);
			}

			// cerrando el PW
			pw.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	// METODO LISTAR DESDE UN ARCHIVO DE TXT
	public void listarPersonas() {
		try {
			// Declarar un objeto br
			BufferedReader br;
			// declarar variables para recuperar los datos
			int cod, categoria;
			String fila, nombre, apellido, telef, dni;
			// declarar un arreglo lineal de tipo String
			String[] s;
			// Crear el br
			br = new BufferedReader(new FileReader("Vendedor.txt"));
			// abre el archivo en modo de lectura
			// hacer el recorrido
			while ((fila = br.readLine()) != null) {
				s = fila.split(";");
				cod = Integer.parseInt(s[0]);
				categoria = Integer.parseInt(s[1]);
				nombre = s[2];
				apellido = s[3];
				telef = s[4];
				dni = s[5];
				// enviar los datos de las variable
				// al arraYlist
				ven.add(new ClaseVendedor(cod, categoria, nombre, apellido, telef, dni));
			}
			// fila=1010;YONS;70.0;1.77
			// fila 1020;Clementina;50.0;1.6
			// CERRANDO EL br
			br.close();
		} catch (Exception e) {

		}
	}
}
