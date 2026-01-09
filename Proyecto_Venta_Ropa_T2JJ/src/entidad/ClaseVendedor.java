package entidad;

public class ClaseVendedor {
	//ATRIBUTOS PRIVADOS
	private int codVendedor,categoria;
	private String nombres, apellidos, telef, dni;
	
	//CONSTRUCTOR
	public ClaseVendedor(int codVendedor,int categoria, String nombres, String apellidos, String telef, String dni) {
		this.codVendedor = codVendedor;
		this.categoria = categoria;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.telef = telef;
		this.dni = dni;
	}
	
	//SETTERS AND GETTERS
	public int getCodVendedor() {
		return codVendedor;
	}
	public void setCodVendedor(int codVendedor) {
		this.codVendedor = codVendedor;
	}
	public int getCategoria() {
		return categoria;
	}
	public void setCategoria(int categoria) {
		this.categoria = categoria;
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

