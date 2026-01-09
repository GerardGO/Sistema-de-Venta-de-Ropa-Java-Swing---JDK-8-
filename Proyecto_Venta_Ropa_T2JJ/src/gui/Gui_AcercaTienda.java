package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Color;

public class Gui_AcercaTienda extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblTienda;
	private JLabel lblAutores;
	private JLabel lblGerardGuardales;
	private JButton btnCerrar;
	private JLabel lblProgramaUtilizado;
	private JLabel lblEclipseMarsJee;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Gui_AcercaTienda dialog = new Gui_AcercaTienda();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Gui_AcercaTienda() {
		setTitle("Acerca de Tienda");
		setBounds(100, 100, 461, 402);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.windowBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblTienda = new JLabel("Tienda 1.0");
		lblTienda.setForeground(SystemColor.textHighlightText);
		lblTienda.setHorizontalAlignment(SwingConstants.CENTER);
		lblTienda.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTienda.setBounds(154, 11, 123, 35);
		contentPanel.add(lblTienda);
		
		lblAutores = new JLabel("Autor");
		lblAutores.setForeground(SystemColor.textHighlightText);
		lblAutores.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblAutores.setHorizontalAlignment(SwingConstants.CENTER);
		lblAutores.setBounds(180, 57, 83, 25);
		contentPanel.add(lblAutores);
		
		lblGerardGuardales = new JLabel("Gerard Alonso Guardales Orellana");
		lblGerardGuardales.setForeground(SystemColor.textHighlightText);
		lblGerardGuardales.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblGerardGuardales.setHorizontalAlignment(SwingConstants.CENTER);
		lblGerardGuardales.setBounds(52, 82, 340, 25);
		contentPanel.add(lblGerardGuardales);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(174, 306, 89, 23);
		contentPanel.add(btnCerrar);
		
		lblProgramaUtilizado = new JLabel("Programa Utilizado");
		lblProgramaUtilizado.setForeground(SystemColor.textHighlightText);
		lblProgramaUtilizado.setHorizontalAlignment(SwingConstants.CENTER);
		lblProgramaUtilizado.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblProgramaUtilizado.setBounds(134, 221, 170, 25);
		contentPanel.add(lblProgramaUtilizado);
		
		lblEclipseMarsJee = new JLabel("Eclipse Mars JEE - JDK 8 (v.361)");
		lblEclipseMarsJee.setForeground(SystemColor.window);
		lblEclipseMarsJee.setHorizontalAlignment(SwingConstants.CENTER);
		lblEclipseMarsJee.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblEclipseMarsJee.setBounds(115, 257, 210, 25);
		contentPanel.add(lblEclipseMarsJee);
		
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(arg0);
		}
	}
	protected void actionPerformedBtnCerrar(ActionEvent arg0) {
		dispose();
	}
}
