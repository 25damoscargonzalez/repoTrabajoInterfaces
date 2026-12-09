package sportgonzalez;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class PanelSocios extends JPanel {
	
	private JTextField txtNombre, txtApellidos, txtTelefono, txtEdad;
	private JComboBox<String> cmbCuota;
	private DefaultTableModel dtmSocios;
	private JTable tablaSocios;

	public PanelSocios() {
		
		//VENTANA 1 --> GestionSocios
		
		//1.1 Formulario de datos
		setLayout(null);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(30, 30, 100, 25);
		add(lblNombre);
		txtNombre = new JTextField();
		txtNombre.setBounds(140, 30, 200, 25);
		add(txtNombre);

		JLabel lblApellidos = new JLabel("Apellidos:");
		lblApellidos.setBounds(30, 70, 100, 25);
		add(lblApellidos);
		txtApellidos = new JTextField();
		txtApellidos.setBounds(140, 70, 200, 25);
		add(txtApellidos);

		JLabel lblTelefono = new JLabel("Telefono:");
		lblTelefono.setBounds(30, 110, 100, 25);
		add(lblTelefono);
		txtTelefono = new JTextField();
		txtTelefono.setBounds(140, 110, 200, 25);
		add(txtTelefono);

		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setBounds(30, 150, 100, 25);
		add(lblEdad);
		txtEdad = new JTextField();
		txtEdad.setBounds(140, 150, 200, 25);
		add(txtEdad);

		JLabel lblTipoCuota = new JLabel("Tipo de cuota:");
		lblTipoCuota.setBounds(30, 190, 100, 25);
		add(lblTipoCuota);
		cmbCuota = new JComboBox<>(new String[] { "Basica", "Completa", "Estudiante" });
		cmbCuota.setBounds(140, 190, 200, 25);
		add(cmbCuota);
		
		//1.2 Operaciones CRUD
		JButton btnAlta = new JButton("Dar de alta");
		btnAlta.setBounds(30, 240, 120, 30);
		add(btnAlta);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setBounds(30, 280, 120, 30);
		add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(30, 320, 120, 30);
		add(btnEliminar);	
		
		//1.3 Visualizacion
		String[] columnas = { "Nombre", "Apellidos", "Telefono", "Edad", "Tipo de cuota" };

		dtmSocios = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false; //las celdas no se pueden editar directamente
			}
		};

		tablaSocios = new JTable(dtmSocios);
		tablaSocios.setRowHeight(25);
		tablaSocios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); //seleccionar una fila a la vez
		tablaSocios.getTableHeader().setReorderingAllowed(false); //no cambiar el orden de las columnas

		JScrollPane scrollTabla = new JScrollPane(tablaSocios);
		scrollTabla.setBounds(380, 30, 580, 400);
		add(scrollTabla);
		
		//1.4 Eventos
		btnAlta.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (!socioEstaRellenado()) {
					return;
				}
				if (socioDuplicado(-1)) {
					return;
				}
				dtmSocios.addRow(new Object[] { txtNombre.getText().trim(), txtApellidos.getText().trim(),
						txtTelefono.getText().trim(), Integer.parseInt(txtEdad.getText().trim()),
						cmbCuota.getSelectedItem() });
				limpiar();
			}
		});
		
		btnModificar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int fila = tablaSocios.getSelectedRow();
				
				if (fila == -1) {
					Util.error("Selecciona el socio que quieres modificar.");
					return;
				}
				if (!socioEstaRellenado()) {
					return;
				}
				if (socioDuplicado(fila)) {
					return;
				}
				dtmSocios.setValueAt(txtNombre.getText().trim(), fila, 0);
				dtmSocios.setValueAt(txtApellidos.getText().trim(), fila, 1);
				dtmSocios.setValueAt(txtTelefono.getText().trim(), fila, 2);
				dtmSocios.setValueAt(Integer.parseInt(txtEdad.getText().trim()), fila, 3);
				dtmSocios.setValueAt(cmbCuota.getSelectedItem(), fila, 4);
				limpiar();
			}
		});
		
		btnEliminar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int fila = tablaSocios.getSelectedRow();
				
				if (fila == -1) {
					Util.error("Selecciona el socio que quieres eliminar.");
					return;
				}
				
				String nombre = dtmSocios.getValueAt(fila, 0).toString();
				
				int opcion = Util.confirmar("Quieres eliminar a " + nombre + "?",
						"Confirmar eliminacion");
				
				if (opcion == JOptionPane.YES_OPTION) {
					dtmSocios.removeRow(fila);
					limpiar();
				}
			}
		});
		
		//Seleccion de filas
		tablaSocios.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					cargarDatosFormulario();
				}
			}
		});
				
	}
	
	//1.5 Acciones
	
	//Comprobar que esten todos los datos del formulario rellenados
	private boolean socioEstaRellenado() {
		if (txtNombre.getText().trim().isEmpty() || txtApellidos.getText().trim().isEmpty()
				|| txtTelefono.getText().trim().isEmpty() || txtEdad.getText().trim().isEmpty()) {
			Util.error("Faltan datos por rellenar.");
			return false;
		}
		
		int edad;
		
		try {
			edad = Integer.parseInt(txtEdad.getText().trim());
		} catch (NumberFormatException ex) {
			Util.error("La edad debe ser un numero.");
			return false;
		}
		if (edad < 1 || edad > 120) {
			Util.error("La edad no es valida.");
			return false;
		}
		return true;
	}
	
	//Comprobar duplicados por mismo telefono o por el mismo nombre
	private boolean socioDuplicado(int filaIgnorar) {
		String telefono = txtTelefono.getText().trim();
		String completo = txtNombre.getText().trim() + " " + txtApellidos.getText().trim();
		
		for (int i = 0; i < dtmSocios.getRowCount(); i++) {
			if (i != filaIgnorar) {
				
				String telefonoTabla = dtmSocios.getValueAt(i, 2).toString();
				String completoTabla = dtmSocios.getValueAt(i, 0) + " " + dtmSocios.getValueAt(i, 1);
				
				if (telefonoTabla.equals(telefono) || completoTabla.equalsIgnoreCase(completo)) {
					Util.error("Ya existe un socio con ese telefono o con ese nombre.");
					return true;
				}
			}
		}
		return false;
	}

	//Limpiar
	private void limpiar() {
		tablaSocios.clearSelection();
		
		txtNombre.setText("");
		txtApellidos.setText("");
		txtTelefono.setText("");
		txtEdad.setText("");
		cmbCuota.setSelectedIndex(0);
		txtNombre.requestFocusInWindow();
	}

	//Cargar datos en el formulario al seleccionar una fila 
	private void cargarDatosFormulario() {
		int fila = tablaSocios.getSelectedRow();
		
		//si no hay ninguna fila seleccionada
		if (fila == -1) {
			return;
		}
		
		txtNombre.setText(dtmSocios.getValueAt(fila, 0).toString());
		txtApellidos.setText(dtmSocios.getValueAt(fila, 1).toString());
		txtTelefono.setText(dtmSocios.getValueAt(fila, 2).toString());
		txtEdad.setText(dtmSocios.getValueAt(fila, 3).toString());
		cmbCuota.setSelectedItem(dtmSocios.getValueAt(fila, 4));
	}
	
}