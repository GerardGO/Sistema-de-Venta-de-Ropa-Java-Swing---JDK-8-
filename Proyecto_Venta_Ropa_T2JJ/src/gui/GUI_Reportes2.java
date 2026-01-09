package gui;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.metal.MetalPopupMenuSeparatorUI;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.DefaultComboBoxModel;
import arreglos.*;
import entidad.*;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class GUI_Reportes2 extends JDialog implements ActionListener {
	ArregloProducto ap = new ArregloProducto();
	ArregloVendedor av = new ArregloVendedor();
	ClaseProducto cp = new ClaseProducto();
	ArregloFactura af = new ArregloFactura();
	ArregloDetalleFactura adf = new ArregloDetalleFactura();
	/**
	 * 
	 */
	
	//DECLARACIÓN GLOBAL DEL COMBOBOXMODEL PARA QUE SE RELLENE CON DATOS DE UN ARRAY
	DefaultComboBoxModel<Object> comboBoxModelProducto = new DefaultComboBoxModel<>();
	DefaultComboBoxModel<Object> comboBoxModelVendedor = new DefaultComboBoxModel<>();
	DefaultComboBoxModel<Object> comboBoxModelVacio = new DefaultComboBoxModel<>();
	
	
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel;
	private JLabel lblCdigo;
	private JComboBox cboTipo;
	private JComboBox cboCodigo;
	private JButton btnReportar;
	private JTextArea txtS;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GUI_Reportes2 dialog = new GUI_Reportes2();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GUI_Reportes2() {
		setTitle("Reportes");
		setBounds(100, 100, 539, 550);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.LIGHT_GRAY);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblNewLabel = new JLabel("TIPO: ");
		lblNewLabel.setBounds(10, 11, 77, 14);
		contentPanel.add(lblNewLabel);
		
		lblCdigo = new JLabel("C\u00D3DIGO:");
		lblCdigo.setBounds(10, 47, 77, 14);
		contentPanel.add(lblCdigo);
		
		cboTipo = new JComboBox();
		cboTipo.setModel(new DefaultComboBoxModel(new String[] {"Reporte general por productos", "Reporte general por vendedores", "Reporte por vendedor", "Reporte por producto", "Reporte de precios"}));
		cboTipo.addActionListener(this);
		cboTipo.setBounds(97, 8, 221, 20);
		contentPanel.add(cboTipo);
		
		cboCodigo = new JComboBox();
		cboCodigo.setBounds(97, 44, 107, 20);
		contentPanel.add(cboCodigo);
		
		
		if (ap.tamanio() > 0) {
		    for (int i = 0; i < ap.tamanio(); i++) {
		        Object valor = ap.obtener(i).getCodProducto();
		        comboBoxModelProducto.addElement(valor);
		    }
		    	
			} else {
				mensaje("No se han encontrado códigos de Producto.");
			}
		
		
		if (av.tamanio() > 0) {
		    for (int i = 0; i < av.tamanio(); i++) {
		        Object valor = av.obtener(i).getCodVendedor();
		        comboBoxModelVendedor.addElement(valor);
		    }
		    
		} else {
		    // Mensaje de error o manejo según sea necesario
		}
		
		
		btnReportar = new JButton("Reportar");
		btnReportar.addActionListener(this);
		btnReportar.setBounds(406, 7, 89, 23);
		contentPanel.add(btnReportar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 83, 503, 417);
		contentPanel.add(scrollPane);
		
		txtS = new JTextArea();
		scrollPane.setViewportView(txtS);
		
		habilitarYdeshabilitar();
		
	}	
	
	
	
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == cboTipo) {
			do_cboTipo_actionPerformed(e);
		}
		if (e.getSource() == btnReportar) {
			do_btnReportar_actionPerformed(e);
		}
	}
	
	protected void do_btnReportar_actionPerformed(ActionEvent e) {
		switch(leerReporte()) {
		case 0:
			reporteProductos();
			cboCodigo.setEnabled(false);
			break;
		case 1:
			reporteVendedores();
			cboCodigo.setEnabled(false);
			break;
		case 2:
			obtenerReporteVendedor();
			cboCodigo.setEnabled(true);
			break;
		case 3:
			obtenerReporteProductos();
			cboCodigo.setEnabled(true);
			break;
		default:
			reportePrecios();
			cboCodigo.setEnabled(false);
		}
	}
	
	
	protected void do_cboTipo_actionPerformed(ActionEvent e) {
		int indice=leerReporte();
		
		if((indice==0)||(indice==1)||(indice==2)||(indice==3)||(indice==4)){
			txtS.setText("");
		}
		
		habilitarYdeshabilitar();
		rellenarCboCodigo();
	}
	
	
	//MÉTODOS PARA TODOS LOS REPORTES------------------------------------------------------------------------------------------
	public void reporteProductos() {
		txtS.setText("");
		for(int x=0; x<ap.tamanio();x++) {
			imprimir("Codigo de producto    : "+ap.obtener(x).getCodProducto());
			imprimir("Nombre de producto    : "+ap.obtener(x).getDescripcion());
			imprimir("Categoria de producto : "+ap.obtener(x).getCategoria());
			imprimir(" ");
			imprimir("Numero de ventas efectuadas : " + numeroVentasEfectuadas(ap.obtener(x).getCodProducto()));
			imprimir("Unidades vendidas en total : "+ unidadesVentasAcumuladas(ap.obtener(x).getCodProducto()));
			imprimir("Importe total acumulado : " + importeTotal(ap.obtener(x).getCodProducto()));
			imprimir("--------------------------------------------------------");
			imprimir("");
		}
			
	}
	
	public int numeroVentasEfectuadas(int codigo){
		int contador = 0;
		for (int i = 0; i < adf.tamanio(); i++) {
			if(codigo == adf.obtener(i).getCodProducto()) {
				contador ++;
			}
			
		}
		return contador;
	}

	public int unidadesVentasAcumuladas(int codigo) {
		int contador=0;
		for (int i = 0; i < adf.tamanio(); i++) {
			if(codigo == adf.obtener(i).getCodProducto()) {
				contador +=adf.obtener(i).getUnd();
			}
		}
		return contador;
	}
	
	public double importeTotal(int codigo) {
		double contador = 0;
		for (int i = 0; i < adf.tamanio(); i++) {
			if(codigo == adf.obtener(i).getCodProducto()) {
				contador += adf.obtener(i).getPrecio();
			}
		}
		return contador;
	}
	
	
	//MÉTODOS REPORTE GENERAL VENDEDORES-------------------------------------------------------------------------------------------
	public void reporteVendedores() {
		txtS.setText("");
		for(int x=0; x<av.tamanio();x++) {
			imprimir("Codigo de Vendedor    : "+av.obtener(x).getCodVendedor());
			imprimir("Nombre de Vendedor    : "+av.obtener(x).getNombres()+" "+av.obtener(x).getApellidos());
			imprimir("Categoria de vendedor : "+av.obtener(x).getCategoria());
			imprimir("  ");
			imprimir("Numero de ventas efectuadas : " + numeroVentasEfectuadasRV(av.obtener(x).getCodVendedor()));
			imprimir("Unidades vendidas en total : "+ unidadesVentasAcumuladasRV(av.obtener(x).getCodVendedor()));
			imprimir("Importe total acumulado : " + importeTotalRV(av.obtener(x).getCodVendedor()));
			imprimir("--------------------------------------------------------");
			imprimir("");
		}
	}
	
	public int numeroVentasEfectuadasRV(int codigo){
		int contador = 0;
		for (int i = 0; i < adf.tamanio(); i++) {
			if(codigo == adf.obtener(i).getCodVendedor()) {
				contador ++;
			}
			
		}
		return contador;
	}
	
	public int unidadesVentasAcumuladasRV(int codigo) {
		int contador=0;
		for (int i = 0; i < adf.tamanio(); i++) {
			if(codigo == adf.obtener(i).getCodVendedor()) {
				contador +=adf.obtener(i).getUnd();
			}
		}
		return contador;
	}
	
	public double importeTotalRV(int codigo) {
		double contador = 0;
		for (int i = 0; i < adf.tamanio(); i++) {
			if(codigo == adf.obtener(i).getCodVendedor()) {
				contador += adf.obtener(i).importe();
			}
		}
		return contador;
	}
	

	
	//REPORTE POR VENDEDOR--------------------------------------------------------------------------
	
	void obtenerReporteVendedor(){
		int codVen= Integer.parseInt(leerCboCodigo());

		ClaseFactura cdf = adf.buscarPorCodVendedor(codVen);
		//ClaseFactura cf = af.buscar(cdf.getCodFactura());
		txtS.setText("");
		if (cdf != null) {
			for(int x=0; x<adf.tamanio();x++) {
				//if((adf.obtener(x).getCodProducto()==codPro)&&(adf.obtener(x).getCodFactura()==cf.getCodFactura())){
				if((adf.obtener(x).getCodVendedor()==codVen)){
					imprimir("Codigo de Factura    : "+adf.obtener(x).getCodFactura());
					//imprimir("Código Vendedor    : "+cf.getCodVendedor());
					imprimir("Código Producto    : "+adf.obtener(x).getCodProducto());
					imprimir("Unidades vendidas : "+adf.obtener(x).getUnd());
					imprimir("Precio unitario : "+adf.obtener(x).getPrecio());
					imprimir("--------------------------------------------------------");
					imprimir("");
				}
			}
		}else {
			mensaje("Este vendedor no ha realizado ninguna venta");
		}
	}
	
	
	
	//REPORTE POR PRODUCTO------------------------------------------------------------------------------
	void obtenerReporteProductos(){
		int codPro= Integer.parseInt(leerCboCodigo());

		ClaseFactura cdf = adf.buscarPorCodProducto(codPro);
		//ClaseFactura cf = af.buscar(cdf.getCodFactura());
		txtS.setText("");
		if (cdf != null) {
			for(int x=0; x<adf.tamanio();x++) {
				//if((adf.obtener(x).getCodProducto()==codPro)&&(adf.obtener(x).getCodFactura()==cf.getCodFactura())){
				if((adf.obtener(x).getCodProducto()==codPro)){
					imprimir("Codigo de Factura    : "+adf.obtener(x).getCodFactura());
					//imprimir("Código Vendedor    : "+cf.getCodVendedor());
					imprimir("Código Vendedor    : "+adf.obtener(x).getCodVendedor());
					imprimir("Unidades vendidas : "+adf.obtener(x).getUnd());
					imprimir("Precio unitario : "+adf.obtener(x).getPrecio());
					imprimir("--------------------------------------------------------");
					imprimir("");
				}
			}
		}else {
			mensaje("Este producto no tiene ventas realizadas");
		}
	}
	
	/*
	public void reportePorVendedor() {
		txtS.setText("");
		for(int x=0; x<av.tamanio()-1;x++)
			if( av.obtener(x).getCodVendedor()  == af.obtener(x).getCodVendedor()) {
				imprimir("Codigo de Factura : "+af.obtener(x).getCodFactura());
				imprimir("Codigo de producto : "+af.obtener(x).getCodProducto());
				imprimir("Codigo de Vendedor : "+af.obtener(x).getCodVendedor());
				imprimir("Unidades Vendidas : "+af.obtener(x).getUnd());
				imprimir("Precio Unitario : "+af.obtener(x).importe());
			}
	}*/
	
	//FALTA REPORTE POR PRODUCTO------------

	private void reportePrecios() {
		txtS.setText("");
		imprimir("EL PRECIO PROMEDIO ES   : "+promedio());
		imprimir("EL PRECIO MAYOR ES      : "+precioMayor());
		imprimir("EL PRECIO MENOR ES      : "+precioMenor());
		
	}
	
	public double promedio() {
		double prom=0.0;
		for(int x=0;x<ap.tamanio();x++)
			prom+=ap.obtener(x).getPrecio();
		return prom/ap.tamanio();
	}
	
	public double precioMayor() {
		double mayor=0.0;
		for(int x=0;x<ap.tamanio();x++)
			if(ap.obtener(x).getPrecio()>mayor)
				mayor=ap.obtener(x).getPrecio();
		return mayor;
	}
	
	public double precioMenor() {
		double menor=precioMayor();
		for(int x=0;x<ap.tamanio();x++)
			if(ap.obtener(x).getPrecio()<menor)
				menor=ap.obtener(x).getPrecio();
		return menor;
	}
	
	//OTROS MÉTODOS---------------------------------------------------------------------------------------------
	void rellenarCboCodigo(){
		int indice=leerReporte();
		
		if((indice==0)||(indice==1)){
			cboCodigo.setModel(comboBoxModelVacio);
			
			
		}else if(indice==2){
			cboCodigo.setModel(comboBoxModelVendedor);


			
		}else if(indice==3){
			cboCodigo.setModel(comboBoxModelProducto);
			
			
		}else{
			cboCodigo.setModel(comboBoxModelVacio);
			
		}
		
	}
	
	void mensaje(String text){
		JOptionPane.showMessageDialog(null, text, "AVISO", JOptionPane.INFORMATION_MESSAGE);
	}
	
	void imprimir(String s) {
		txtS.append(s+"\n");
	}
	
	void habilitarYdeshabilitar(){
		switch(leerReporte()) {
		case 0:cboCodigo.setEnabled(false);;break;
		case 1:cboCodigo.setEnabled(false);;break;
		case 2:cboCodigo.setEnabled(true);break;
		case 3:cboCodigo.setEnabled(true);break;
		default:cboCodigo.setEnabled(false);
		}
	}
	
	int leerReporte() {
		return cboTipo.getSelectedIndex();
	}

	
	String leerCboCodigo(){
		return cboCodigo.getSelectedItem().toString().trim();
	}
	
}
