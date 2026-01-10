package entidad;

public class ClaseFactura {
	private int codFactura, codCliente, codProducto, codVendedor, und;
	private String fecha, desProducto;
	private double precio, subTotal, igv, total;

	// CONSTRUCTORES--------------------
	public ClaseFactura() {
		super();
	}

	// FACTURA CONSTRUCTOR
	public ClaseFactura(int codFactura, int codCliente, int codVendedor, String fecha, double subtotal, double igv,
			double total) {
		super();
		this.codFactura = codFactura;
		this.codCliente = codCliente;
		this.codVendedor = codVendedor;
		this.fecha = fecha;
		this.subTotal = subtotal;
		this.igv = igv;
		this.total = total;

		// subtotal()
		// igv()
		// totalPago()
	}

	public ClaseFactura(int codFactura, int codProducto, int codVendedor, int und, String desProducto, double precio) {
		super();
		this.codFactura = codFactura;
		this.codProducto = codProducto;
		this.codVendedor = codVendedor;
		this.und = und;
		this.desProducto = desProducto;
		this.precio = precio;

	}

	// GETTERES AND SETTERS

	public double getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(double subTotal) {
		this.subTotal = subTotal;
	}

	public double getIgv() {
		return igv;
	}

	public void setIgv(double igv) {
		this.igv = igv;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public String getDesProducto() {
		return desProducto;
	}

	public void setDesProducto(String desProducto) {
		this.desProducto = desProducto;
	}

	public int getCodFactura() {
		return codFactura;
	}

	public void setCodFactura(int codFactura) {
		this.codFactura = codFactura;
	}

	public int getCodCliente() {
		return codCliente;
	}

	public void setCodCliente(int codCliente) {
		this.codCliente = codCliente;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public int getCodProducto() {
		return codProducto;
	}

	public void setCodProducto(int codProducto) {
		this.codProducto = codProducto;
	}

	public int getCodVendedor() {
		return codVendedor;
	}

	public void setCodVendedor(int codVendedor) {
		this.codVendedor = codVendedor;
	}

	public int getUnd() {
		return und;
	}

	public void setUnd(int und) {
		this.und = und;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	// METODOS DE OPERACIONES
	public double importe() {
		return precio * und;
	}
}
