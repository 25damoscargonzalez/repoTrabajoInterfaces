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
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

public class SportGonzalez extends JFrame {
		
	public SportGonzalez() {
		//Declarados antes
		
			//V1 - GestionSocios
			JPanel panelSocios = new JPanel();
			
			//V2 - ActividadesReservas
			JPanel panelReservas = new JPanel();
			
			//V3 - Graficas
			JPanel panelGraficas = new JPanel();
			
			//V4 - Ocupación
			JPanel panelOcupacion = new JPanel();
		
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
		pestanas.addTab("Actividades y reservas", panelReservas);
		pestanas.addTab("Gráficas", panelGraficas);
		pestanas.addTab("Ocupación", panelOcupacion);
		add(pestanas);
		
		//VENTANA 1 --> GestionSocios
		//1.1 Formulario de datos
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
		
		//1.2 Operaciones CRUD
		JButton btnAlta = new JButton("Dar de alta");
		btnAlta.setBounds(30, 240, 120, 30);
		panelSocios.add(btnAlta);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setBounds(30, 280, 120, 30);
		panelSocios.add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(30, 320, 120, 30);
		panelSocios.add(btnEliminar);	
		
		//1.3 Visualizacion
		String[] columnas = { "Nombre", "Apellidos", "Teléfono", "Edad", "Tipo de cuota" };

		DefaultTableModel dtmSocios = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false; //las celdas no se pueden editar directamente
			}
		};

		JTable tablaSocios = new JTable(dtmSocios);
		tablaSocios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); //seleccionar una fila a la vez

		JScrollPane scrollTabla = new JScrollPane(tablaSocios);
		scrollTabla.setBounds(380, 30, 580, 400);
		panelSocios.add(scrollTabla);
		
		//VENTANA 2 --> Actividades y Reservas
		panelReservas.setLayout(null);

		//2.1 Catalogo de actividades
		JLabel lblCatalogo = new JLabel("Catálogo de actividades");
		lblCatalogo.setBounds(30, 10, 300, 20);
		panelReservas.add(lblCatalogo);

		String[] colActividades = { "Actividad", "Aforo máximo", "Reservadas", "Libres" };
		DefaultTableModel dtmActividades = new DefaultTableModel(colActividades, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};
		
		dtmActividades.addRow(new Object[] { "Yoga", 20, 0, 20 });
		dtmActividades.addRow(new Object[] { "Spinning", 15, 0, 15 });
		dtmActividades.addRow(new Object[] { "Pilates", 10, 0, 10 });
		dtmActividades.addRow(new Object[] { "CrossFit", 12, 0, 12 });

		JTable tablaActividades = new JTable(dtmActividades);
		JScrollPane scrollActividades = new JScrollPane(tablaActividades);
		scrollActividades.setBounds(30, 35, 930, 150);
		panelReservas.add(scrollActividades);

		//2.2 Formulario de reserva
		JLabel lblNuevaReserva = new JLabel("Nueva reserva");
		lblNuevaReserva.setBounds(30, 200, 300, 20);
		panelReservas.add(lblNuevaReserva);

		JLabel lblSocio = new JLabel("Socio:");
		lblSocio.setBounds(30, 230, 60, 25);
		panelReservas.add(lblSocio);
		JComboBox<String> cmbSocio = new JComboBox<>();
		cmbSocio.setBounds(90, 230, 200, 25);
		panelReservas.add(cmbSocio);

		JLabel lblActividad = new JLabel("Actividad:");
		lblActividad.setBounds(310, 230, 70, 25);
		panelReservas.add(lblActividad);
		JComboBox<String> cmbActividad = new JComboBox<>();
		for (int i = 0; i < dtmActividades.getRowCount(); i++) {
			cmbActividad.addItem((String) dtmActividades.getValueAt(i, 0));
		}
		cmbActividad.setBounds(385, 230, 150, 25);
		panelReservas.add(cmbActividad);

		JLabel lblDia = new JLabel("Día:");
		lblDia.setBounds(555, 230, 30, 25);
		panelReservas.add(lblDia);
		JComboBox<String> cmbDia = new JComboBox<>(
				new String[] { "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo" });
		cmbDia.setBounds(590, 230, 110, 25);
		panelReservas.add(cmbDia);

		JLabel lblPlazas = new JLabel("Plazas:");
		lblPlazas.setBounds(720, 230, 50, 25);
		panelReservas.add(lblPlazas);
		JSpinner spnPlazas = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
		spnPlazas.setBounds(775, 230, 60, 25);
		panelReservas.add(spnPlazas);

		JButton btnReservar = new JButton("Reservar");
		btnReservar.setBounds(850, 228, 110, 30);
		panelReservas.add(btnReservar);

		//2.3 Tabla de reservas realizadas
		JLabel lblReservas = new JLabel("Reservas realizadas");
		lblReservas.setBounds(30, 280, 300, 20);
		panelReservas.add(lblReservas);

		String[] colReservas = { "Socio", "Actividad", "Día", "Plazas" };
		DefaultTableModel dtmReservas = new DefaultTableModel(colReservas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};
		
		JTable tablaReservas = new JTable(dtmReservas);
		tablaReservas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		JScrollPane scrollReservas = new JScrollPane(tablaReservas);
		scrollReservas.setBounds(30, 305, 930, 230);
		panelReservas.add(scrollReservas);

		JButton btnCancelar = new JButton("Cancelar reserva seleccionada");
		btnCancelar.setBounds(30, 545, 220, 30);
		panelReservas.add(btnCancelar);
		
		//VENTANA 3 --> Graficas
		
		
		//VENTANA 4 --> Ocupacion
		
		
		
		
	}

	public static void main(String[] args) {
		SportGonzalez ventana = new SportGonzalez();
		ventana.setVisible(true);

	}

}
