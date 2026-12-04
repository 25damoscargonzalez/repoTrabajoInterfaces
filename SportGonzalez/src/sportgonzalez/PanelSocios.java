package sportgonzalez;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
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

		JLabel lblTelefono = new JLabel("Teléfono:");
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
		cmbCuota = new JComboBox<>(new String[] { "Básica", "Completa", "Estudiante" });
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
		String[] columnas = { "Nombre", "Apellidos", "Teléfono", "Edad", "Tipo de cuota" };

		dtmSocios = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false; //las celdas no se pueden editar directamente
			}
		};

		tablaSocios = new JTable(dtmSocios);
		tablaSocios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); //seleccionar una fila a la vez

		JScrollPane scrollTabla = new JScrollPane(tablaSocios);
		scrollTabla.setBounds(380, 30, 580, 400);
		add(scrollTabla);
		
				
	}
	
	//1.4 Acciones
	
	//Dar de alta
	private void darDeAlta() {
		
	}
	
	//Modificar
	private void modificar() {
		
	}
	

	//Eliminar
	private void eliminar() {
		
	}

	
	//Comprobar que esten todos los datos del formulario rellenados
	private void socioEstaRellenado() {
		
	}
	
	

	//Limpiar
	private void limpiar() {
		txtNombre.setText("");
		txtApellidos.setText("");
		txtTelefono.setText("");
		txtEdad.setText("");
		cmbCuota.setSelectedIndex(0);				
	}
	

	//Cargar datos en el formulario al seleccionar una fila 
	
	
}