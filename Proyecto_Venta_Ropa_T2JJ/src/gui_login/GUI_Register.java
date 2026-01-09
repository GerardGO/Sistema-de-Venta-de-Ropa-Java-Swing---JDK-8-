package gui_login;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class GUI_Register extends JDialog implements ActionListener {
	//GLOBAL
	private String direccion = "src\\gui_login\\CuentasLogin.txt";
	private String usuario;
	private String clave;
	private String confirmarClave;
	
	private final JPanel contentPanel = new JPanel();
	private JLabel lblRegistrar;
	private JTextField txtUsuario;
	private JLabel lblUsuario;
	private JLabel lblContra;
	private JButton btnRegistrar;
	private JButton btnBorrar;
	private JPasswordField jpassClave;
	private JLabel lblConfirmar;
	private JPasswordField jpassConfirmar;
	private JLabel lblContrasea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			GUI_Register dialog = new GUI_Register();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public GUI_Register() {
		setTitle("Registrar");
		setBounds(100, 100, 450, 356);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.DARK_GRAY);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblRegistrar = new JLabel("REGISTRAR");
		lblRegistrar.setForeground(Color.WHITE);
		lblRegistrar.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistrar.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblRegistrar.setBounds(132, 11, 167, 52);
		contentPanel.add(lblRegistrar);
		
		txtUsuario = new JTextField();
		txtUsuario.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtUsuario.setColumns(10);
		txtUsuario.setBounds(231, 91, 137, 20);
		contentPanel.add(txtUsuario);
		
		lblUsuario = new JLabel("USUARIO:");
		lblUsuario.setForeground(Color.WHITE);
		lblUsuario.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblUsuario.setBounds(70, 86, 116, 26);
		contentPanel.add(lblUsuario);
		
		lblContra = new JLabel("CONTRASE\u00D1A:");
		lblContra.setForeground(Color.WHITE);
		lblContra.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContra.setBounds(70, 143, 116, 26);
		contentPanel.add(lblContra);
		
		btnRegistrar = new JButton("REGISTRAR");
		btnRegistrar.addActionListener(this);
		btnRegistrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnRegistrar.setBounds(70, 276, 116, 23);
		contentPanel.add(btnRegistrar);
		
		btnBorrar = new JButton("BORRAR");
		btnBorrar.addActionListener(this);
		btnBorrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnBorrar.setBounds(252, 276, 116, 23);
		contentPanel.add(btnBorrar);
		
		jpassClave = new JPasswordField();
		jpassClave.setFont(new Font("Tahoma", Font.PLAIN, 14));
		jpassClave.setBounds(231, 146, 137, 20);
		contentPanel.add(jpassClave);
		
		lblConfirmar = new JLabel("CONFIRMAR ");
		lblConfirmar.setForeground(Color.WHITE);
		lblConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblConfirmar.setBounds(70, 186, 116, 34);
		contentPanel.add(lblConfirmar);
		
		jpassConfirmar = new JPasswordField();
		jpassConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		jpassConfirmar.setBounds(231, 201, 137, 20);
		contentPanel.add(jpassConfirmar);
		
		lblContrasea = new JLabel("CONTRASE\u00D1A:");
		lblContrasea.setForeground(Color.WHITE);
		lblContrasea.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContrasea.setBounds(70, 210, 116, 34);
		contentPanel.add(lblContrasea);
		
		
	}
	//==============================================================================================
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(arg0);
		}
		if (arg0.getSource() == btnRegistrar) {
			actionPerformedBtnRegistrar(arg0);
		}
	}
	
	
	protected void actionPerformedBtnBorrar(ActionEvent arg0) {
		txtUsuario.setText("");
		txtUsuario.requestFocus();
		jpassClave.setText("");
		jpassConfirmar.setText("");
	}
	
	
	protected void actionPerformedBtnRegistrar(ActionEvent arg0) {
		//Verificar si textfields están vacíos
		//Verificar si ambas contraseñas son iguales
		//Verificar si el nombre de usuario ya existe --- FALTA ESTOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
		leerUsuario();
	}
	//==============================================================================================
	//VOID REGISTRAR DATOS
	void registrarDatos(){
		File file = new File(direccion);
		
		try {
			FileWriter fw = new FileWriter(file, true);
			
			fw.write(""+usuario);
			fw.write("\t");
			//fw.write(System.getProperty("line.separator"));
			fw.write(""+clave);
			fw.write(System.getProperty("line.separator"));
			//fw.write("-------------------");
			fw.close();
			mensaje("DATOS REGISTRADOS", "Nuevo registro");
			limpiar();
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	//VOID PARA MENSAJE EMERGENTE
	void mensaje(String texto, String titulo){
		JOptionPane.showMessageDialog(null, texto, titulo, JOptionPane.INFORMATION_MESSAGE);
	}
	
	//MÉTODOS DE RETORNO
	void leerUsuario(){
		String text = txtUsuario.getText();
		if(!text.isEmpty()){
			usuario = text.trim();
			leerClave();
		}
		else
			mensaje("Ingrese un dato válido en USUARIO.","Error en usuario");
	}	
	
	void leerClave(){
		String text = String.valueOf(jpassClave.getPassword());
		if(!text.isEmpty()){
			clave = text.trim();
			leerConfirmacion();
		}
		else
			mensaje("Ingrese un dato válido en CONTRASEÑA.","Error en contraseña");
	}
	
	void leerConfirmacion(){
		String text = String.valueOf(jpassConfirmar.getPassword());
		if(!text.isEmpty()){
			confirmarClave = text.trim();
			claveEqualsConfirmacion();
			}
		else
			mensaje("Ingrese un dato válido en CONFIRMAR CONTRASEÑA.","Error en confirmación");
	}
	
	void claveEqualsConfirmacion(){
		if(clave.equals(confirmarClave)){
			registrarDatos();
		}else{
			mensaje("CONTRASEÑA no es congruente con la CONFIRMACIÓN.","Error en confirmación");
		}
	}
	
	void limpiar(){
		txtUsuario.setText("");
		jpassClave.setText("");
		jpassConfirmar.setText("");
	}
}
