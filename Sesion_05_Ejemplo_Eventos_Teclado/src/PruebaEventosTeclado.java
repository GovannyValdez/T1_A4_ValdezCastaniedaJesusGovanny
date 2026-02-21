import javax.swing.SwingUtilities;
import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;

class VentanaCalculadora extends JFrame implements ActionListener, KeyListener {

	JTextField txtPantalla;

	JButton btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
	JButton btnSuma, btnResta, btnMulti, btnDiv, btnIgual, btnC, borrar;
	JButton porcentaje, raiz, potencia, fraccion, CE, punto, masMenos;

	double num1 = 0;
	double num2 = 0;
	String operador = "";
	Color Pastel = Color.decode("#FFFFFF");
	Color beige = Color.decode("#F5F5DC");
	Color grisOscuro = Color.decode("#2D2D30");

	public VentanaCalculadora() {
		getContentPane().setBackground(grisOscuro);
		setLayout(null);
		setTitle("Calculadora");
		setSize(285, 450);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(false);

		txtPantalla = new JTextField();
		txtPantalla.setBounds(20, 20, 230, 40);
		add(txtPantalla);


		porcentaje = crearBoton("%", 20, 80);
		porcentaje.setBackground(beige);

		raiz = crearBoton("√", 80, 80);
		raiz.setBackground(beige);

		potencia = crearBoton("x²", 140, 80);
		potencia.setBackground(beige);

		fraccion = crearBoton("1/x", 200, 80);
		fraccion.setBackground(beige);

		CE = crearBoton("CE", 20, 130);
		CE.setBackground(beige);

		btnC = crearBoton("C", 80, 130);
		btnC.setBackground(Color.orange);

		borrar = crearBoton("←", 140, 130);
		borrar.setBackground(beige);

		btnDiv = crearBoton("÷", 200, 130);
		btnDiv.setBackground(beige);

		btn7 = crearBoton("7", 20, 180);
		btn7.setBackground(Pastel);

		btn8 = crearBoton("8", 80, 180);
		btn8.setBackground(Pastel);

		btn9 = crearBoton("9", 140, 180);
		btn9.setBackground(Pastel);

		btnMulti = crearBoton("×", 200, 180);
		btnMulti.setBackground(beige);

		btn4 = crearBoton("4", 20, 230);
		btn4.setBackground(Pastel);

		btn5 = crearBoton("5", 80, 230);
		btn5.setBackground(Pastel);

		btn6 = crearBoton("6", 140, 230);
		btn6.setBackground(Pastel);

		btnResta = crearBoton("-", 200, 230);
		btnResta.setBackground(beige);

		btn1 = crearBoton("1", 20, 280);
		btn1.setBackground(Pastel);

		btn2 = crearBoton("2", 80, 280);
		btn2.setBackground(Pastel);

		btn3 = crearBoton("3", 140, 280);
		btn3.setBackground(Pastel);

		btnSuma = crearBoton("+", 200, 280);
		btnSuma.setBackground(beige);

		masMenos = crearBoton("±", 20, 330);
		masMenos.setBackground(beige);

		btn0 = crearBoton("0", 80, 330);
		btn0.setBackground(Pastel);

		punto = crearBoton(".", 140, 330);
		punto.setBackground(Pastel);

		btnIgual = crearBoton("=", 200, 330);
		btnIgual.setBackground(beige);

		setVisible(true);
	}

	private JButton crearBoton(String texto, int x, int y) {

		JButton btn = new JButton(texto);
		btn.setBounds(x, y, 50, 40);
		btn.addActionListener(this);
		btn.setFocusable(false);
		btn.setFont(new java.awt.Font("Arial", Font.BOLD, 11));

		add(btn);

		return btn;
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		Calculadora calc = new Calculadora();

		// NUMEROS
		if (e.getSource() == btn0)
			txtPantalla.setText(txtPantalla.getText() + "0");
		if (e.getSource() == btn1)
			txtPantalla.setText(txtPantalla.getText() + "1");
		if (e.getSource() == btn2)
			txtPantalla.setText(txtPantalla.getText() + "2");
		if (e.getSource() == btn3)
			txtPantalla.setText(txtPantalla.getText() + "3");
		if (e.getSource() == btn4)
			txtPantalla.setText(txtPantalla.getText() + "4");
		if (e.getSource() == btn5)
			txtPantalla.setText(txtPantalla.getText() + "5");
		if (e.getSource() == btn6)
			txtPantalla.setText(txtPantalla.getText() + "6");
		if (e.getSource() == btn7)
			txtPantalla.setText(txtPantalla.getText() + "7");
		if (e.getSource() == btn8)
			txtPantalla.setText(txtPantalla.getText() + "8");
		if (e.getSource() == btn9)
			txtPantalla.setText(txtPantalla.getText() + "9");

		// SUMA
		if (e.getSource() == btnSuma) {
			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero ");
				return;
			}

			num1 = Double.parseDouble(texto);
			operador = "+";
			txtPantalla.setText("");
		}

