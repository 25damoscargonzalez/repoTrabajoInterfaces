package sportgonzalez;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class SportGonzalez extends JFrame {
		
	public SportGonzalez() {
		//Declarados antes
		
			//GestionSocios
			JPanel panelSocios = new JPanel();
		
		//Frame
		setTitle("SportMontessori - Óscar González");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new GridLayout(0,1));
		setSize(1000, 700);
		setResizable(false);
		setLocationRelativeTo(null);
		
		//Menu
		JMenuBar menuBar = new JMenuBar();
		JMenu menu = new JMenu("Archivo");
		
		JMenuItem itemGestionSocios = new JMenuItem("Gestion de socios");
		JMenuItem itemActividadesReservas = new JMenuItem("Actividades y reservas");
		JMenuItem itemGraficas = new JMenuItem("Graficas");
		JMenuItem itemOcupacion = new JMenuItem("Ocupacion");
		JMenuItem itemSalir = new JMenuItem("Salir");
		
		menuBar.add(menu);
		
		menu.add(itemGestionSocios);
		menu.add(itemActividadesReservas);
		menu.add(itemGraficas);
		menu.add(itemOcupacion);
		menu.add(itemSalir);
		
		setJMenuBar(menuBar);
		
		//TabbedPane
		JTabbedPane pestanas = new JTabbedPane();
		pestanas.addTab("Socios", panelSocios);
		pestanas.addTab("Actividades y reservas", new JPanel());
		pestanas.addTab("Gráficas", new JPanel());
		pestanas.addTab("Ocupación", new JPanel());
		add(pestanas);
		
		//VENTANA 1 --> GestionSocios
		//Formulario de datos
		panelSocios.setLayout(null);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(30, 30, 100, 25);
		panelSocios.add(lblNombre);
		JTextField txtNombre = new JTextField();
		txtNombre.setBounds(140, 30, 200, 25);
		panelSocios.add(txtNombre);

		JLabel lblApellidos = new JLabel("Apellidos:");
		lblApellidos.setBounds(30, 70, 100, 25);
		panelSocios.add(lblApellidos);
		JTextField txtApellidos = new JTextField();
		txtApellidos.setBounds(140, 70, 200, 25);
		panelSocios.add(txtApellidos);

		JLabel lblTelefono = new JLabel("Teléfono:");
		lblTelefono.setBounds(30, 110, 100, 25);
		panelSocios.add(lblTelefono);
		JTextField txtTelefono = new JTextField();
		txtTelefono.setBounds(140, 110, 200, 25);
		panelSocios.add(txtTelefono);

		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setBounds(30, 150, 100, 25);
		panelSocios.add(lblEdad);
		JTextField txtEdad = new JTextField();
		txtEdad.setBounds(140, 150, 200, 25);
		panelSocios.add(txtEdad);

		JLabel lblTipoCuota = new JLabel("Tipo de cuota:");
		lblTipoCuota.setBounds(30, 190, 100, 25);
		panelSocios.add(lblTipoCuota);
		JComboBox<String> cmbCuota = new JComboBox<>(new String[] { "Básica", "Completa", "Estudiante" });
		cmbCuota.setBounds(140, 190, 200, 25);
		panelSocios.add(cmbCuota);
		
		//Operaciones CRUD
		JButton btnAlta = new JButton("Dar de alta");
		btnAlta.setBounds(30, 240, 120, 30);
		panelSocios.add(btnAlta);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setBounds(30, 280, 120, 30);
		panelSocios.add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(30, 320, 120, 30);
		panelSocios.add(btnEliminar);	
		
		//Visualizacion
		String[] columnas = { "Nombre", "Apellidos", "Teléfono", "Edad", "Tipo de cuota" };

		DefaultTableModel dtm = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false; //las celdas no se pueden editar directamente
			}
		};

		JTable tablaSocios = new JTable(dtm);
		tablaSocios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); //seleccionar una fila a la vez

		JScrollPane scrollTabla = new JScrollPane(tablaSocios);
		scrollTabla.setBounds(380, 30, 580, 400);
		panelSocios.add(scrollTabla);
		
	}

	public static void main(String[] args) {
		SportGonzalez ventana = new SportGonzalez();
		ventana.setVisible(true);

	}

}
