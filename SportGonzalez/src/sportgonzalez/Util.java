package sportgonzalez;

import javax.swing.JOptionPane;

public class Util {
	
	private void error(String mensaje) {
		JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
	}

}
