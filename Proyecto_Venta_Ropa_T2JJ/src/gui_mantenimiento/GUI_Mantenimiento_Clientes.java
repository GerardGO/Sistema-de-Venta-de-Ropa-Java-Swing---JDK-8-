package gui_mantenimiento;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

//IMPORTANDO CLASE VENDEDOR Y ARREGLO VENDEDOR
import entidad.ClaseCliente;
import arreglos.ArregloCliente;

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

public class GUI_Mantenimiento_Clientes extends JDialog implements MouseListener, ActionListener, KeyListener {

	//DECLARACIÓN GLOBAL DEL ARREGLO VENDEDOR
	ArregloCliente av = new ArregloCliente();
	
	private final JPanel contentPanel = new JPanel();
	private JLabel lblOpciones;
	private JComboBox cboOpciones;
	private JButton btnAutogenerarCdigo;
	private JLabel lblBuscar;
	private JButton btnMultiusos;
	private JTable tableVendedor;
	private JLabel lblCdigo;
	private JLabel lblNombres;
	private JLabel lblApellidos;
	private JLabel lblTelfono;
	private JLabel lblDni;
	private JTextField txtCodigo;
	private JTextField txtNombres;
	private JTextField txtApellidos;
	private JTextField txtTelefono;
	private JTextField txtDNI;
	private JScrollPane scrollPane;
	private JTextField txtBuscar;
	private JTextField txtCorreo;
	private JTextField txtDireccion;
	
