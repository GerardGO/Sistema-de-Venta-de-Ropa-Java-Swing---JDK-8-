package arreglos;

import entidad.ClaseProducto;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ArregloProducto {
	private ArrayList<ClaseProducto> pro;

	public ArregloProducto() {
		pro = new ArrayList<ClaseProducto>();
		// falta agregar datos
		listarPersonas();
	}

	public void adicionar(ClaseProducto p) {
		pro.add(p);
	}

	public int tamanio() {
		return pro.size();
	}

	public ClaseProducto obtener(int posi) {
		return pro.get(posi);
	}

	public ClaseProducto buscar(int codigo) {
		for (int i = 0; i < tamanio(); i++)
			if (obtener(i).getCodProducto() == codigo)
				return obtener(i);
		return null;
	}

	public ClaseProducto buscarPorDescrip(String des) {
		for (int i = 0; i < tamanio(); i++)
			if (obtener(i).getDescripcion().equals(des))
				return obtener(i);
		return null;
	}

	public void eliminar(ClaseProducto x) {
		pro.remove(x);
	}

	// METODO REGISTRAR EN ARCHIVO DE TXT
	public void GrabarPersonas() {
		// obligatorio
		try {
			// Primero declarar un objeto para pw
			PrintWriter pw;
			// Declarar un objeto basado a la clase Persona
			ClaseProducto objP;
			// Declarar una variable de tipo String
			String fila;
			// Crear el objeto pw
			pw = new PrintWriter(new FileWriter("Producto.txt"));

			// FileWriter... abrir el archivo en modo de escritura

			// uso del for para hacer el recorrido del Arraylist
			for (int x = 0; x < tamanio(); x++) {
				// cargar los datos al objeto objP
				objP = pro.get(x);
				// enviar los datos que tiene objP a fila
				fila = objP.getCodProducto() + ";" +
						objP.getStockMin() + ";" +
						objP.getStockMax() + ";" +
						objP.getStockActual() + ";" +
						objP.getDescripcion() + ";" +
						objP.getCategoria() + ";" +
						objP.getPrecio();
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
			int cod, stockMin, stockMax, stockActual;
			String fila, descripcion, categoria;
			double precio;
			// declarar un arreglo lineal de tipo String
			String[] s;
			// Crear el br
			br = new BufferedReader(new FileReader("Producto.txt"));
			// abre el archivo en modo de lectura
			// hacer el recorrido
			while ((fila = br.readLine()) != null) {
				s = fila.split(";");
				cod = Integer.parseInt(s[0]);
				stockMin = Integer.parseInt(s[1]);
				stockMax = Integer.parseInt(s[2]);
				stockActual = Integer.parseInt(s[3]);
				descripcion = s[4];
				categoria = s[5];
				precio = Double.parseDouble(s[6]);
				// enviar los datos de las variable
				// al arraYlist
				pro.add(new ClaseProducto(cod, stockMin, stockMax, stockActual, descripcion, categoria, precio));
			}
			// fila=1010;YONS;70.0;1.77
			// fila 1020;Clementina;50.0;1.6
			// CERRANDO EL br
			br.close();
		} catch (Exception e) {

		}
	}
}
