package sportgonzalez;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

public class PanelReservas extends JPanel {

	public PanelReservas() {
		
		//VENTANA 2 --> Actividades y Reservas

		//2.1 Catalogo de actividades
		setLayout(null);
		
		JLabel lblCatalogo = new JLabel("Catalogo de actividades");
		lblCatalogo.setBounds(30, 10, 300, 20);
		add(lblCatalogo);

		String[] colActividades = { "Actividad", "Aforo maximo", "Reservadas", "Libres" };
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
		add(scrollActividades);

		//2.2 Formulario de reserva
		JLabel lblNuevaReserva = new JLabel("Nueva reserva");
		lblNuevaReserva.setBounds(30, 200, 300, 20);
		add(lblNuevaReserva);

		JLabel lblSocio = new JLabel("Socio:");
		lblSocio.setBounds(30, 230, 60, 25);
		add(lblSocio);
		JComboBox<String> cmbSocio = new JComboBox<>();
		cmbSocio.setBounds(90, 230, 200, 25);
		add(cmbSocio);

		JLabel lblActividad = new JLabel("Actividad:");
		lblActividad.setBounds(310, 230, 70, 25);
		add(lblActividad);
		JComboBox<String> cmbActividad = new JComboBox<>();
		for (int i = 0; i < dtmActividades.getRowCount(); i++) {
			cmbActividad.addItem((String) dtmActividades.getValueAt(i, 0));
		}
		cmbActividad.setBounds(385, 230, 150, 25);
		add(cmbActividad);

		JLabel lblDia = new JLabel("D�a:");
		lblDia.setBounds(555, 230, 30, 25);
		add(lblDia);
		JComboBox<String> cmbDia = new JComboBox<>(
				new String[] { "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo" });
		cmbDia.setBounds(590, 230, 110, 25);
		add(cmbDia);

		JLabel lblPlazas = new JLabel("Plazas:");
		lblPlazas.setBounds(720, 230, 50, 25);
		add(lblPlazas);
		JSpinner spnPlazas = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
		spnPlazas.setBounds(775, 230, 60, 25);
		add(spnPlazas);

		JButton btnReservar = new JButton("Reservar");
		btnReservar.setBounds(850, 228, 110, 30);
		add(btnReservar);

		//2.3 Tabla de reservas realizadas
		JLabel lblReservas = new JLabel("Reservas realizadas");
		lblReservas.setBounds(30, 280, 300, 20);
		add(lblReservas);

		String[] colReservas = { "Socio", "Actividad", "D�a", "Plazas" };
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
		add(scrollReservas);

		JButton btnCancelar = new JButton("Cancelar reserva seleccionada");
		btnCancelar.setBounds(30, 545, 220, 30);
		add(btnCancelar);
	}
}