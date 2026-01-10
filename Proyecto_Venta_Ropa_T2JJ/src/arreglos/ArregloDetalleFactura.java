package arreglos;

import entidad.ClaseFactura;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ArregloDetalleFactura {

	private ArrayList<ClaseFactura> fac;

	public ArregloDetalleFactura() {
		// crear un objeto fac
		fac = new ArrayList<ClaseFactura>();
		listarDetalleFactura();
	}

	// OPERACIONES B�SICAS
	public void adicionar(ClaseFactura f) {
		fac.add(f);
	}

	public int tamanio() {
		return fac.size();
	}

	public ClaseFactura obtener(int posi) {
		return fac.get(posi);
	}

	public ClaseFactura buscar(int codigo) {
		for (int i = 0; i < tamanio(); i++)
			if (obtener(i).getCodFactura() == codigo)
				return obtener(i);
		return null;
	}

	// NUEVOS M�TODOS
	public ClaseFactura buscarPorCodProducto(int codigo) {
		for (int i = 0; i < tamanio(); i++)
			if (obtener(i).getCodProducto() == codigo)
				return obtener(i);
		return null;
	}

	public ClaseFactura buscarPorCodVendedor(int codigo) {
		for (int i = 0; i < tamanio(); i++)
			if (obtener(i).getCodVendedor() == codigo)
				return obtener(i);
		return null;
	}

	public void eliminar(ClaseFactura x) {
		fac.remove(x);
	}

	// METODO REGISTRAR EN ARCHIVO DE
	// TXT-----------------------------------------------------------------------------
	// METODO REGISTRAR EN ARCHIVO DE
	// TXT-----------------------------------------------------------------------------
	// METODO REGISTRAR EN ARCHIVO DE
	// TXT-----------------------------------------------------------------------------
	public void GrabarDetalleFactura() {
		// obligatorio
		try {
			// Primero declarar un objeto para pw
			PrintWriter pw;
			// Declarar un objeto basado a la clase Persona
			ClaseFactura objP;
			// Declarar una variable de tipo String
			String fila;
			// Crear el objeto pw
			pw = new PrintWriter(new FileWriter("DetalleFactura.txt"));

			// FileWriter... abrir el archivo en modo de escritura

			// uso del for para hacer el recorrido del Arraylist
			for (int x = 0; x < tamanio(); x++) {
				// cargar los datos al objeto objP
				objP = fac.get(x);
				// enviar los datos que tiene objP a fila
				fila = objP.getCodFactura() + ";" +
				// nuevo
						objP.getCodVendedor() + ";" +
						objP.getCodProducto() + ";" +
						objP.getDesProducto() + ";" +
						objP.getUnd() + ";" +
						objP.getPrecio() + ";" +
						objP.importe();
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
	public void listarDetalleFactura() {
		try {
			// Declarar un objeto br
			BufferedReader br;
			// declarar variables para recuperar los datos
			int codF, codP, codV, und;
			String fila, des;
			double precio, importe;
			// declarar un arreglo lineal de tipo String
			String[] s;
			// Crear el br
			br = new BufferedReader(new FileReader("DetalleFactura.txt"));
			// abre el archivo en modo de lectura
			// hacer el recorrido
			while ((fila = br.readLine()) != null) {
				s = fila.split(";");
				codF = Integer.parseInt(s[0]);
				// nuevo
				codV = Integer.parseInt(s[1]);
				codP = Integer.parseInt(s[2]);
				des = s[3];
				und = Integer.parseInt(s[4]);
				precio = Double.parseDouble(s[5]);
				importe = Double.parseDouble(s[6]);
				// enviar los datos de las variable
				// al arraYlist
				fac.add(new ClaseFactura(codF, codP, codV, und, des, precio));
			}
			// fila=1010;YONS;70.0;1.77
			// fila 1020;Clementina;50.0;1.6
			// CERRANDO EL br
			br.close();
		} catch (Exception e) {

		}
	}

}
