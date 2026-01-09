package gui_mantenimiento;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

//IMPORTANDO CLASE VENDEDOR Y ARREGLO VENDEDOR
import entidad.ClaseProducto;
import arreglos.ArregloProducto;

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
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.Color;

public class GUI_Mantenimiento_Productos extends JDialog implements MouseListener, ActionListener, KeyListener {

	//DECLARACIÓN GLOBAL DEL ARREGLO VENDEDOR
	ArregloProducto ap = new ArregloProducto();
	
	private final JPanel contentPanel = new JPanel();
	private JLabel lblOpciones;
	private JComboBox cboOpciones;
	private JButton btnAutogenerarCdigo;
	private JLabel lblBuscar;
	private JButton btnMultiusos;
	private JTable tableVendedor;
	private JLabel lblCdigo;
	private JLabel lblNombres;
	private JTextField txtCodigo;
	private JTextField txtPrecio;
	private JScrollPane scrollPane;
	private JTextField txtBuscar;
	private JTextField txtDescripcion;
	private JLabel lblDescripcin;
	private JLabel lblStockMin;
	private JTextField txtStockMin;
	private JLabel lblStockMax;
	private JTextField txtStockMax;
	private JLabel lblStockActual;
	private JTextField txtStockActual;
	private JLabel lblCategora;
	private JComboBox cboCategoria;
	
	//DEFAULT TABLE MODEL
	private DefaultTableModel modelo;
	
	//CONTADOR CÓDIGO
	//int codigo=3000;
	
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GUI_Mantenimiento_Productos dialog = new GUI_Mantenimiento_Productos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GUI_Mantenimiento_Productos() {
		setTitle("Mantenimiento Productos");
		setBounds(100, 100, 1064, 509);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.LIGHT_GRAY);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblOpciones = new JLabel("Opciones:");
		lblOpciones.setBounds(10, 11, 76, 14);
		contentPanel.add(lblOpciones);
		
		cboOpciones = new JComboBox();
		cboOpciones.addActionListener(this);
		cboOpciones.setModel(new DefaultComboBoxModel(new String[] {"Seleccionar", "Ingresar", "Modificar", "Consultar", "Eliminar", "Listar"}));
		cboOpciones.setBounds(96, 8, 136, 20);
		contentPanel.add(cboOpciones);
		
		btnAutogenerarCdigo = new JButton("Generar \r\nc\u00F3digo");
		btnAutogenerarCdigo.addActionListener(this);
		btnAutogenerarCdigo.setBounds(860, 11, 143, 23);
		contentPanel.add(btnAutogenerarCdigo);
		
		lblBuscar = new JLabel("Buscar:");
		lblBuscar.setBounds(10, 52, 76, 14);
		contentPanel.add(lblBuscar);
		
		btnMultiusos = new JButton("");
		btnMultiusos.addActionListener(this);
		btnMultiusos.setBounds(860, 45, 143, 23);
		contentPanel.add(btnMultiusos);	
		
		lblCdigo = new JLabel("C\u00D3DIGO:");
		lblCdigo.setBounds(824, 98, 84, 14);
		contentPanel.add(lblCdigo);
		
		lblNombres = new JLabel("PRECIO:");
		lblNombres.setBounds(824, 352, 84, 14);
		contentPanel.add(lblNombres);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(926, 95, 112, 20);
		contentPanel.add(txtCodigo);
		txtCodigo.setColumns(10);
		
		txtPrecio = new JTextField();
		txtPrecio.addKeyListener(this);
		txtPrecio.setColumns(10);
		txtPrecio.setBounds(926, 349, 112, 20);
		contentPanel.add(txtPrecio);
		
		txtBuscar = new JTextField();
		txtBuscar.addKeyListener(this);
		txtBuscar.setColumns(10);
		txtBuscar.setBounds(96, 49, 136, 20);
		contentPanel.add(txtBuscar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 93, 804, 366);
		contentPanel.add(scrollPane);
		
		txtDescripcion = new JTextField();
		txtDescripcion.setColumns(10);
		txtDescripcion.setBounds(926, 264, 112, 20);
		contentPanel.add(txtDescripcion);
		
		lblDescripcin = new JLabel("DESCRIPCIÓN:");
		lblDescripcin.setBounds(824, 267, 84, 14);
		contentPanel.add(lblDescripcin);
		
