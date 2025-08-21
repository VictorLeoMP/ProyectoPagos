package com.example.Proyecto;
import java.awt.EventQueue;    
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.JSpinner;
import javax.swing.JList;
import javax.swing.AbstractListModel;

public class PantallaPago {

	private JFrame frame;
	private JTextField txtID_pago;
	private JTextField txtID_solicitud;
	private JTextField txtMonto;
	private JTextField txtFecha;
	private JTextField txtMetodo_Pago;
	private JTextField txtUrl;
	
	

	
	/**
	 * Launch the application.
	 */
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaPago window = new PantallaPago();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public PantallaPago() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(186, 231, 248));
		frame.getContentPane().setForeground(new Color(186, 231, 248));
		frame.setBounds(100, 100, 330, 245);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblNewLabel = new JLabel("ID_pago");
		lblNewLabel.setBounds(10, 21, 74, 14);
		frame.getContentPane().add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("ID_solicitud");
		lblNewLabel_1.setBounds(10, 46, 74, 14);
		frame.getContentPane().add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Monto");
		lblNewLabel_2.setBounds(170, 21, 46, 14);
		frame.getContentPane().add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Fecha");
		lblNewLabel_3.setBounds(170, 46, 63, 14);
		frame.getContentPane().add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("url");
		lblNewLabel_4.setBounds(170, 70, 63, 14);
		frame.getContentPane().add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("M.Pago");
		lblNewLabel_5.setBounds(10, 70, 63, 14);
		frame.getContentPane().add(lblNewLabel_5);
		
		txtID_pago  = new JTextField();
		txtID_pago.setBackground(new Color(219, 159, 234));
		txtID_pago .setBounds(80, 18, 86, 20);
		frame.getContentPane().add(txtID_pago);
		txtID_pago.setColumns(10);

		txtID_solicitud = new JTextField();
		txtID_solicitud.setBackground(new Color(219, 159, 234));
		txtID_solicitud.setBounds(80, 43, 86, 20);
		frame.getContentPane().add(txtID_solicitud);
		txtID_solicitud.setColumns(10);
		
		txtMetodo_Pago = new JTextField();
		txtMetodo_Pago.setBackground(new Color(219, 159, 234));
		txtMetodo_Pago.setBounds(80, 73, 86, 20);
		frame.getContentPane().add(txtMetodo_Pago);
		txtMetodo_Pago.setColumns(10);

		txtMonto = new JTextField();
		txtMonto.setBackground(new Color(219, 159, 234));
		txtMonto.setBounds(210, 18, 86, 20);
		frame.getContentPane().add(txtMonto);
		txtMonto.setColumns(10);

		txtFecha = new JTextField();
		txtFecha.setBackground(new Color(219, 159, 234));
		txtFecha.setBounds(210, 43, 86, 20);
		frame.getContentPane().add(txtFecha);
		txtFecha.setColumns(10);
		

		txtUrl = new JTextField();
		txtUrl.setBackground(new Color(219, 159, 234));
		txtUrl.setBounds(210, 70, 86, 20);
		frame.getContentPane().add(txtUrl);
		txtUrl.setColumns(10);
		
		
		
		
		
		
		JButton btnProdu = new JButton("Regresar");
		btnProdu.setBackground(new Color(219, 159, 234));
		btnProdu.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        //PantallaProdu nueva = new PantallaProdu();
		        //nueva.mostrar();
		    }
		});
		btnProdu.setBounds(109, 171, 110, 23);
		frame.getContentPane().add(btnProdu);
				
		JButton btnConsulta = new JButton("Consultar");
		btnConsulta.setBackground(new Color(219, 159, 234));
		btnConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int ID_pago= Integer.parseInt(JOptionPane.showInputDialog(frame, "Ingrese el ID del pago a verificar:"));

				if (ID_pago >0) {

					Pago datos = new Pago();
					datos.setID_pago(ID_pago);

					if (datos.Consultapago()) {
						txtID_pago.setText(String.valueOf(datos.getID_pago()));
						txtID_solicitud.setText(String.valueOf(datos.getID_solicitud()));
						txtMonto.setText(String.valueOf(datos.getMonto()));
						txtFecha.setText(datos.getFecha());
						txtMetodo_Pago.setText(datos.getMetodo_Pago());
						txtUrl.setText(datos.getUrl());
						
						JOptionPane.showMessageDialog(frame, "Pago cargado correctamente");
					} else {
						JOptionPane.showMessageDialog(frame, "No se encontró el Pago " + ID_pago, "Error",
								JOptionPane.ERROR_MESSAGE);
					}

				}
			
			}
		});

		btnConsulta.setBounds(109, 101, 89, 23);
		frame.getContentPane().add(btnConsulta);

		JButton btnIngresar = new JButton("Ingresar");
		btnIngresar.setBackground(new Color(219, 159, 234));
		btnIngresar.setForeground(new Color(0, 0, 0));
		btnIngresar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int ID_pago = Integer.parseInt(txtID_pago.getText());
				int ID_solicitud = Integer.parseInt(txtID_solicitud.getText());
				int Monto = Integer.parseInt(txtMonto.getText());
				String Fecha = txtFecha.getText();
				String Metodo_Pago = txtMetodo_Pago.getText();
				String Url = txtUrl.getText();
				
				if (ID_pago < 0 || ID_solicitud < 0 || Monto < 0 || Fecha.isEmpty()|| Metodo_Pago.isEmpty()|| Url.isEmpty() ) {
					JOptionPane.showMessageDialog(frame, "Los campos no deben ir vacios porfa");
					return;
				}
				
				Pago insertar = new Pago();

				insertar.setID_pago(ID_pago);
				insertar.setID_solicitud(ID_solicitud);
				insertar.setMonto(Monto);
				insertar.setFecha(Fecha);
				insertar.setMetodo_Pago(Metodo_Pago);
				insertar.setUrl(Url);


				System.out.println("Intentando guardar :" + ID_pago + "," + ID_solicitud + "," + Monto + "," + Fecha + "," + Metodo_Pago + "," + Url);

				if (insertar.Ingresapago()) {
					JOptionPane.showMessageDialog(frame, "Pago registrado correctamente");
				} else {
					JOptionPane.showMessageDialog(frame, "No se pudo guardar el pago.");
				}

			}
		});
		btnIngresar.setBounds(10, 101, 89, 23);
		frame.getContentPane().add(btnIngresar);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setBackground(new Color(219, 159, 234));
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int ID_pago= Integer.parseInt(JOptionPane.showInputDialog(frame, "Ingrese el Index del Pago"));

				if (ID_pago >0) {

					Pago datos = new Pago();
					datos.setID_pago(ID_pago);

					if (datos.Modificapago()) {
						txtID_pago.setText(String.valueOf(datos.getID_pago()));
						txtID_solicitud.setText(String.valueOf(datos.getID_solicitud()));
						txtMonto.setText(String.valueOf(datos.getMonto()));
						txtFecha.setText(datos.getFecha());
						txtMetodo_Pago.setText(datos.getMetodo_Pago());
						txtUrl.setText(datos.getUrl());
						
						JOptionPane.showMessageDialog(frame, "Pedido cargado correctamente. Puedes actualizar");
					} else {
						JOptionPane.showMessageDialog(frame, "No se encontró el pedido " + ID_pago, "Error",
								JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		});
		btnModificar.setBounds(10, 137, 89, 23);
		frame.getContentPane().add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setBackground(new Color(219, 159, 234));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int ID_Pago= Integer.parseInt(JOptionPane.showInputDialog(frame, "Ingrese el index del pago:"));

				if (ID_Pago >0) {

					Pago datos = new Pago();
					datos.setID_pago(ID_Pago);

					if (datos.Eliminapago()) {

						JOptionPane.showMessageDialog(frame, "Pago eliminado correctamente");
					} else {
						JOptionPane.showMessageDialog(frame, "No se encontró " + ID_Pago, "Error",
								JOptionPane.ERROR_MESSAGE);
					}

				}

			}
		});
		btnEliminar.setBounds(208, 101, 89, 23);
		frame.getContentPane().add(btnEliminar);

		JButton btnLimpiar = new JButton("Limpiar \r\n");
		btnLimpiar.setBackground(new Color(219, 159, 234));
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				txtID_pago.setText("");
				txtID_solicitud.setText("");
				txtMonto.setText("");
				txtFecha.setText("");
				txtMetodo_Pago.setText("");
				txtUrl.setText("");
				
	
			}
		});
		btnLimpiar.setBounds(208, 137, 89, 20);
		frame.getContentPane().add(btnLimpiar);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBackground(new Color(219, 159, 234));
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int ID_pago = Integer.parseInt(txtID_pago.getText());
				int ID_solicitud = Integer.parseInt(txtID_solicitud.getText());
				int Monto = Integer.parseInt(txtMonto.getText());
				String Fecha = txtFecha.getText();
				String Metodo_Pago = txtMetodo_Pago.getText();
				String Url = txtUrl.getText();				

				Pago actualizar = new Pago();
				actualizar.setID_pago(ID_pago);
				actualizar.setID_solicitud(ID_solicitud);
				actualizar.setMonto(Monto);
				actualizar.setFecha(Fecha);
				actualizar.setMetodo_Pago(Metodo_Pago);
				actualizar.setUrl(Url);


				if (ID_pago < 0 || ID_solicitud < 0 || Monto < 0 || Fecha.isEmpty()|| Metodo_Pago.isEmpty()|| Url.isEmpty() ) {
					JOptionPane.showMessageDialog(frame, "Debe llenar todos los campos", "Error",
							JOptionPane.ERROR_MESSAGE);
					return;
				} else {
					if (actualizar.Modificapago()) {
						JOptionPane.showMessageDialog(frame, "Datos modificados con éxito");

					} else {
						JOptionPane.showMessageDialog(frame, "No se pudo modificar el registro");
					}
				}
			}
		});
		btnGuardar.setBounds(109, 137, 89, 23);
		frame.getContentPane().add(btnGuardar);
		
		
	}
}