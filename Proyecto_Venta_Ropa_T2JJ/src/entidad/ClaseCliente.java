package entidad;

public class ClaseCliente {
	private int codCliente;
	private String nombres, apellidos, telef, dni, correo, direccion;
	
	public ClaseCliente() {
		super();
	}

	public ClaseCliente(int codCliente, String nombres, String apellidos, String telef, String dni, String correo, String direccion) {
		super();
		this.codCliente = codCliente;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.telef = telef;
		this.dni = dni;
		this.correo = correo;
		this.direccion = direccion;
	}
	
	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public int getCodCliente() {
		return codCliente;
	}


	public void setCodCliente(int codCliente) {
		this.codCliente = codCliente;
	}


	public String getNombres() {
		return nombres;
	}


	public void setNombres(String nombres) {
		this.nombres = nombres;
	}


	public String getApellidos() {
		return apellidos;
	}


	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}


	public String getTelef() {
		return telef;
	}


	public void setTelef(String telef) {
		this.telef = telef;
	}


	public String getDni() {
		return dni;
	}


	public void setDni(String dni) {
		this.dni = dni;
	}
	
	
}