		// RESTA
		if (e.getSource() == btnResta) {
			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero ");
				return;
			}

			num1 = Double.parseDouble(texto);
			operador = "-";
			txtPantalla.setText("");
		}

		// MULTIPLICACION
		if (e.getSource() == btnMulti) {
			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero ");
				return;
			}

			num1 = Double.parseDouble(texto);
			operador = "*";
			txtPantalla.setText("");
		}

		// DIVISION
		if (e.getSource() == btnDiv) {
			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero ");
				return;
			}

			num1 = Double.parseDouble(texto);
			operador = "/";
			txtPantalla.setText("");
		}

		// POTENCIA
		if (e.getSource() == potencia) {
			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero ");
				return;
			}

			double numero = Double.parseDouble(texto);
			double resultado = calc.potencia(numero);
			txtPantalla.setText(String.valueOf(resultado));
		}

		// INVERSA
		if (e.getSource() == fraccion) {
			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero");
				return;
			}

			double numero = Double.parseDouble(texto);
			double resultado = calc.inversa(numero);
			txtPantalla.setText(String.valueOf(resultado));
		}

		if (e.getSource() == masMenos) {

			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero");
				return;
			}

			double numero = Double.parseDouble(texto);
			double resultado = calc.cambioSigno(numero);
			txtPantalla.setText(String.valueOf(resultado));

		}

		if (e.getSource() == raiz) {
			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero");
				return;

			}
			double numero = Double.parseDouble(texto);
			double resultado = calc.raiz(numero);
			txtPantalla.setText(String.valueOf(resultado));

		}

		// PORCENTAJE
		if (e.getSource() == porcentaje) {
			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				JOptionPane.showMessageDialog(getContentPane(), "Ingrese un numero");
				return;

			}

			num1 = Double.parseDouble(texto);
			operador = "%";
			txtPantalla.setText("");
		}

		// punto
		if (e.getSource() == punto) {

			
			String texto = txtPantalla.getText();

			if (texto.isEmpty()) {
				txtPantalla.setText("0.");
				return;
			}

			if (texto.contains(".")) {
				return;
			}

			txtPantalla.setText(texto + ".");
		}

		// BOION CE
		if (e.getSource() == btnC) {
			txtPantalla.setText("");
			num1 = 0;
			num2 = 0;
			operador = "";
		}

		// BOTON CE

		if (e.getSource() == CE) {
			txtPantalla.setText("");
		}

		// BOTON BORRAR
		if (e.getSource() == borrar) {

			String texto = txtPantalla.getText();

			if (!texto.isEmpty()) {

				texto = texto.substring(0, texto.length() - 1);

				txtPantalla.setText(texto);
			}
		}

		// IGUAL
		if (e.getSource() == btnIgual) {

			if (operador.equals("")) {
				return;
			}

			String texto = txtPantalla.getText();
			if (texto.isEmpty()) {
				return;
			}

			num2 = Double.parseDouble(texto);

			double resultado = 0;

			if (operador.equals("+"))
				resultado = calc.sumar(num1, num2);

			if (operador.equals("-"))
				resultado = calc.resta(num1, num2);

			if (operador.equals("*"))
				resultado = calc.multi(num1, num2);

			if (operador.equals("/"))
				resultado = calc.division(num1, num2);

			if (operador.equals("%"))
				resultado = calc.porcentaje(num1, num2);

			txtPantalla.setText(String.valueOf(resultado));

			operador = "";
			num1 = resultado;
			
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void keyReleased(KeyEvent e) {

	}
}

public class PruebaEventosTeclado {

	public static void main(String[] args) {

		SwingUtilities.invokeLater(new Runnable() {

			@Override
			public void run() {
				new VentanaCalculadora();
			}
		});

	}

}
