package gui;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.*;
import java.awt.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import gui_login.GUI_Register;
import gui_mantenimiento.GUI_Mantenimiento_Clientes;
import gui_mantenimiento.GUI_Mantenimiento_Productos;
//
import gui_mantenimiento.GUI_Mantenimiento_Vendedores;
//

import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JMenu;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GUI_MenuPrincipal extends JFrame implements ActionListener {

	
	
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnMantenimiento;
	private JMenu mnVentas;
	private JMenu mnReportes;
	private JMenu mnCuentas;
	private JMenu mnAyuda;
	private JMenuItem mntmVendedores;
	private JMenuItem mntmClientes;
	private JMenuItem mntmProdcuctos;
	private JMenuItem mntmVender;
	private JMenuItem mntmRegistrar;
	private JMenuItem mntmAcercaDeTienda;
	private JMenuItem mntmSalir;
	private JMenuItem mntmReportes;
	private JLabel lblNewLabel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUI_MenuPrincipal frame = new GUI_MenuPrincipal();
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
	public GUI_MenuPrincipal() {
		setTitle("MEN\u00DA");
		
		
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 873, 758);
		
		menuBar = new JMenuBar();
		menuBar.setBackground(Color.LIGHT_GRAY);
		setJMenuBar(menuBar);
		
		mnMantenimiento = new JMenu("MANTENIMIENTO");
		mnMantenimiento.setForeground(Color.BLACK);
		menuBar.add(mnMantenimiento);
		
		mntmVendedores = new JMenuItem("Vendedores");
		mntmVendedores.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_cantidad.png")));
		mntmVendedores.addActionListener(this);
		mnMantenimiento.add(mntmVendedores);
		
		mntmClientes = new JMenuItem("Clientes");
		mntmClientes.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_consultar.png")));
		mntmClientes.addActionListener(this);
		mnMantenimiento.add(mntmClientes);
		
		mntmProdcuctos = new JMenuItem("Productos");
		mntmProdcuctos.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_cuota.png")));
		mntmProdcuctos.addActionListener(this);
		mnMantenimiento.add(mntmProdcuctos);
		
		mnVentas = new JMenu("VENTAS");
		mnVentas.setForeground(Color.BLACK);
		menuBar.add(mnVentas);
		
		mntmVender = new JMenuItem("Vender");
		mntmVender.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_vender.png")));
		mntmVender.addActionListener(this);
		mnVentas.add(mntmVender);
		
		mnReportes = new JMenu("REPORTES");
		mnReportes.setForeground(Color.BLACK);
		menuBar.add(mnReportes);
		
		mntmReportes = new JMenuItem("Reportes");
		mntmReportes.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_listar.png")));
		mntmReportes.addActionListener(this);
		mnReportes.add(mntmReportes);
		
		mnCuentas = new JMenu("CUENTAS");
		mnCuentas.setForeground(Color.BLACK);
		menuBar.add(mnCuentas);
		
		mntmRegistrar = new JMenuItem("Registrar");
		mntmRegistrar.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_modificar.png")));
		mntmRegistrar.addActionListener(this);
		mnCuentas.add(mntmRegistrar);
		
		mnAyuda = new JMenu("AYUDA");
		mnAyuda.setForeground(Color.BLACK);
		menuBar.add(mnAyuda);
		
		mntmAcercaDeTienda = new JMenuItem("Acerca de tienda");
		mntmAcercaDeTienda.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_tienda.png")));
		mntmAcercaDeTienda.addActionListener(this);
		mnAyuda.add(mntmAcercaDeTienda);
		
		mntmSalir = new JMenuItem("Salir");
		mntmSalir.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_salir.png")));
		mntmSalir.addActionListener(this);
		mnAyuda.add(mntmSalir);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(GUI_MenuPrincipal.class.getResource("/img/img_fondo_principal_editado.jpg")));
		contentPane.add(lblNewLabel, BorderLayout.CENTER);
		
	}
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmReportes) {
			do_mntmReportes_actionPerformed(e);
		}
		if (e.getSource() == mntmSalir) {
			do_mntmSalir_actionPerformed(e);
		}
		if (e.getSource() == mntmAcercaDeTienda) {
			do_mntmAcercaDeTienda_actionPerformed(e);
		}
		if (e.getSource() == mntmRegistrar) {
			do_mntmRegistrar_actionPerformed(e);
		}
		if (e.getSource() == mntmVender) {
			do_mntmVender_actionPerformed(e);
		}
		if (e.getSource() == mntmProdcuctos) {
			do_mntmProdcuctos_actionPerformed(e);
		}
		if (e.getSource() == mntmClientes) {
			do_mntmClientes_actionPerformed(e);
		}
		if (e.getSource() == mntmVendedores) {
			do_mntmVendedores_actionPerformed(e);
		}
	}
	
	//ABRIR MANTENIMIENTO-------------------------------------------------------------------------------------------------
	protected void do_mntmVendedores_actionPerformed(ActionEvent e) {
		GUI_Mantenimiento_Vendedores guiMV = new GUI_Mantenimiento_Vendedores();
		guiMV.setVisible(true);
	}
	
	protected void do_mntmClientes_actionPerformed(ActionEvent e) {
		GUI_Mantenimiento_Clientes guiMC = new GUI_Mantenimiento_Clientes();
		guiMC.setVisible(true);
	}
	
	protected void do_mntmProdcuctos_actionPerformed(ActionEvent e) {
		GUI_Mantenimiento_Productos guiMP = new GUI_Mantenimiento_Productos();
		guiMP.setVisible(true);
	}
	
	
	
	//ABRIR VENTAS---------------------------------------------------------------------------------------------------------
	protected void do_mntmVender_actionPerformed(ActionEvent e) {
		GUI_Ventas guiV = new GUI_Ventas();
		guiV.setVisible(true);
	}
	
	
	protected void do_mntmReportes_actionPerformed(ActionEvent e) {
		GUI_Reportes2 guiR = new GUI_Reportes2();
		guiR.setVisible(true);
	}
	
	
	//ABRIR CUENTAS - REGISTRAR ------------------------------------------------------------------------------------------
	protected void do_mntmRegistrar_actionPerformed(ActionEvent e) {
		GUI_Register guiR = new GUI_Register();
		guiR.setVisible(true);
	}
	
	
	
	//ABRIR AYUDA O ACERCA DE TIENDA ----------------------------------------------------------------------------------------
	protected void do_mntmAcercaDeTienda_actionPerformed(ActionEvent e) {
		Gui_AcercaTienda acercaTienda = new Gui_AcercaTienda();
		acercaTienda.setVisible(true);
	}
	protected void do_mntmSalir_actionPerformed(ActionEvent e) {
		System.exit(0);
	}
	
}
