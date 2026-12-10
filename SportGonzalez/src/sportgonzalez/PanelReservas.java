package sportgonzalez;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;

public class PanelReservas extends JPanel {
	
	private DefaultTableModel dtmSocios;
	private DefaultTableModel dtmActividades;
	
	public PanelReservas(DefaultTableModel dtmSocios) {
		
		this.dtmSocios = dtmSocios;
		
		//VENTANA 2 --> Actividades y Reservas

		//2.1 Catalogo de actividades
		setLayout(null);
		
		JLabel lblCatalogo = new JLabel("Catalogo de actividades");
		lblCatalogo.setBounds(30, 10, 300, 20);
		add(lblCatalogo);

		String[] colActividades = { "Actividad", "Aforo maximo", "Reservadas", "Libres" };
		dtmActividades = new DefaultTableModel(colActividades, 0) {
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

		JLabel lblDia = new JLabel("Dia:");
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

		String[] colReservas = { "Socio", "Actividad", "Dia", "Plazas" };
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
		
		//Cada vez que cambie la tabla de socios, se rellena de nuevo el combo
		dtmSocios.addTableModelListener(new TableModelListener() {
			@Override
			public void tableChanged(TableModelEvent e) {
				cmbSocio.removeAllItems(); //vaciar el combo antes de rellenarlo
				
				for (int i = 0; i < dtmSocios.getRowCount(); i++) {
					cmbSocio.addItem(dtmSocios.getValueAt(i, 0) + " " + dtmSocios.getValueAt(i, 1)); //Nombre y apellidos
				}
			}
		});
		
		//2.4 Eventos
		btnReservar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (cmbSocio.getSelectedItem() == null) {
					Util.error("Selecciona un socio antes de realizar una reserva");
					return;
				}

				String socio = cmbSocio.getSelectedItem().toString();
				String actividad = cmbActividad.getSelectedItem().toString();
				String dia = cmbDia.getSelectedItem().toString();
				int plazas = (Integer) spnPlazas.getValue();

				int filaActividad = buscarFilaActividad(actividad);
				if (filaActividad == -1) {
					Util.error("No se ha encontrado la actividad seleccionada");
					return;
				}

				int aforoMaximo = Integer.parseInt(dtmActividades.getValueAt(filaActividad, 1).toString());
				int reservadasActuales = Integer.parseInt(dtmActividades.getValueAt(filaActividad, 2).toString());
				int libresActuales = Integer.parseInt(dtmActividades.getValueAt(filaActividad, 3).toString());

				//Control de aforo
				if (plazas > libresActuales) {
					Util.error("No hay suficientes plazas libres en " + actividad
							+ ", Plazas disponibles: " + libresActuales);
					return;
				}

				int nuevasReservadas = reservadasActuales + plazas;
				int nuevasLibres = aforoMaximo - nuevasReservadas;

				//Actualizar catalogo de actividades
				dtmActividades.setValueAt(nuevasReservadas, filaActividad, 2);
				dtmActividades.setValueAt(nuevasLibres, filaActividad, 3);

				//Registrar reserva en dtmReservas
				dtmReservas.addRow(new Object[] {socio, actividad, dia, plazas});

				spnPlazas.setValue(1);
			}
		});
		
		btnCancelar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int filaReserva = tablaReservas.getSelectedRow();

				if (filaReserva == -1) {
					Util.error("Selecciona la reserva que quieres cancelar");
					return;
				}

				String socio = dtmReservas.getValueAt(filaReserva, 0).toString();
				String actividad = dtmReservas.getValueAt(filaReserva, 1).toString();
				String dia = dtmReservas.getValueAt(filaReserva, 2).toString();
				int plazasReservadas = Integer.parseInt(dtmReservas.getValueAt(filaReserva, 3).toString());

				int opcion = Util.confirmar("¿Cancelar la reserva de " + socio + " en " + actividad
						+ " (" + dia + ", " + plazasReservadas + " plazas)?", "Confirmar cancelacion");

				if (opcion != JOptionPane.YES_OPTION) {
					return;
				}

				int filaActividad = buscarFilaActividad(actividad);
				if (filaActividad != -1) {
					int aforoMaximo = Integer.parseInt(dtmActividades.getValueAt(filaActividad, 1).toString());
					int reservadasActuales = Integer.parseInt(dtmActividades.getValueAt(filaActividad, 2).toString());

					int nuevasReservadas = Math.max(0, reservadasActuales - plazasReservadas);
					int nuevasLibres = aforoMaximo - nuevasReservadas;

					dtmActividades.setValueAt(nuevasReservadas, filaActividad, 2);
					dtmActividades.setValueAt(nuevasLibres, filaActividad, 3);
				}

				dtmReservas.removeRow(filaReserva);
				tablaReservas.clearSelection();
			}
		});
		
	}
	
	//2.5 Acciones
	private int buscarFilaActividad(String nombreActividad) {
		for (int i = 0; i < dtmActividades.getRowCount(); i++) {
			if (dtmActividades.getValueAt(i, 0).toString().equals(nombreActividad)) {
				return i;
			}
		}
		return -1;
	}
	
	
}