package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

//IMPORTANDO FECHA
import java.util.Date;
import java.text.SimpleDateFormat;

//IMPORTANDO CLASE VENDEDOR Y ARREGLO VENDEDOR
import entidad.ClaseCliente;
import arreglos.ArregloCliente;

import entidad.ClaseVendedor;
import arreglos.ArregloVendedor;

import entidad.ClaseProducto;
import arreglos.ArregloProducto;

import entidad.ClaseFactura;
import arreglos.ArregloFactura;
import arreglos.ArregloDetalleFactura;


import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;

//IMPORTAR EL DEFAULT TABLE MODEL
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import java.awt.event.MouseListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.Color;

public class GUI_Ventas extends JDialog implements MouseListener, ActionListener, KeyListener {
	
	//DECLARACIÓN GLOBAL DEL COMBOBOXMODEL PARA QUE SE RELLENE CON DATOS DE UN ARRAY
	DefaultComboBoxModel<Object> comboBoxModelCliente = new DefaultComboBoxModel<>();
	DefaultComboBoxModel<Object> comboBoxModelProducto = new DefaultComboBoxModel<>();
	DefaultComboBoxModel<Object> comboBoxModelVendedor = new DefaultComboBoxModel<>();
	
	//DECLARACIÓN GLOBAL DEL ARREGLO VENDEDOR
	ArregloCliente ac = new ArregloCliente();
	ArregloVendedor av = new ArregloVendedor();
	ArregloProducto ap = new ArregloProducto();
	ArregloFactura af = new ArregloFactura();
	ArregloDetalleFactura adf = new ArregloDetalleFactura();
	
	//DECLARACIÓN GLOBAL DE FECHA
	Date fecha = new Date();
	//DECLARACIÓN GLOBAL DE DÍA Y HORA
    SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
	
	private final JPanel contentPanel = new JPanel();
	private JLabel lblCodCliente;
	private JTable tableVendedor;
	private JScrollPane scrollPane;
	
	//DEFAULT TABLE MODEL
	private DefaultTableModel modelo;
	