	//DEFAULT TABLE MODEL
	private DefaultTableModel modelo;
	
	
	//CONTADOR CÓDIGO
	//int codigo=1000;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GUI_Mantenimiento_Clientes dialog = new GUI_Mantenimiento_Clientes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GUI_Mantenimiento_Clientes() {
		setTitle("Mantenimiento Clientes");
		setBounds(100, 100, 1014, 509);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.LIGHT_GRAY);
		contentPanel.setForeground(Color.BLACK);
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
		btnAutogenerarCdigo.setBounds(818, 11, 143, 23);
		contentPanel.add(btnAutogenerarCdigo);
		
		lblBuscar = new JLabel("Buscar:");
		lblBuscar.setBounds(10, 52, 76, 14);
		contentPanel.add(lblBuscar);
		
		btnMultiusos = new JButton("");
		btnMultiusos.addActionListener(this);
		btnMultiusos.setBounds(818, 45, 143, 23);
		contentPanel.add(btnMultiusos);	
		
		lblCdigo = new JLabel("C\u00D3DIGO:");
		lblCdigo.setBounds(782, 98, 84, 14);
		contentPanel.add(lblCdigo);
		
		lblNombres = new JLabel("NOMBRES");
		lblNombres.setBounds(782, 143, 84, 14);
		contentPanel.add(lblNombres);
		
		lblApellidos = new JLabel("APELLIDOS");
		lblApellidos.setBounds(782, 190, 84, 14);
		contentPanel.add(lblApellidos);
		
		lblTelfono = new JLabel("TEL\u00C9FONO:");
		lblTelfono.setBounds(782, 238, 84, 14);
		contentPanel.add(lblTelfono);
		
		lblDni = new JLabel("DNI:");
		lblDni.setBounds(782, 287, 84, 14);
		contentPanel.add(lblDni);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(876, 95, 112, 20);
		contentPanel.add(txtCodigo);
		txtCodigo.setColumns(10);
		
		txtNombres = new JTextField();
		txtNombres.setColumns(10);
		txtNombres.setBounds(876, 140, 112, 20);
		contentPanel.add(txtNombres);
		
		txtApellidos = new JTextField();
		txtApellidos.setColumns(10);
		txtApellidos.setBounds(876, 187, 112, 20);
		contentPanel.add(txtApellidos);
		
		txtTelefono = new JTextField();
		txtTelefono.addKeyListener(this);
		txtTelefono.setColumns(10);
		txtTelefono.setBounds(876, 235, 112, 20);
		contentPanel.add(txtTelefono);
		
		txtDNI = new JTextField();
		txtDNI.addKeyListener(this);
		txtDNI.setColumns(10);
		txtDNI.setBounds(876, 284, 112, 20);
		contentPanel.add(txtDNI);
		
		txtBuscar = new JTextField();
		txtBuscar.addKeyListener(this);
		txtBuscar.setColumns(10);
		txtBuscar.setBounds(96, 49, 136, 20);
		contentPanel.add(txtBuscar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 93, 744, 366);
		contentPanel.add(scrollPane);
		
		JLabel lblCorreo = new JLabel("CORREO:");
		lblCorreo.setBounds(782, 334, 84, 14);
		contentPanel.add(lblCorreo);
		
		txtCorreo = new JTextField();
		txtCorreo.setColumns(10);
		txtCorreo.setBounds(876, 331, 112, 20);
		contentPanel.add(txtCorreo);
		
		JLabel lblDireccin = new JLabel("DIRECCIÓN:");
		lblDireccin.setBounds(782, 382, 84, 14);
		contentPanel.add(lblDireccin);
		
		txtDireccion = new JTextField();
		txtDireccion.setColumns(10);
		txtDireccion.setBounds(876, 379, 112, 20);
		contentPanel.add(txtDireccion);
		
		tableVendedor = new JTable();
		tableVendedor.addMouseListener(this);
		tableVendedor.setFillsViewportHeight(true);
		scrollPane.setViewportView(tableVendedor);
		
		//DEFAULT TABLE MODEL
		modelo = new DefaultTableModel();
		modelo.addColumn("CÓDIGO");
		modelo.addColumn("NOMBRE");
		modelo.addColumn("APELLIDOS");
		modelo.addColumn("TELÉFONO");
		modelo.addColumn("DNI");
		modelo.addColumn("CORREO");
		modelo.addColumn("DIRECCIÓN");
		tableVendedor.setModel(modelo);
		

		//ANCHO DE COLUMNAS EN TABLA
		TableColumnModel tcm = tableVendedor.getColumnModel();
		tcm.getColumn(0).setPreferredWidth(anchoColumna(8)); //código
		tcm.getColumn(1).setPreferredWidth(anchoColumna(15)); //nombre
		tcm.getColumn(2).setPreferredWidth(anchoColumna(15)); //apellidos
		tcm.getColumn(3).setPreferredWidth(anchoColumna(10)); //telefono
		tcm.getColumn(4).setPreferredWidth(anchoColumna(10)); //dni
		tcm.getColumn(5).setPreferredWidth(anchoColumna(15)); //correo
		tcm.getColumn(6).setPreferredWidth(anchoColumna(15)); //direccion
				
		//MÉTODO ACTIVO DESDE EL PRINCIPIO
		listar();
		cambiarTextoBotonMultiusos(cboOpciones.getSelectedIndex());
		
		
	}
	public void keyPressed(KeyEvent e) {
	}
	public void keyReleased(KeyEvent e) {
	}
	public void keyTyped(KeyEvent e) {
		if (e.getSource() == txtDNI) {
			keyTypedTxtDNI(e);
		}
		if (e.getSource() == txtTelefono) {
			keyTypedTxtTelefono(e);
		}
		if (e.getSource() == txtBuscar) {
			keyTypedTxtBuscar(e);
		}
	}
	
	protected void keyTypedTxtDNI(KeyEvent e) {
		dni8digitos(e);
	}
	
	protected void keyTypedTxtTelefono(KeyEvent e) {
		telef9digitos(e);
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
			mensaje("Hay un total de "+av.tamanio()+" clientes registrado(s).");
			
		}
	}
	
	protected void actionPerformedBtnAutogenerarCdigo(ActionEvent arg0) {
			//int codigo=generarCodigo();
			//txtCodigo.setText(""+av.buscar(codigo));
			int codigo=1000;
			
			if(av.tamanio()==0){
				txtCodigo.setText(""+codigo);
				btnAutogenerarCdigo.setEnabled(false);
				txtNombres.requestFocus();
			}
			else if(av.obtener(av.tamanio()-1).getCodCliente()>=1000){
				codigo=av.obtener(av.tamanio()-1).getCodCliente();
				codigo++;
				txtCodigo.setText(""+codigo);
				btnAutogenerarCdigo.setEnabled(false);
				txtNombres.requestFocus();
			}else{
				txtCodigo.setText(""+codigo);
				btnAutogenerarCdigo.setEnabled(false);
				txtNombres.requestFocus();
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
			txtNombres.requestFocus();
			camposSiEditables();
			//txtCodigo.setEditable(false);
			txtBuscar.setEnabled(false);
			btnAutogenerarCdigo.setEnabled(true);
			btnMultiusos.setEnabled(true);
		}else if(opciones==2){//Modificar
			btnMultiusos.setText("Modificar");
			txtNombres.requestFocus();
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
		txtNombres.setEditable(false);
		txtApellidos.setEditable(false);
		txtTelefono.setEditable(false);
		txtDNI.setEditable(false);
		txtCorreo.setEditable(false);
		txtDireccion.setEditable(false);
	}
	
	void camposSiEditables(){
		txtNombres.setEditable(true);
		txtApellidos.setEditable(true);
		txtTelefono.setEditable(true);
		txtDNI.setEditable(true);
		txtCorreo.setEditable(true);
		txtDireccion.setEditable(true);
	}
	
	void obtenerTextoFila(){
		String tblCodigo =  modelo.getValueAt(tableVendedor.getSelectedRow(), 0).toString();
		String tblNombres =  modelo.getValueAt(tableVendedor.getSelectedRow(), 1).toString();
		String tblApellidos =  modelo.getValueAt(tableVendedor.getSelectedRow(), 2).toString();
		String tblTelef =  modelo.getValueAt(tableVendedor.getSelectedRow(), 3).toString();
		String tblDni =  modelo.getValueAt(tableVendedor.getSelectedRow(), 4).toString();
		String tblCorreo =  modelo.getValueAt(tableVendedor.getSelectedRow(), 5).toString();
		String tblDireccion =  modelo.getValueAt(tableVendedor.getSelectedRow(), 6).toString();
		
		txtCodigo.setText(tblCodigo);
		txtNombres.setText(tblNombres);
		txtApellidos.setText(tblApellidos);
		txtTelefono.setText(tblTelef);
		txtDNI.setText(tblDni);
		txtCorreo.setText(tblCorreo);
		txtDireccion.setText(tblDireccion);
	}
	
	void ingresarDatos_A_Tabla(){
		if(txtCodigo.getText().equals("") || leerNombres().equals("") ||
				leerApellidos().equals("") || leerTelefono().equals("") || leerDNI().equals("")  || 
				leerCorreo().equals("")  || leerDireccion().equals("")){
			mensaje("Hay espacios en blanco.");
		}else{
			int codCliente= leerCodigo();
			if (av.buscar(codCliente) == null) {
				String nombres = leerNombres();
				String apellidos = leerApellidos();
				String telef = leerTelefono();
				String dni = leerDNI();
				String correo = leerCorreo();
				String direccion = leerDireccion();
				ClaseCliente clasC = new ClaseCliente(codCliente, nombres, apellidos, telef, dni, correo, direccion);
				av.adicionar(clasC);
				av.GrabarPersonas();
				listar();
				mensaje("Datos ingresados correctamente.");
				btnAutogenerarCdigo.setEnabled(true);
			}
			else
				mensaje("el CÓDIGO ya existe");
			limpieza();
		}	
	}
	
	void modificar(){
		int codigo = leerCodigo();
		ClaseCliente cc = av.buscar(codigo);
		if (cc != null) {
			String nombres = leerNombres();
			String apellidos = leerApellidos();
			String telef = leerTelefono();
			String dni = leerDNI();
			String correo = leerCorreo();
			String direccion = leerDireccion();
			cc.setNombres(nombres);
			cc.setApellidos(apellidos);
			cc.setTelef(telef);
			cc.setDni(dni);
			cc.setCorreo(correo);
			cc.setDireccion(direccion);
			listar();
			av.GrabarPersonas();
		}
		else
			mensaje("El código no existe");
		limpieza();
	}
	
	void consultar(){
		int codigo = leerBuscar();
		ClaseCliente cc = av.buscar(codigo);
		if (cc != null) {
			txtCodigo.setText(""+cc.getCodCliente());
			txtNombres.setText(cc.getNombres());
			txtApellidos.setText(cc.getApellidos());
			txtTelefono.setText(cc.getTelef());
			txtDNI.setText(cc.getDni());
			txtCorreo.setText(cc.getCorreo());
			txtDireccion.setText(cc.getDireccion());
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
		ClaseCliente cc=av.buscar(leerCodigo());
		if(cc!=null) {
			if(mensaje==JOptionPane.YES_OPTION) {
				av.eliminar(cc);
				mensaje("Registro eliminado");
				listar();
				av.GrabarPersonas();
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
		txtApellidos.setText("");
		txtNombres.setText("");
		txtBuscar.setText("");
		txtDNI.setText("");
		txtTelefono.setText("");
		txtCorreo.setText("");
		txtDireccion.setText("");
		txtNombres.requestFocus();
	}
	
   	void listar() {
		modelo.setRowCount(0);
		for (int i=0; i<av.tamanio(); i++) {
			Object[] fila = { av.obtener(i).getCodCliente(),
					          av.obtener(i).getNombres(),
					          av.obtener(i).getApellidos(),
					          av.obtener(i).getTelef(),
					          av.obtener(i).getDni(),
							  av.obtener(i).getCorreo(),
							  av.obtener(i).getDireccion() };
			modelo.addRow(fila);
		}
	}
   	
	//MÉTODOS VOID - CON PARÁMETROS
   	void mensaje(String text){
		JOptionPane.showMessageDialog(null, text, "AVISO", JOptionPane.INFORMATION_MESSAGE);
	}
	
	//MÉTODOS DE RETORNO - SIN PARÁMETROS
   	/*int generarCodigo(){
		codigo++;
		return codigo;
	}*/
	
	int obtenerIndiceOpciones(){
		return cboOpciones.getSelectedIndex();
	}
   	
   	int leerBuscar(){
   		return Integer.parseInt(txtBuscar.getText().trim());
   	}
   	
	int leerCodigo() {
		return Integer.parseInt(txtCodigo.getText().trim());
	}
	
	String leerNombres(){
		return txtNombres.getText().trim();
	}
	
	String leerApellidos(){
		return txtApellidos.getText().trim();
	}
	
	String leerTelefono(){
		return txtTelefono.getText().trim();
	}
	
	String leerDNI(){
		return txtDNI.getText().trim();
	}
	
	String leerCorreo(){
		return txtCorreo.getText().trim();
	}
	
	String leerDireccion(){
		return txtDireccion.getText().trim();
	}
	
	//MÉTODOS DE RETORNO - CON PARÁMETROS
	int anchoColumna(int porcentaje) {
		return porcentaje * scrollPane.getWidth() / 100;
	}
	
	
	
	//MÉTODO VALIDAR JTEXTFIELD CATEGORÍA
	void validarTxtSinDecimales(KeyEvent arg0){
		int key = arg0.getKeyChar();
		if(!((key >= '0') && (key <= '9') || (key == KeyEvent.VK_BACK_SPACE))){
		    arg0.consume();
		 	}
		if(((JTextField) arg0.getSource()).getText().trim().length() == 2){
			arg0.consume();
		}	
	}
	
	void validarTxtSinDecimalesBuscar(KeyEvent arg0){
		int key = arg0.getKeyChar();
		if(!((key >= '0') && (key <= '9') || (key == KeyEvent.VK_BACK_SPACE))){
		    arg0.consume();
		 	}
		if(((JTextField) arg0.getSource()).getText().trim().length() == 4){
			arg0.consume();
		}	
	}
	
	void telef9digitos(KeyEvent arg0){
		int key = arg0.getKeyChar();
		if(!((key >= '0') && (key <= '9') || (key == KeyEvent.VK_BACK_SPACE))){
		    arg0.consume();
		 	}
		if(((JTextField) arg0.getSource()).getText().trim().length() == 9){
			arg0.consume();
		}	
	}
	
	void dni8digitos(KeyEvent arg0){
		int key = arg0.getKeyChar();
		if(!((key >= '0') && (key <= '9') || (key == KeyEvent.VK_BACK_SPACE))){
		    arg0.consume();
		 	}
		if(((JTextField) arg0.getSource()).getText().trim().length() == 8){
			arg0.consume();
		}	
	}
}
