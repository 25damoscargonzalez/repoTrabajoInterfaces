package sportgonzalez;

import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class SportGonzalez extends JFrame {
		
	public SportGonzalez() {
		//Declarados antes
		
			//V1 - GestionSocios
			PanelSocios panelSocios = new PanelSocios();
			
			//V2 - ActividadesReservas
			PanelReservas panelReservas = new PanelReservas();
			
			//V3 - Graficas
			PanelGraficas panelGraficas = new PanelGraficas();
			
			//V4 - Ocupación
			PanelOcupacion panelOcupacion = new PanelOcupacion();
		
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
	
		
		
	}

	public static void main(String[] args) {
		SportGonzalez ventana = new SportGonzalez();
		ventana.setVisible(true);

	}

}