	private JTextField txtCodFactura;
	private JLabel lblCodVendedor;
	private JLabel lblCdigoProducto;
	private JLabel lblUnidades;
	private JButton btnEliminar;
	private JButton btnVender;
	private JTextField txtTotal;
	private JLabel lblTotal;
	private JLabel lblIgv;
	private JTextField txtIGV;
	private JLabel lblSubtotal;
	private JTextField txtSubTotal;
	private JLabel lblCodVendedor_1;
	private JTextField txtCodCliente;
	private JLabel lblCdigoProducto_2;
	private JTextField txtCodProducto;
	private JLabel lblCdigoProducto_1;
	private JTextField txtCodVendedor;
	private JComboBox cboCliente;
	private JComboBox cboProducto;
	private JComboBox cboVendedor;
	private JLabel lblPrecioProducto;
	private JTextField txtPrecioProducto;
	private JLabel lblUnidades_1;
	private JTextField txtUnidades;
	private JLabel lblUnidades_2;
	private JTextField txtFecha;
	private JButton btnAdicionar;
	private JButton btnAutogenerarCdigo;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GUI_Ventas dialog = new GUI_Ventas();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GUI_Ventas() {
		setTitle("Mantenimiento Vendedores");
		setBounds(100, 100, 955, 820);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.LIGHT_GRAY);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblCodCliente = new JLabel("Código Factura:");
		lblCodCliente.setBounds(10, 11, 112, 14);
		contentPanel.add(lblCodCliente);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 275, 914, 402);
		contentPanel.add(scrollPane);
		
		txtCodFactura = new JTextField();
		txtCodFactura.setColumns(10);
		txtCodFactura.setBounds(132, 8, 198, 20);
		contentPanel.add(txtCodFactura);
		
		lblCodVendedor = new JLabel("Nombre Cliente:");
		lblCodVendedor.setBounds(10, 48, 112, 14);
		contentPanel.add(lblCodVendedor);
		
		lblCdigoProducto = new JLabel("Nombre Producto:");
		lblCdigoProducto.setBounds(10, 203, 112, 14);
		contentPanel.add(lblCdigoProducto);
		
		lblUnidades = new JLabel("Nombre Vendedor:");
		lblUnidades.setBounds(10, 126, 112, 14);
		contentPanel.add(lblUnidades);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(642, 51, 112, 23);
		contentPanel.add(btnEliminar);
		
		btnVender = new JButton("Vender");
		btnVender.addActionListener(this);
		btnVender.setBounds(786, 51, 138, 23);
		contentPanel.add(btnVender);
		
		txtTotal = new JTextField();
		txtTotal.setColumns(10);
		txtTotal.setBounds(799, 750, 119, 20);
		contentPanel.add(txtTotal);
		
		lblTotal = new JLabel("TOTAL:");
		lblTotal.setBounds(718, 753, 71, 14);
		contentPanel.add(lblTotal);
		
		lblIgv = new JLabel("IGV:");
		lblIgv.setBounds(718, 722, 71, 14);
		contentPanel.add(lblIgv);
		
		txtIGV = new JTextField();
		txtIGV.setColumns(10);
		txtIGV.setBounds(799, 719, 119, 20);
		contentPanel.add(txtIGV);
		
		lblSubtotal = new JLabel("SUBTOTAL:");
		lblSubtotal.setBounds(718, 691, 71, 14);
		contentPanel.add(lblSubtotal);
		
		txtSubTotal = new JTextField();
		txtSubTotal.setColumns(10);
		txtSubTotal.setBounds(799, 688, 119, 20);
		contentPanel.add(txtSubTotal);
		
		lblCodVendedor_1 = new JLabel("Código Cliente:");
		lblCodVendedor_1.setBounds(10, 87, 112, 14);
		contentPanel.add(lblCodVendedor_1);
		
		txtCodCliente = new JTextField();
		txtCodCliente.setColumns(10);
		txtCodCliente.setBounds(132, 84, 198, 20);
		contentPanel.add(txtCodCliente);
		
		lblCdigoProducto_2 = new JLabel("Código Producto:");
		lblCdigoProducto_2.setBounds(10, 241, 112, 14);
		contentPanel.add(lblCdigoProducto_2);
		
		txtCodProducto = new JTextField();
		txtCodProducto.setColumns(10);
		txtCodProducto.setBounds(132, 238, 198, 20);
		contentPanel.add(txtCodProducto);
		
		lblCdigoProducto_1 = new JLabel("Código Vendedor:");
		lblCdigoProducto_1.setBounds(10, 163, 112, 14);
		contentPanel.add(lblCdigoProducto_1);
		
		txtCodVendedor = new JTextField();
		txtCodVendedor.setColumns(10);
		txtCodVendedor.setBounds(132, 160, 198, 20);
		contentPanel.add(txtCodVendedor);
		
		cboProducto = new JComboBox();
		cboProducto.addActionListener(this);
		cboProducto.setBounds(132, 200, 198, 20);
		contentPanel.add(cboProducto);
		if (ap.tamanio() > 0) {
		    for (int i = 0; i < ap.tamanio(); i++) {
		        //Object valor = ap.obtener(i).getCodProducto();
		        Object valor = ap.obtener(i).getDescripcion();
		        comboBoxModelProducto.addElement(valor);
		    }
		    cboProducto.setModel(comboBoxModelProducto);
		} else {
		    // Mensaje de error o manejo según sea necesario
		}
		
		
		cboVendedor = new JComboBox();
		cboVendedor.addActionListener(this);
		cboVendedor.setBounds(132, 123, 198, 20);
		contentPanel.add(cboVendedor);
		if (av.tamanio() > 0) {
		    for (int i = 0; i < av.tamanio(); i++) {
		        //Object valor = av.obtener(i).getCodVendedor();
		        Object valor = av.obtener(i).getNombres()+" "+av.obtener(i).getApellidos();
		        comboBoxModelVendedor.addElement(valor);
		    }
		    cboVendedor.setModel(comboBoxModelVendedor);
		} else {
		    // Mensaje de error o manejo según sea necesario
		}
		
		
		lblPrecioProducto = new JLabel("Precio Producto:");
		lblPrecioProducto.setBounds(358, 241, 112, 14);
		contentPanel.add(lblPrecioProducto);
		
		txtPrecioProducto = new JTextField();
		txtPrecioProducto.addKeyListener(this);
		txtPrecioProducto.setColumns(10);
		txtPrecioProducto.setBounds(474, 238, 136, 20);
		contentPanel.add(txtPrecioProducto);
		
		lblUnidades_1 = new JLabel("Unidades:");
		lblUnidades_1.setBounds(358, 203, 112, 14);
		contentPanel.add(lblUnidades_1);
		
		txtUnidades = new JTextField();
		txtUnidades.addKeyListener(this);
		txtUnidades.setColumns(10);
		txtUnidades.setBounds(474, 200, 136, 20);
		contentPanel.add(txtUnidades);
		
		lblUnidades_2 = new JLabel("Fecha:");
		lblUnidades_2.setBounds(358, 11, 112, 14);
		contentPanel.add(lblUnidades_2);
		
		txtFecha = new JTextField();
		txtFecha.setColumns(10);
		txtFecha.setBounds(474, 8, 136, 20);
		contentPanel.add(txtFecha);
		
		cboCliente = new JComboBox();
		cboCliente.addActionListener(this);
		cboCliente.setBounds(132, 45, 198, 20);
		contentPanel.add(cboCliente);
		if (ac.tamanio() > 0) {
		    for (int i = 0; i < ac.tamanio(); i++) {
		        //Object valor = ac.obtener(i).getCodCliente();
		        Object valor = ac.obtener(i).getNombres()+" "+ac.obtener(i).getApellidos();
		        comboBoxModelCliente.addElement(valor);
		    }
		    cboCliente.setModel(comboBoxModelCliente);
		} else {
		    // Mensaje de error o manejo según sea necesario
		}

		
		tableVendedor = new JTable();
		tableVendedor.addMouseListener(this);
		tableVendedor.setFillsViewportHeight(true);
		scrollPane.setViewportView(tableVendedor);
		
		//DEFAULT TABLE MODEL
		modelo = new DefaultTableModel();
		modelo.addColumn("COD. FACTURA");
		modelo.addColumn("COD. PRODUCTO");
		modelo.addColumn("DESCRIPCIÓN");
		modelo.addColumn("UNIDADES");
		modelo.addColumn("PRECIO");
		modelo.addColumn("IMPORTE");
		tableVendedor.setModel(modelo);
		
		btnAdicionar = new JButton("Adicionar");
		btnAdicionar.addActionListener(this);
		btnAdicionar.setBounds(642, 7, 112, 23);
		contentPanel.add(btnAdicionar);
		
		btnAutogenerarCdigo = new JButton("Generar código");
		btnAutogenerarCdigo.addActionListener(this);
		btnAutogenerarCdigo.setBounds(786, 7, 138, 23);
		contentPanel.add(btnAutogenerarCdigo);
		
		//ANCHO DE COLUMNAS EN TABLA
		TableColumnModel tcm = tableVendedor.getColumnModel();
		tcm.getColumn(0).setPreferredWidth(anchoColumna(10)); //codFac
		tcm.getColumn(1).setPreferredWidth(anchoColumna(10)); //codPro
		tcm.getColumn(2).setPreferredWidth(anchoColumna(30)); //descrip
		tcm.getColumn(3).setPreferredWidth(anchoColumna(10)); //units
		tcm.getColumn(4).setPreferredWidth(anchoColumna(10)); //precio
		tcm.getColumn(5).setPreferredWidth(anchoColumna(10)); //impVenta
				
		//MÉTODO ACTIVO DESDE EL PRINCIPIO
		//listar();
		camposNoEditables();
		
		
	}
	
	public void keyPressed(KeyEvent e) {
	}
	public void keyReleased(KeyEvent e) {
	}
	public void keyTyped(KeyEvent e) {
		if (e.getSource() == txtPrecioProducto) {
			keyTypedTxtPrecioProducto(e);
		}
		if (e.getSource() == txtUnidades) {
			keyTypedTxtUnidades(e);
		}
	}
	
	protected void keyTypedTxtUnidades(KeyEvent e) {
		validarTxtSinDecimales(e);
	}
	
	protected void keyTypedTxtPrecioProducto(KeyEvent e) {
		validarTxtDosDecimales(e);
	}
	
	public void mouseClicked(MouseEvent arg0) {
		if (arg0.getSource() == tableVendedor) {
			mouseClickedTable(arg0);
		}
	}
	public void mouseEntered(MouseEvent arg0) {
	}
	public void mouseExited(MouseEvent arg0) {
	}
	public void mousePressed(MouseEvent arg0) {
	}
	public void mouseReleased(MouseEvent arg0) {
	}
	protected void mouseClickedTable(MouseEvent arg0) {
			try {
				obtenerTextoFila();
			} catch (Exception e) {
				mensaje("No hay filas por seleccionar.");
			}
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnVender) {
			actionPerformedBtnVender(arg0);
		}
		if (arg0.getSource() == btnEliminar) {
			actionPerformedBtnEliminar(arg0);
		}
		if (arg0.getSource() == btnAutogenerarCdigo) {
			actionPerformedBtnAutogenerarCdigo(arg0);
		}
		if (arg0.getSource() == btnAdicionar) {
			actionPerformedBtnAdicionar(arg0);
		}
		if (arg0.getSource() == cboVendedor) {
			actionPerformedCboVendedor(arg0);
		}
		if (arg0.getSource() == cboProducto) {
			actionPerformedCboProducto(arg0);
		}
		if (arg0.getSource() == cboCliente) {
			actionPerformedCboCliente(arg0);
		}
	}
	
	protected void actionPerformedBtnAdicionar(ActionEvent arg0) {
		ingresarDatos_A_Tabla();
		generarFecha();
	}
	
	protected void actionPerformedBtnEliminar(ActionEvent arg0) {
		eliminarFila();
	}
	
	protected void actionPerformedBtnVender(ActionEvent arg0) {
		vender();
	}
	
	protected void actionPerformedBtnAutogenerarCdigo(ActionEvent arg0) {
		int codigo=4000;
		
		if(af.tamanio()==0){
			txtCodFactura.setText(""+codigo);
			btnAutogenerarCdigo.setEnabled(false);
			txtUnidades.requestFocus();
		}
		else if(af.obtener(af.tamanio()-1).getCodFactura()>=4000){
			codigo=af.obtener(af.tamanio()-1).getCodFactura();
			codigo++;
			txtCodFactura.setText(""+codigo);
			btnAutogenerarCdigo.setEnabled(false);
			txtUnidades.requestFocus();
		}else{
			txtCodFactura.setText(""+codigo);
			btnAutogenerarCdigo.setEnabled(false);
			txtUnidades.requestFocus();
		}
		
		camposSiEditables();
		generarFecha();
	}
	
	protected void actionPerformedCboCliente(ActionEvent arg0) {
		generarCodCliente();
	}
	
	protected void actionPerformedCboProducto(ActionEvent arg0) {
		generarCodProducto();
	}
	
	protected void actionPerformedCboVendedor(ActionEvent arg0) {
		generarCodVendedor();
	}
	
	
	//MÉTODOS--------------------------------------------------------------------------------
	//MÉTODOS--------------------------------------------------------------------------------
	//MÉTODOS--------------------------------------------------------------------------------
	
	void camposNoEditables(){
		txtCodFactura.setEditable(false);
		txtCodCliente.setEditable(false);
		txtCodVendedor.setEditable(false);
		txtCodProducto.setEditable(false);
		cboCliente.setEnabled(false);
		cboVendedor.setEnabled(false);
		cboProducto.setEnabled(false);
		txtFecha.setEditable(false);
		txtUnidades.setEditable(false);
		txtPrecioProducto.setEditable(false);
		txtSubTotal.setEditable(false);
		txtIGV.setEditable(false);
		txtTotal.setEditable(false);
		btnAdicionar.setEnabled(false);
		btnEliminar.setEnabled(false);
		btnVender.setEnabled(false);
		//btnAutogenerarCdigo.setEnabled(false);
	}
	
	void camposSiEditables(){
		cboCliente.setEnabled(true);
		cboVendedor.setEnabled(true);
		cboProducto.setEnabled(true);
		txtUnidades.setEditable(true);
		btnAdicionar.setEnabled(true);
		btnEliminar.setEnabled(true);
		btnVender.setEnabled(true);
	}
	
	
	
	
	void obtenerTextoFila(){
		String tblCodFac =  modelo.getValueAt(tableVendedor.getSelectedRow(), 0).toString();
		
		txtCodFactura.setText(tblCodFac);
	}
	
	void generarFecha(){
		//FORMATEAR FECHA
        String fechaFormateada = formato.format(fecha);
		txtFecha.setText(""+fechaFormateada);
	}
	
	void generarCodCliente(){
		String codCli=leerCboCliente();
		ClaseCliente cc = ac.buscarPorNombre(codCli);
		if (cc != null) {
			txtCodCliente.setText(""+cc.getCodCliente());
			txtUnidades.requestFocus();
		}
		else {
			mensaje("El CÓDIGO no existe.");
			txtUnidades.requestFocus();
		}
	}
	
	void generarCodVendedor(){
		String codVen=leerCboVendedor();
		ClaseVendedor cv = av.buscarPorNombre(codVen);
		if (cv != null) {
			txtCodVendedor.setText(""+cv.getCodVendedor());
			txtUnidades.requestFocus();
		}
		else {
			mensaje("El CÓDIGO no existe.");
			txtUnidades.requestFocus();
		}
	}
	
	void generarCodProducto(){
		String codPro=leerCboProducto();
		ClaseProducto cp = ap.buscarPorDescrip(codPro);
		if (cp != null) {
			txtCodProducto.setText(""+cp.getCodProducto());
			txtPrecioProducto.setText(""+cp.getPrecio());
			txtUnidades.requestFocus();
		}
		else {
			mensaje("El CÓDIGO no existe.");
			txtUnidades.requestFocus();
		}
	}
	
	void ingresarDatos_A_Tabla(){
		int stockActual = 0;
		int stockMin = 0;
		if(txtCodFactura.getText().equals("") || txtCodCliente.getText().equals("") || txtCodVendedor.getText().equals("") ||
					txtCodProducto.getText().equals("") ||leerFecha().equals("") || txtUnidades.getText().equals("") ||
					txtPrecioProducto.getText().equals("")){
				mensaje("Hay espacios en blanco.");
			}else{
				String desPro=leerCboProducto();
				ClaseProducto cp = ap.buscarPorDescrip(desPro);
				if (cp != null) {
					stockActual=cp.getStockActual();
					stockMin=cp.getStockMin();
					if((stockActual-leerUnidades())>=stockMin){
						int codFac= leerCodFactura();
						int codPro= leerCodProducto();
						if ((adf.buscarPorCodProducto(codPro)==null)||(af.buscar(codFac)==null)) {
							//int codFac= leerCodFactura();
							//int codCli = leerCodCliente();
							int codVen = leerCodVendedor();
							//int codPro = leerCodProducto();
							int und = leerUnidades();
							double precio = leerPrecioProducto();
							//String fecha = leerFecha();
							//ClaseFactura clasF = new ClaseFactura(codFac, codCli, codVen, fecha);
							//af.adicionar(clasF);
							
							/*anitugo
							ClaseFactura clasDF = new ClaseFactura(codFac, codPro, und, desPro, precio);*/
							
							//nuevo
							ClaseFactura clasDF = new ClaseFactura(codFac, codPro, codVen, und, desPro, precio);
			
							
							adf.adicionar(clasDF);
							//adf.GrabarDetalleFactura();
							listarDetFac();
							
							/*txtSubTotal.setText(""+clasDF.subTotal());
							txtIGV.setText(""+clasDF.IGV());
							txtTotal.setText(""+clasDF.totalPago());*/
							
							
							//txtSubTotal.setText("");
							//txtIGV.setText("");
							//txtTotal.setText("");
							
							Sumar();
							mensaje("Datos ingresados correctamente.");
							//btnAutogenerarCdigo.setEnabled(true); ACTIVAR DSPS D VENDER
						}
						else
							mensaje("Este código compuesto ya existe.");
						//limpieza();
					}else{
						mensaje("El stock actual es de "+stockActual+" unidades."+"\n"+
								"El stock mínimo("+stockMin+") ha sido sobrepasado."+"\n");
					}
				}
			}
	}
	
	void Sumar(){
		double total = 0;
		for (int i = 0; i < tableVendedor.getRowCount(); i++) {
			total += Double.parseDouble(tableVendedor.getValueAt(i, 5).toString());
		}
		double iv = total * 0.18;
		txtSubTotal.setText(""+total);
		txtIGV.setText(""+iv);
		txtTotal.setText(""+(total+iv));
	}
	
	void eliminarFila(){
        int mensaje;
		mensaje=JOptionPane.showConfirmDialog
				(null, "¿Eliminar fila?","VENDEDORES",
						 JOptionPane.YES_NO_OPTION,
						 JOptionPane.QUESTION_MESSAGE);
		//VALIDAR MENSAJE
		String tblCodPro =  modelo.getValueAt(tableVendedor.getSelectedRow(), 1).toString();
		int codPro= Integer.parseInt(tblCodPro);
		
		ClaseFactura cf=adf.buscarPorCodProducto(codPro);
		if(cf!=null) {
			if(mensaje==JOptionPane.YES_OPTION) {
				adf.eliminar(cf);
				mensaje("Registro eliminado");
				listarDetFac();
				
				Sumar();
				/*
				txtSubTotal.setText(""+(ClaseFactura.getSumImportes()-cf.importe()));
				txtIGV.setText(""+(ClaseFactura.getSumIGV()-cf.IGV()));
				txtTotal.setText(""+(ClaseFactura.getSumTotalPago()-cf.totalPago()));*/
				
				
				//adf.GrabarPersonas();
				//limpieza();
			}
		}
		else
			mensaje("No existe codigo a eliminar");
	}
	
	
	void vender(){
		int codFac = leerCodFactura();
		ClaseFactura cf = adf.buscar(codFac);
		if (cf != null) {
			int codCli = leerCodCliente();
			int codVen = leerCodVendedor();
			String fecha = leerFecha();
			double subTotal = leerSubTotal();
			double igv = leerIGV();
			double pagoTotal = leerTotal();
			
			
			//ClaseFactura clasF = new ClaseFactura(codFac, codCli, codVen, fecha);

			//nuevo
			ClaseFactura clasF = new ClaseFactura(codFac, codCli, codVen, fecha, subTotal, igv, pagoTotal);
			
			af.adicionar(clasF);
			//listar();
			af.GrabarPersonasFactura();
			adf.GrabarDetalleFactura();
			
			
			/*
			ClaseFactura.setSumImportes(subTotal);
			ClaseFactura.setSumIGV(igv);
			ClaseFactura.setSumTotalPago(pagoTotal);*/
			
			
			mensaje("¡Venta realizada!");
		}
		else
			mensaje("El código no existe");
		limpieza();
		txtSubTotal.setText("");
		txtIGV.setText("");
		txtTotal.setText("");
		camposNoEditables();
		btnAutogenerarCdigo.setEnabled(true);
	}
	
	/*
	void consultar(){
		int codigo = leerBuscar();
		ClaseProducto cp = ap.buscar(codigo);
		if (cp != null) {
			txtCodigo.setText(""+cp.getCodProducto());
			txtDescripcion.setText(cp.getDescripcion());
			txtPrecio.setText(""+cp.getPrecio());
			txtBuscar.requestFocus();
		}
		else {
			mensaje("El CÓDIGO no existe.");
			limpieza();
			txtBuscar.requestFocus();
		}
	}
	
	void eliminar(){
		int mensaje;
		mensaje=JOptionPane.showConfirmDialog
				(null, "¿Eliminar fila?","VENDEDORES",
						 JOptionPane.YES_NO_OPTION,
						 JOptionPane.QUESTION_MESSAGE);
		//VALIDAR MENSAJE
		ClaseProducto cv=ap.buscar(leerCodigo());
		if(cv!=null) {
			if(mensaje==JOptionPane.YES_OPTION) {
				ap.eliminar(cv);
				mensaje("Registro eliminado");
				listar();
				ap.GrabarPersonas();
				limpieza();
			}
		}
		else
			mensaje("No existe codigo a eliminar");
	}
	
	*/
	//---------------------------------------------------------------------------------------------------------------------------------------------
	//MÉTODOS VOID - SIN PARÁMETROS
	void limpieza() {
		txtCodFactura.setText("");
		
		
		txtCodCliente.setText("");
		txtCodVendedor.setText("");
		txtCodProducto.setText("");
		
		txtFecha.setText("");
		txtUnidades.setText("");
		txtPrecioProducto.setText("");
		
		cboCliente.setSelectedIndex(0);
		cboVendedor.setSelectedIndex(0);
		cboProducto.setSelectedIndex(0);
		
		txtUnidades.requestFocus();
		modelo.setRowCount(0);
		
		
		
		/*txtSubTotal.setEditable(false);
		txtIGV.setEditable(false);
		txtTotal.setEditable(false);*/
	}
	
	
	
	//MÉTODO LISTAR DESDE UN ARCHIVO DE TXT
	private int lineasDetalleFactura() {
		try {
			//Declarar un objeto br
			BufferedReader br;
			//declarar variables para recuperar los datos
			int cont=0;
			String fila;

			//Crear el br
			br=new BufferedReader(new FileReader("DetalleFactura.txt"));
			                       //abre el archivo en modo de lectura
			//hacer el recorrido
			while((fila=br.readLine())!=null) {
				cont++;
				//enviar los datos de las variable
			}
				//fila=1010;YONS;70.0;1.77
				//fila 1020;Clementina;50.0;1.6
				//CERRANDO EL br
			br.close();
			return cont;
		}
		catch (Exception e) {

		}
		return -1;
	}
	
	
   	void listarDetFac() {
		modelo.setRowCount(0);
		for (int i=lineasDetalleFactura(); i<adf.tamanio(); i++) {
			Object[] fila = { adf.obtener(i).getCodFactura(),
								adf.obtener(i).getCodProducto(),
								adf.obtener(i).getDesProducto(),
								adf.obtener(i).getUnd(),
								adf.obtener(i).getPrecio(),
								adf.obtener(i).importe()};
			modelo.addRow(fila);
		}
	}
   	
	//MÉTODOS VOID - CON PARÁMETROS
   	void mensaje(String text){
		JOptionPane.showMessageDialog(null, text, "AVISO", JOptionPane.INFORMATION_MESSAGE);
	}
	
	//MÉTODOS DE RETORNO - SIN PARÁMETROS
   	int leerCodFactura(){
   		return Integer.parseInt(txtCodFactura.getText().trim());
   	}
   	
   	String leerCboCliente(){
   		return cboCliente.getSelectedItem().toString().trim();
   	}
   	
   	int leerCodCliente(){
   		return Integer.parseInt(txtCodCliente.getText().trim());
   	}
   	
   	String leerCboVendedor(){
   		return cboVendedor.getSelectedItem().toString().trim();
   	}
   	
   	int leerCodVendedor(){
   		return Integer.parseInt(txtCodVendedor.getText().trim());
   	}
   	
   	String leerCboProducto(){
   		return cboProducto.getSelectedItem().toString().trim();
   	}
   	
   	int leerCodProducto(){
   		return Integer.parseInt(txtCodProducto.getText().trim());
   	}
   	
   	int leerUnidades(){
   		return Integer.parseInt(txtUnidades.getText().trim());
   	}
   	
   	double leerPrecioProducto(){
   		return Double.parseDouble(txtPrecioProducto.getText().trim());
   	}
   	
   	String leerFecha(){
   		return txtFecha.getText().trim();
   	}
   	
   	double leerSubTotal(){
   		return Double.parseDouble(txtSubTotal.getText().trim());
   	}
   	
   	double leerIGV(){
   		return Double.parseDouble(txtIGV.getText().trim());
   	}
   	
   	double leerTotal(){
   		return Double.parseDouble(txtTotal.getText().trim());
   	}
   	
   	
	
	//MÉTODOS DE RETORNO - CON PARÁMETROS
	int anchoColumna(int porcentaje) {
		return porcentaje * scrollPane.getWidth() / 100;
	}
	
	
	//MÉTODO VALIDAR JTEXTFIELD BUSCAR
	void validarTxtSinDecimales(KeyEvent arg0){
		int key = arg0.getKeyChar();
		if(!((key >= '0') && (key <= '9') || (key == KeyEvent.VK_BACK_SPACE))){
		    arg0.consume();
		 	}
		if(((JTextField) arg0.getSource()).getText().trim().length() == 3){
			arg0.consume();
		}	
	}
	
	
	//MÉTODO VOID VALIDAR TXT CON 2 DECIMALES
	void validarTxtDosDecimales(KeyEvent arg0){
	    char key = arg0.getKeyChar();

	    if (!((key >= '0' && key <= '9') || key == KeyEvent.VK_BACK_SPACE || key == KeyEvent.VK_DELETE || key == '.')) {
	        arg0.consume();
	    } else if (key == '.' && ((JTextField) arg0.getSource()).getText().contains(".")) {
	        arg0.consume();
	    } else if (((JTextField) arg0.getSource()).getText().contains(".") && ((JTextField) arg0.getSource()).getText().substring(((JTextField) arg0.getSource()).getText().indexOf(".") + 1).length() >= 2) {
	        arg0.consume();
	    }
	    
	    if(((JTextField) arg0.getSource()).getText().trim().length() == 6){
			arg0.consume();
		}
	    
	}

	
}