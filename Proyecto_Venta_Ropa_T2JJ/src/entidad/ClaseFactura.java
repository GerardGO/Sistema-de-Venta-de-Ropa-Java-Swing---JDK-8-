package entidad;

public class ClaseFactura {
	private int codFactura, codCliente, codProducto, codVendedor, und;
	private String fecha, desProducto;
	private double precio, subTotal, igv, total;
	
	//VARIABLES PRIVADAS
	/*private static double sumImportes;
	private static double sumIGV;
	private static double sumTotalPago;
	
	//CONSTANTES PÚBLICAS
	public static final double igv;
	
	//STATIC
	static{
		igv=0.18;
		sumImportes=0.0;
		sumIGV=0.0;
		sumTotalPago=0.0;
	}*/
	
	//CONSTRUCTORES--------------------
	public ClaseFactura() {
		super();
	}
	 
	//FACTURA CONSTRUCTOR
	public ClaseFactura(int codFactura, int codCliente, int codVendedor, String fecha, double subtotal, double igv, double total) {
		super();
		this.codFactura = codFactura;
		this.codCliente = codCliente;
		this.codVendedor = codVendedor;
		this.fecha = fecha;
		this.subTotal = subtotal;
		this.igv = igv;
		this.total = total;
		
		//subtotal()
		//igv()
		//totalPago()
	}

	//DETALLE DE FACTURA CONSTRUCTOR
	/*public ClaseFactura(int codFactura, int codProducto, int und, String desProducto, double precio) {
		super();
		this.codFactura = codFactura;
		this.codProducto = codProducto;
		this.und = und;
		this.desProducto = desProducto;
		this.precio = precio;
		
		//ACUMULADORES
		sumImportes+=importe();
		sumIGV+=IGV();
		sumTotalPago+=totalPago();
	}*/
	public ClaseFactura(int codFactura, int codProducto, int codVendedor, int und, String desProducto, double precio) {
		super();
		this.codFactura = codFactura;
		this.codProducto = codProducto;
		this.codVendedor = codVendedor;
		this.und = und;
		this.desProducto = desProducto;
		this.precio = precio;
		
		//ACUMULADORES
		/*sumImportes+=importe();
		sumIGV+=IGV();
		sumTotalPago+=totalPago();*/
	}
	
	

	//GETTERES AND SETTERS
	/*public static double getSumIGV() {
		return sumIGV;
	}

	public static void setSumIGV(double sumIGV) {
		ClaseFactura.sumIGV = sumIGV;
	}

	public static double getSumTotalPago() {
		return sumTotalPago;
	}

	public static void setSumTotalPago(double sumTotalPago) {
		ClaseFactura.sumTotalPago = sumTotalPago;
	}*/
	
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

	
	/*public static double getSumImportes() {
		return sumImportes;
	}

	
	public static void setSumImportes(double sumImportes) {
		ClaseFactura.sumImportes = sumImportes;
	}*/
	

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

	//MÉTODOS DE OPERACIONES
	public double importe() {
			return precio*und;
	}
	/*
	public double subTotal(){
		double importe=0;
		return importe+=importe();
	}
	
	public double IGV(){
		return subTotal()*igv;
	}

	public double totalPago(){
		return subTotal()+IGV();
	}*/
}
