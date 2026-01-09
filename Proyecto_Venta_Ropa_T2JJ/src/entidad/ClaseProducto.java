package entidad;

public class ClaseProducto {
	private int codProducto, stockMin, stockMax, stockActual;
	private String descripcion, categoria;
	private double precio;

	public ClaseProducto() {
		super();
	}

	
	public ClaseProducto(int codProducto, int stockMin, int stockMax, int stockActual, String descripcion,
			String categoria, double precio) {
		super();
		this.codProducto = codProducto;
		this.stockMin = stockMin;
		this.stockMax = stockMax;
		this.stockActual = stockActual;
		this.descripcion = descripcion;
		this.categoria = categoria;
		this.precio = precio;
	}
	
	
	public int getStockMin() {
		return stockMin;
	}


	public void setStockMin(int stockMin) {
		this.stockMin = stockMin;
	}


	public int getStockMax() {
		return stockMax;
	}


	public void setStockMax(int stockMax) {
		this.stockMax = stockMax;
	}


	public int getStockActual() {
		return stockActual;
	}


	public void setStockActual(int stockActual) {
		this.stockActual = stockActual;
	}


	public String getCategoria() {
		return categoria;
	}


	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}


	public int getCodProducto() {
		return codProducto;
	}

	
	public void setCodProducto(int codProducto) {
		this.codProducto = codProducto;
	}


	public String getDescripcion() {
		return descripcion;
	}


	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	public double getPrecio() {
		return precio;
	}


	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
}
