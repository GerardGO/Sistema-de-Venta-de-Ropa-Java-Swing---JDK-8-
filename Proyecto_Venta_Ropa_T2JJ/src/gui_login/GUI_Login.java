package gui_login;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import gui.GUI_MenuPrincipal;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import javax.swing.UIManager;
import java.awt.Color;

public class GUI_Login extends JFrame implements ActionListener {

	//CONTADOR
	int intentos = 3;
	
	
	private JPanel contentPane;
	private JLabel lblLogin;
	private JLabel lblUsuario;
	private JLabel lblContra;
	private static JPasswordField jpassClave;
	private static JTextField txtUsuario;
	private JButton btnIngresar;
	private JButton btnBorrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUI_Login frame = new GUI_Login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GUI_Login() {
		setBackground(Color.WHITE);
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblLogin = new JLabel("LOGIN");
		lblLogin.setForeground(Color.WHITE);
		lblLogin.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogin.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblLogin.setBounds(174, 11, 87, 52);
		contentPane.add(lblLogin);
		
		lblUsuario = new JLabel("USUARIO:");
		lblUsuario.setForeground(Color.WHITE);
		lblUsuario.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblUsuario.setBounds(66, 88, 116, 26);
		contentPane.add(lblUsuario);
		
		lblContra = new JLabel("CONTRASE\u00D1A:");
		lblContra.setForeground(Color.WHITE);
		lblContra.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblContra.setBounds(66, 145, 116, 26);
		contentPane.add(lblContra);
		
		jpassClave = new JPasswordField();
		jpassClave.setFont(new Font("Tahoma", Font.PLAIN, 14));
		jpassClave.setBounds(227, 150, 137, 20);
		contentPane.add(jpassClave);
		
		txtUsuario = new JTextField();
		txtUsuario.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtUsuario.setBounds(227, 93, 137, 20);
		contentPane.add(txtUsuario);
		txtUsuario.setColumns(10);
		
		btnIngresar = new JButton("INGRESAR");
		btnIngresar.addActionListener(this);
		btnIngresar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnIngresar.setBounds(66, 216, 116, 23);
		contentPane.add(btnIngresar);
		
		btnBorrar = new JButton("BORRAR");
		btnBorrar.addActionListener(this);
		btnBorrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnBorrar.setBounds(248, 218, 116, 23);
		contentPane.add(btnBorrar);
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(arg0);
		}
		if (arg0.getSource() == btnIngresar) {
			actionPerformedBtnIngresar(arg0);
		}
	}
	
	protected void actionPerformedBtnBorrar(ActionEvent arg0) {
		txtUsuario.setText("");
		jpassClave.setText("");
		txtUsuario.requestFocus();
	}
	
	protected void actionPerformedBtnIngresar(ActionEvent arg0) {
		//String usersFilePath = "src\\gui_login\\CuentasLogin.txt";
		//File file = new File(usersFilePath);
	    boolean isLogin = login();
	    
	    if (isLogin) {
	        JOptionPane.showMessageDialog(null, "Bienvenido al Sistema", "INGRESASTE", JOptionPane.INFORMATION_MESSAGE);
	        GUI_MenuPrincipal principal = new GUI_MenuPrincipal();
	        principal.setVisible(true);
	        principal.setExtendedState(MAXIMIZED_BOTH);
	        this.dispose();
	    } else {
	        JOptionPane.showMessageDialog(null, "Usuario o Contraseña incorrecto. Tienes "+(intentos-1)+" intentos restantes.", "ERROR", JOptionPane.ERROR_MESSAGE);
	        txtUsuario.setText("");
	        jpassClave.setText("");
	        txtUsuario.requestFocus();
	        intentos--;
	    }
		
		cerrarIntentos();
		
		
		/*do{
			boolean isLogin=login();
			if(isLogin){
				JOptionPane.showMessageDialog(null, "Bienvenido al Sistema", "INGRESASTE", JOptionPane.INFORMATION_MESSAGE);
				GUI_MenuPrincipal principal = new GUI_MenuPrincipal();
				principal.setVisible(true);
				principal.setExtendedState(MAXIMIZED_BOTH);
			}else{
				JOptionPane.showMessageDialog(null, "Usuario o Contraseña incorrecta", "ERROR", JOptionPane.ERROR_MESSAGE);
				txtUsuario.setText("");
				jpassClave.setText("");
				txtUsuario.requestFocus();
			}
		}while(true);*/
		
		
		/*char[] clave = jpassClave.getPassword();
		String claveFinal = new String (clave);
		
		if (txtUsuario.getText().equals("Gerard") && claveFinal.equals("123")){
			dispose();
			JOptionPane.showMessageDialog(null, "Bienvenido al Sistema", "INGRESASTE",
					JOptionPane.INFORMATION_MESSAGE);
			GUI_MenuPrincipal principal = new GUI_MenuPrincipal();
			principal.setVisible(true);
			principal.setExtendedState(MAXIMIZED_BOTH);
		}else{
			JOptionPane.showMessageDialog(null, "Usuario o Contraseña incorrecta", "ERROR",
					JOptionPane.ERROR_MESSAGE);
			txtUsuario.setText("");
			jpassClave.setText("");
			txtUsuario.requestFocus();
		}*/
	}
	
	public void cerrarIntentos(){
		if(intentos == 0)
			System.exit(0); // Sale de la aplicación
	}
	
	public static boolean login(){	
		boolean autenticidad = false;
		
		String clave = String.valueOf(jpassClave.getPassword());
		String usuario = txtUsuario.getText();
		
		String path = "src\\gui_login\\CuentasLogin.txt";
		
		File archivo = new File(path);
		
		try{
			Scanner entrada = new Scanner(archivo);
			
			while(entrada.hasNext()){
				String line = entrada.nextLine();
				String[] values = line.split("\t");
				
				if(values[0].equals(usuario)){
					if(values[1].equals(clave)){
						autenticidad = true;
					}
				}
			}
		}catch(FileNotFoundException fe){
			fe.printStackTrace();
		}
		
		return autenticidad;
		
		/*boolean autenticidad = false;
		
		Scanner sc = new Scanner(System.in);
		String username = sc.nextLine();
		String password = sc.nextLine();
		
		String path = "src\\gui_login\\CuentasLogin.txt";
		
		File archivo = new File(path);
		
		try{
			Scanner entrada = new Scanner(archivo);
			
			while(entrada.hasNext()){
				String line = entrada.nextLine();
				String[] values = line.split("\t");
				
				if(values[0].equals(username)){
					if(values[1].equals(password)){
						autenticidad = true;
					}
				}
			}
		}catch(FileNotFoundException fe){
			fe.printStackTrace();
		}
		
		return autenticidad;*/
	}
}