		lblStockMin = new JLabel("STOCK MIN:");
		lblStockMin.setBounds(824, 140, 84, 14);
		contentPanel.add(lblStockMin);
		
		txtStockMin = new JTextField();
		txtStockMin.addKeyListener(this);
		txtStockMin.setColumns(10);
		txtStockMin.setBounds(926, 137, 112, 20);
		contentPanel.add(txtStockMin);
		
		lblStockMax = new JLabel("STOCK MAX:");
		lblStockMax.setBounds(824, 182, 84, 14);
		contentPanel.add(lblStockMax);
		
		txtStockMax = new JTextField();
		txtStockMax.addKeyListener(this);
		txtStockMax.setColumns(10);
		txtStockMax.setBounds(926, 179, 112, 20);
		contentPanel.add(txtStockMax);
		
		lblStockActual = new JLabel("STOCK ACTUAL:");
		lblStockActual.setBounds(824, 223, 94, 14);
		contentPanel.add(lblStockActual);
		
		txtStockActual = new JTextField();
		txtStockActual.addKeyListener(this);
		txtStockActual.setColumns(10);
		txtStockActual.setBounds(926, 220, 112, 20);
		contentPanel.add(txtStockActual);
		
		lblCategora = new JLabel("CATEGORÍA:");
		lblCategora.setBounds(824, 310, 84, 14);
		contentPanel.add(lblCategora);
		
		cboCategoria = new JComboBox();
		cboCategoria.setModel(new DefaultComboBoxModel(new String[] {"Polo", "Casaca", "Camisa", "Blusa", "Jean", "Short", "Vestido"}));
		cboCategoria.setBounds(926, 307, 112, 20);
		contentPanel.add(cboCategoria);
		
		tableVendedor = new JTable();
		tableVendedor.addMouseListener(this);
		tableVendedor.setFillsViewportHeight(true);
		scrollPane.setViewportView(tableVendedor);
		
		//DEFAULT TABLE MODEL
		modelo = new DefaultTableModel();
		modelo.addColumn("CÓDIGO");
		modelo.addColumn("STOCK_MIN");
		modelo.addColumn("STOCK_MAX");
		modelo.addColumn("STOCK_ACTUAL");
		modelo.addColumn("DESCRIPCIÓN");
		modelo.addColumn("CATEGORÍA");
		modelo.addColumn("PRECIO");
		tableVendedor.setModel(modelo);

		//ANCHO DE COLUMNAS EN TABLA
		TableColumnModel tcm = tableVendedor.getColumnModel();
		tcm.getColumn(0).setPreferredWidth(anchoColumna(8)); //código
		tcm.getColumn(1).setPreferredWidth(anchoColumna(12)); //stock_min
		tcm.getColumn(2).setPreferredWidth(anchoColumna(12)); //stock_max
		tcm.getColumn(3).setPreferredWidth(anchoColumna(14)); //stock_actual
		tcm.getColumn(4).setPreferredWidth(anchoColumna(40)); //descripcion
		tcm.getColumn(5).setPreferredWidth(anchoColumna(10)); //categoria
		tcm.getColumn(6).setPreferredWidth(anchoColumna(10)); //precio
				
