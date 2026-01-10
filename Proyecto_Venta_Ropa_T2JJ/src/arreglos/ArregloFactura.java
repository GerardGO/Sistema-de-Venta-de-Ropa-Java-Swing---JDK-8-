package arreglos;

import entidad.ClaseFactura;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ArregloFactura {

	private ArrayList<ClaseFactura> fac;

	public ArregloFactura() {
		// crear un objeto fac
		fac = new ArrayList<ClaseFactura>();
		listarPersonasFactura();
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

	public ClaseFactura buscarPorVendedor(int codigo) {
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
	public void GrabarPersonasFactura() {
		// obligatorio
		try {
			// Primero declarar un objeto para pw
			PrintWriter pw;
			// Declarar un objeto basado a la clase Persona
			ClaseFactura objP;
			// Declarar una variable de tipo String
			String fila;
			// Crear el objeto pw
			pw = new PrintWriter(new FileWriter("Factura.txt"));

			// FileWriter... abrir el archivo en modo de escritura

			// uso del for para hacer el recorrido del Arraylist
			for (int x = 0; x < tamanio(); x++) {
				// cargar los datos al objeto objP
				objP = fac.get(x);
				// enviar los datos que tiene objP a fila
				fila = objP.getCodFactura() + ";" +
						objP.getCodCliente() + ";" +
						objP.getCodVendedor() + ";" +
						objP.getFecha() + ";" +

						// nuevos
						objP.getSubTotal() + ";" +
						objP.getIgv() + ";" +
						objP.getTotal();
				/*
				 * ClaseFactura.getSumImportes()+";"+
				 * ClaseFactura.getSumIGV()+";"+
				 * ClaseFactura.getSumTotalPago();
				 */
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
	public void listarPersonasFactura() {
		try {
			// Declarar un objeto br
			BufferedReader br;
			// declarar variables para recuperar los datos
			int codF, codC, codV;
			String fila, fecha;
			double subtotal, igv, total;
			// declarar un arreglo lineal de tipo String
			String[] s;
			// Crear el br
			br = new BufferedReader(new FileReader("Factura.txt"));
			// abre el archivo en modo de lectura
			// hacer el recorrido
			while ((fila = br.readLine()) != null) {
				s = fila.split(";");
				codF = Integer.parseInt(s[0]);
				codC = Integer.parseInt(s[1]);
				codV = Integer.parseInt(s[2]);
				fecha = s[3];
				subtotal = Double.parseDouble(s[4]);
				igv = Double.parseDouble(s[5]);
				total = Double.parseDouble(s[6]);
				// enviar los datos de las variable
				// al arraYlist
				fac.add(new ClaseFactura(codF, codC, codV, fecha, subtotal, igv, total));
			}
			// fila=1010;YONS;70.0;1.77
			// fila 1020;Clementina;50.0;1.6
			// CERRANDO EL br
			br.close();
		} catch (Exception e) {

		}
	}

}