package sportgonzalez;

import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.table.DefaultTableModel;

public class SportGonzalez extends JFrame {
		
	public SportGonzalez() {
		//Declarados antes		
		//DTM SOCIOS
		String[] columnas = { "Nombre", "Apellidos", "Telefono", "Edad", "Tipo de cuota" };

		DefaultTableModel dtmSocios = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};		
		
		//DTM RESERVAS
		String[] colReservas = { "Socio", "Actividad", "Dia", "Plazas" };
		DefaultTableModel dtmReservas = new DefaultTableModel(colReservas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};
		
			//V1 - GestionSocios
			PanelSocios panelSocios = new PanelSocios(dtmSocios);
			
			//V2 - ActividadesReservas
			PanelReservas panelReservas = new PanelReservas(dtmSocios, dtmReservas);
			
			//V3 - Graficas
			PanelGraficas panelGraficas = new PanelGraficas(dtmReservas);
			
			//V4 - Ocupaci�n
			PanelOcupacion panelOcupacion = new PanelOcupacion();
		
		//Frame
		setTitle("SportMontessori - Oscar Gonzalez");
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
		pestanas.addTab("Graficas", panelGraficas);
		pestanas.addTab("Ocupacion", panelOcupacion);
		add(pestanas);
	
		// Eventos del menu
		itemGestionSocios.addActionListener(e -> pestanas.setSelectedIndex(0));
		itemActividadesReservas.addActionListener(e -> pestanas.setSelectedIndex(1));
		itemGraficas.addActionListener(e -> pestanas.setSelectedIndex(2));
		itemOcupacion.addActionListener(e -> pestanas.setSelectedIndex(3));
		itemSalir.addActionListener(e -> System.exit(0));
		
	}

	public static void main(String[] args) {
		SportGonzalez ventana = new SportGonzalez();
		ventana.setVisible(true);

	}

}