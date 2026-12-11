package sportgonzalez;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;

public class PanelGraficas extends JPanel {

	private DefaultTableModel dtmReservas;

	public PanelGraficas(DefaultTableModel dtmReservas) {
		
		this.dtmReservas = dtmReservas;
		
		//VENTANA 3 --> Graficas
		setBackground(Color.WHITE);
		
		//al registrar o eliminar una reserva, se actualiza con datos actuales
		dtmReservas.addTableModelListener(new TableModelListener() {
			@Override
			public void tableChanged(TableModelEvent e) {
				repaint();
			}
		});
	}
	
	//	DTM RESERVAS
	// 		0		  1			2		3
	//	  Socio   Actividad    Dia	  Plazas
	
	//3.1 Grafico personalizado
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D) g;
		
		//Sumar las plazas reservadas de cada actividad
		String[] nombres = new String[dtmReservas.getRowCount()];
		int[] totales = new int[dtmReservas.getRowCount()];
		int numActivDist = 0; //numero de actividades distintas
		
		for (int i = 0; i < dtmReservas.getRowCount(); i++) {
			String actividad = dtmReservas.getValueAt(i, 1).toString();
			int plazas = Integer.parseInt(dtmReservas.getValueAt(i, 3).toString());
			
			//Buscar si esa actividad ya esta en la lista
			int posicion = -1;
			for (int j = 0; j < numActivDist; j++) {
				if (nombres[j].equalsIgnoreCase(actividad)) {
					posicion = j;
				}
			}
			
			if (posicion == -1) { //es actividad nueva
				nombres[numActivDist] = actividad;
				totales[numActivDist] = plazas;
				numActivDist++;
			} else { //actividad que ya estaba en el grafico
				totales[posicion] = totales[posicion] + plazas;
			}
		}
		
		//Ordenar de mayor a menor
		for (int i = 0; i < numActivDist - 1; i++) {
			for (int j = 0; j < numActivDist - 1 - i; j++) {
				if (totales[j] < totales[j + 1]) {
					int auxTotal = totales[j];
					totales[j] = totales[j + 1];
					totales[j + 1] = auxTotal;
					
					String auxNombre = nombres[j];
					nombres[j] = nombres[j + 1];
					nombres[j + 1] = auxNombre;
				}
			}
		}
		
		//Titulo
		g2.setColor(Color.DARK_GRAY);
		g2.setFont(new Font("SansSerif", Font.BOLD, 18));
		g2.drawString("Ranking de reservas por actividad", 40, 35);
		
		//si todavia no hay reservas
		if (numActivDist == 0) {
			g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
			g2.drawString("Todavia no hay reservas.", 40, 80);
			return;
		}
		
		//Donde se dibuja el grafico
		int inicioX = 150;
		int inicioY = 60;
		int alturaBarra = 30;
		int separacion = 50;
		int anchoMaximo = getWidth() - inicioX - 80;

		int maximo = totales[0]; //el primero es el mayor porque esta ordenado

		//Una barra por actividad
		g2.setFont(new Font("SansSerif", Font.BOLD, 13));

		for (int i = 0; i < numActivDist; i++) {
			int yBarra = inicioY + i * separacion;
			int largoBarra = anchoMaximo * totales[i] / maximo;
			
			//Barra
			g2.setColor(new Color(30, 110, 200));
			g2.fillRect(inicioX, yBarra, largoBarra, alturaBarra);
			
			//Nombre de la actividad, a la izquierda de la barra
			g2.setColor(Color.DARK_GRAY);
			g2.drawString(nombres[i], 20, yBarra + 20);
			
			//Total, al final de la barra
			g2.drawString(String.valueOf(totales[i]), inicioX + largoBarra + 10, yBarra + 20);
		}
	}
	
}