		//MÉTODO ACTIVO DESDE EL PRINCIPIO
		listar();
		cambiarTextoBotonMultiusos(cboOpciones.getSelectedIndex());	
	}
	
	public void keyPressed(KeyEvent e) {
	}
	public void keyReleased(KeyEvent e) {
	}
	public void keyTyped(KeyEvent e) {
		if (e.getSource() == txtStockActual) {
			keyTypedTxtStockActual(e);
		}
		if (e.getSource() == txtStockMax) {
			keyTypedTxtStockMax(e);
		}
		if (e.getSource() == txtStockMin) {
			keyTypedTxtStockMin(e);
		}
		if (e.getSource() == txtPrecio) {
			keyTypedTxtPrecio(e);
		}
		if (e.getSource() == txtBuscar) {
			keyTypedTxtBuscar(e);
		}
	}
	protected void keyTypedTxtStockMax(KeyEvent e) {
		validarTxtSinDecimalesStock(e);
	}
	
	protected void keyTypedTxtStockActual(KeyEvent e) {
		validarTxtSinDecimalesStock(e);
	}
	
	protected void keyTypedTxtStockMin(KeyEvent e) {
		validarTxtSinDecimalesStock(e);
	}
	
	protected void keyTypedTxtPrecio(KeyEvent e) {
		validarTxtDosDecimales(e);
	}
	
	protected void keyTypedTxtBuscar(KeyEvent e) {
		validarTxtSinDecimalesBuscar(e);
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
		int opciones=obtenerIndiceOpciones();//SE DEBERÍA HACER COMO VARIABLE GLOBAL???????
		
		if(opciones==2 || opciones==3 || opciones==4){//Modificar, Consultar y Eliminar
			try {
				obtenerTextoFila();
			} catch (Exception e) {
				mensaje("No hay filas por seleccionar.");
			}
		}
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnAutogenerarCdigo) {
			actionPerformedBtnAutogenerarCdigo(arg0);
		}
		if (arg0.getSource() == cboOpciones) {
			actionPerformedCboOpciones(arg0);
		}
		if (arg0.getSource() == btnMultiusos) {
			actionPerformedBtnMultiusos(arg0);
		}
	}
	protected void actionPerformedBtnMultiusos(ActionEvent arg0) {
		int opciones=obtenerIndiceOpciones();
		
		if(opciones==0){//Seleccionar
			
		}else if(opciones==1){//Ingresar
			//método
			ingresarDatos_A_Tabla();
			
			
		}else if(opciones==2){//Modificar
			//método
			modificar();
			
			
		}else if(opciones==3){//Consultar
			//método
			try {
				consultar();
			} catch (Exception e) {
				mensaje("No se ha ingresado ningún CÓDIGO.");
			}
			
			
		}else if(opciones==4){//Eliminar
			//método
			eliminar();
			
			
		}else{//Listar
			//método
			listar();
			mensaje("Hay un total de "+ap.tamanio()+" productos registrado(s).");
			
			
		}
	}
	
	protected void actionPerformedBtnAutogenerarCdigo(ActionEvent arg0) {
		int codigo=3000;
				
		if(ap.tamanio()==0){
			txtCodigo.setText(""+codigo);
			btnAutogenerarCdigo.setEnabled(false);
			txtStockMin.requestFocus();
		}
		else if(ap.obtener(ap.tamanio()-1).getCodProducto()>=3000){
			codigo=ap.obtener(ap.tamanio()-1).getCodProducto();
			codigo++;
			txtCodigo.setText(""+codigo);
			btnAutogenerarCdigo.setEnabled(false);
			txtStockMin.requestFocus();
		}else{
			txtCodigo.setText(""+codigo);
			btnAutogenerarCdigo.setEnabled(false);
			txtStockMin.requestFocus();
		}
	}
	
	protected void actionPerformedCboOpciones(ActionEvent arg0) {
		int opciones=obtenerIndiceOpciones();
		
		cambiarTextoBotonMultiusos(opciones);
	}
	
	//MÉTODOS--------------------------------------------------------------------------------
	//MÉTODOS--------------------------------------------------------------------------------
	//MÉTODOS--------------------------------------------------------------------------------
	
	void cambiarTextoBotonMultiusos(int opciones){
		if(opciones==0){//Seleccionar
			btnMultiusos.setText("");
			txtBuscar.setEnabled(false);
			camposNoEditables();
			btnAutogenerarCdigo.setEnabled(false);
			btnMultiusos.setEnabled(false);
			//agregar q el boton generar codigo no esté habilitado
		}else if(opciones==1){//Ingresar
			btnMultiusos.setText("Ingresar");
			txtStockMin.requestFocus();
			camposSiEditables();
			//txtCodigo.setEditable(false);
			txtBuscar.setEnabled(false);
			btnAutogenerarCdigo.setEnabled(true);
			btnMultiusos.setEnabled(true);
		}else if(opciones==2){//Modificar
			btnMultiusos.setText("Modificar");
			txtStockMin.requestFocus();
			camposSiEditables();
			//txtCodigo.setEditable(false);
			txtBuscar.setEnabled(false);
			btnAutogenerarCdigo.setEnabled(false);
			btnMultiusos.setEnabled(true);
		}else if(opciones==3){//Consultar
			btnMultiusos.setText("Consultar");
			camposNoEditables();
			txtBuscar.setEnabled(true);
			txtBuscar.requestFocus();
			btnAutogenerarCdigo.setEnabled(false);
			btnMultiusos.setEnabled(true);
		}else if(opciones==4){//Eliminar
			btnMultiusos.setText("Eliminar");
			camposNoEditables();
			txtBuscar.setEnabled(false);
			btnAutogenerarCdigo.setEnabled(false);
			btnMultiusos.setEnabled(true);
		}else{//Listar
			btnMultiusos.setText("Listar");
			camposNoEditables();
			txtBuscar.setEnabled(false);
			btnAutogenerarCdigo.setEnabled(false);
			btnMultiusos.setEnabled(true);
		}
	}
	
	void camposNoEditables(){
		txtCodigo.setEditable(false);
		txtStockMin.setEditable(false);
		txtStockMax.setEditable(false);
		txtStockActual.setEditable(false);
		txtDescripcion.setEditable(false);
		cboCategoria.setEditable(false);
		txtPrecio.setEditable(false);
	}
	
	void camposSiEditables(){
		txtStockMin.setEditable(true);
		txtStockMax.setEditable(true);
		txtStockActual.setEditable(true);
		txtDescripcion.setEditable(true);
		cboCategoria.setEditable(true);
		txtPrecio.setEditable(true);
	}
	
	void obtenerTextoFila(){
		String tblCodigo =  modelo.getValueAt(tableVendedor.getSelectedRow(), 0).toString();
		String tblStockMin =  modelo.getValueAt(tableVendedor.getSelectedRow(), 1).toString();
		String tblStockMax =  modelo.getValueAt(tableVendedor.getSelectedRow(), 2).toString();
		String tblStockActual =  modelo.getValueAt(tableVendedor.getSelectedRow(), 3).toString();
		String tblDescrip =  modelo.getValueAt(tableVendedor.getSelectedRow(), 4).toString();
		String tblCategoria =  modelo.getValueAt(tableVendedor.getSelectedRow(), 5).toString();
		String tblPrecio =  modelo.getValueAt(tableVendedor.getSelectedRow(), 6).toString();
		
		txtCodigo.setText(tblCodigo);
		txtStockMin.setText(tblStockMin);
		txtStockMax.setText(tblStockMax);
		txtStockActual.setText(tblStockActual);
		txtDescripcion.setText(tblDescrip);
		cboCategoria.setSelectedItem(tblCategoria);
		txtPrecio.setText(tblPrecio);
	}
	
	void ingresarDatos_A_Tabla(){
		if(txtCodigo.getText().equals("") || leerDescripcion().equals("") || txtPrecio.getText().equals("") ||
			txtStockMin.getText().equals("") || txtStockMax.getText().equals("") || txtStockActual.getText().equals("")){
			mensaje("Hay espacios en blanco.");
		}else{
			if((leerStockMin()==-1) || (leerStockMax()==-1) || (leerStockActual()==-1)){
				mensaje("La cantidad mínima en stock es 10."+"\n"+
						"El cantidad máxima en stock debe ser mayor al mínimo."+"\n"+
						"El stock actual no puede ser menor que el mínimo o mayor que el máximo.");
			}
			else{
				int codProd= leerCodigo();
				if (ap.buscar(codProd) == null) {
					int stockMin = leerStockMin();
					int stockMax = leerStockMax();
					int stockActual = leerStockActual();
					String descrip = leerDescripcion();
					String categoria = leerCategoria();
					double precio = leerPrecio();
					ClaseProducto clasP = new ClaseProducto(codProd, stockMin, stockMax, stockActual, descrip, categoria, precio);
					ap.adicionar(clasP);
					ap.GrabarPersonas();
					listar();
					mensaje("Datos ingresados correctamente.");
					btnAutogenerarCdigo.setEnabled(true);
				}
				else
					mensaje("el CÓDIGO ya existe");
				limpieza();
			}
		}	
	}
	
	void modificar(){
		if((leerStockMin()==-1) || (leerStockMax()==-1) || (leerStockActual()==-1)){
			mensaje("La cantidad mínima en stock es 10."+"\n"+
					"El cantidad máxima en stock debe ser mayor al mínimo."+"\n"+
					"El stock actual no puede ser menor que el mínimo o mayor que el máximo.");
		}
		else{
			int codigo = leerCodigo();
			ClaseProducto cp = ap.buscar(codigo);
			if (cp != null) {
				int stockMin = leerStockMin();
				int stockMax = leerStockMax();
				int stockActual = leerStockActual();
				String descrip = leerDescripcion();
				String categoria = leerCategoria();
				double precio = leerPrecio();
				cp.setStockMin(stockMin);
				cp.setStockMax(stockMax);
				cp.setStockActual(stockActual);
				cp.setDescripcion(descrip);
				cp.setCategoria(categoria);
				cp.setPrecio(precio);
				listar();
				ap.GrabarPersonas();
			}
			else
				mensaje("El código no existe");
			limpieza();
		}
	}
	
	void consultar(){
		int codigo = leerBuscar();
		ClaseProducto cp = ap.buscar(codigo);
		if (cp != null) {
			txtCodigo.setText(""+cp.getCodProducto());
			txtStockMin.setText(""+cp.getStockMin());
			txtStockMax.setText(""+cp.getStockMax());
			txtStockActual.setText(""+cp.getStockActual());
			txtDescripcion.setText(cp.getDescripcion());
			cboCategoria.setSelectedItem(cp.getCategoria());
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
	
	
	//---------------------------------------------------------------------------------------------------------------------------------------------
	//MÉTODOS VOID - SIN PARÁMETROS
	void limpieza() {
		txtBuscar.setText("");
		txtCodigo.setText("");
		txtStockMin.setText("");
		txtStockMax.setText("");
		txtStockActual.setText("");
		txtDescripcion.setText("");
		txtPrecio.setText("");
		cboCategoria.setSelectedIndex(0);;
		txtStockMin.requestFocus();
	}
	
   	void listar() {
		modelo.setRowCount(0);
		for (int i=0; i<ap.tamanio(); i++) {
			Object[] fila = { ap.obtener(i).getCodProducto(),
							  ap.obtener(i).getStockMin(),
							  ap.obtener(i).getStockMax(),
							  ap.obtener(i).getStockActual(),
							  ap.obtener(i).getDescripcion(),
							  ap.obtener(i).getCategoria(),
							  ap.obtener(i).getPrecio()};
			modelo.addRow(fila);
		}
	}
   	
	//MÉTODOS VOID - CON PARÁMETROS
   	void mensaje(String text){
		JOptionPane.showMessageDialog(null, text, "AVISO", JOptionPane.INFORMATION_MESSAGE);
	}
	
	//MÉTODOS DE RETORNO - SIN PARÁMETROS
	int obtenerIndiceOpciones(){
		return cboOpciones.getSelectedIndex();
	}
   	
   	int leerBuscar(){
   		return Integer.parseInt(txtBuscar.getText().trim());
   	}
   	
	int leerCodigo() {
		return Integer.parseInt(txtCodigo.getText().trim());
	}
	
	int leerStockMin() {
		int stockMin=Integer.parseInt(txtStockMin.getText().trim());
		if(stockMin>=10)
			return Integer.parseInt(txtStockMin.getText().trim());
		else
			return -1;
	}
	
	int leerStockMax() {
		int stockMax=Integer.parseInt(txtStockMax.getText().trim());
		if(stockMax>leerStockMin())
			return Integer.parseInt(txtStockMax.getText().trim());
		else
			return -1;
	}
	
	int leerStockActual() {
		int stockActual=Integer.parseInt(txtStockActual.getText().trim());
		if(stockActual>=leerStockMin() && stockActual<=leerStockMax())
			return Integer.parseInt(txtStockActual.getText().trim());
		else
			return -1;
	}
	
	String leerDescripcion(){
		return txtDescripcion.getText().trim();
	}
	
	String leerCategoria(){
		return cboCategoria.getSelectedItem().toString();
	}
	
	double leerPrecio(){
		return Double.parseDouble(txtPrecio.getText().trim());
	}
	
	//MÉTODOS DE RETORNO - CON PARÁMETROS
	int anchoColumna(int porcentaje) {
		return porcentaje * scrollPane.getWidth() / 100;
	}
	
	
	
	//MÉTODO VALIDAR JTEXTFIELD BUSCAR
	void validarTxtSinDecimalesBuscar(KeyEvent arg0){
		int key = arg0.getKeyChar();
		if(!((key >= '0') && (key <= '9') || (key == KeyEvent.VK_BACK_SPACE))){
		    arg0.consume();
		 	}
		if(((JTextField) arg0.getSource()).getText().trim().length() == 4){
			arg0.consume();
		}	
	}
	
	//MÉTODO VALIDAR JTEXTFIELD BUSCAR
	void validarTxtSinDecimalesStock(KeyEvent arg0){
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
