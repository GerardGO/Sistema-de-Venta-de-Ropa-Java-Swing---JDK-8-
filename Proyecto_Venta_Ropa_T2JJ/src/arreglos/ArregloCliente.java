package arreglos;

import entidad.ClaseCliente;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;


public class ArregloCliente {
	//ATRIBUTO PRIVADO
	private ArrayList<ClaseCliente>clien;

	//CONSTRUCTOR
	public ArregloCliente() {
		//Crear un objeto 
		clien = new ArrayList<ClaseCliente>();
		
		//Adicionar
		listarPersonas();
	}

	//OPERACIONES BÁSICAS
	public void adicionar(ClaseCliente c) {
		clien.add(c);
	}
	
	public int tamanio() {
		return clien.size();
	}
	
	public ClaseCliente obtener(int posi) {
		return clien.get(posi);
	}

	public ClaseCliente buscar(int codigo) {
		for (int i=0; i<tamanio(); i++)
			if (obtener(i).getCodCliente() == codigo)
				return obtener(i);
		return null;
	}
	
	public ClaseCliente buscarPorNombre(String nombre) {
		for (int i=0; i<tamanio(); i++)
			if ((obtener(i).getNombres()+" "+obtener(i).getApellidos()).equals(nombre))
				return obtener(i);
		return null;
	}
	

	public void eliminar(ClaseCliente x) {
		clien.remove(x);
	}
	
	//MÉTODO REGISTRAR EN ARCHIVO DE TXT
	public void GrabarPersonas() {
		//obligatorio
		try {
			//Primero declarar un objeto para pw
			PrintWriter pw;
			//Declarar un objeto basado a la clase Persona
			ClaseCliente objP;
			//Declarar una variable de tipo String
			String fila;
			//Crear el objeto pw
			pw=new PrintWriter(new FileWriter("Cliente.txt"));
			
			   // FileWriter... abrir el archivo en modo de escritura
			
			//uso del for para hacer el recorrido  del Arraylist
			for(int x=0;x<tamanio();x++) {
				//cargar los datos al objeto objP
				objP=clien.get(x);
				//enviar los datos que tiene objP a fila
				fila=objP.getCodCliente()+";"+
						objP.getNombres()+";"+
						objP.getApellidos()+";"+
						objP.getTelef()+";"+
						objP.getDni()+";"+
						objP.getCorreo()+";"+
						objP.getDireccion();
				//ESCRIBIR EN pw lo que tiene fila
				pw.println(fila);
			}
			
			//cerrando el PW
			pw.close();
			
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	//MÉTODO LISTAR DESDE UN ARCHIVO DE TXT
	public void listarPersonas() {
		try {
			//Declarar un objeto br
			BufferedReader br;
			//declarar variables para recuperar los datos
			int cod;
			String fila, nombre, apellido, telef, dni, correo, direccion;
			//declarar un arreglo lineal de tipo String
			String []s;
			//Crear el br
			br=new BufferedReader(new FileReader("Cliente.txt"));
			                       //abre el archivo en modo de lectura
			//hacer el recorrido
			while((fila=br.readLine())!=null) {
				s=fila.split(";");
				cod=Integer.parseInt(s[0]);
				nombre=s[1];
				apellido=s[2];
				telef=s[3];
				dni=s[4];
				correo=s[5];
				direccion=s[6];
				//enviar los datos de las variable
				//al arraYlist
				clien.add(new ClaseCliente(cod, nombre, apellido, telef, dni, correo, direccion));
			}
				//fila=1010;YONS;70.0;1.77
				//fila 1020;Clementina;50.0;1.6
				//CERRANDO EL br
			br.close();
		}
		catch (Exception e) {

		}
	}
}
