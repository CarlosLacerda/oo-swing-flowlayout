import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class ExFlowLayout {

	public static void main(String[] args) {
		
		JFrame janela = new JFrame("FlowLayout");
		FlowLayout fL = new FlowLayout(FlowLayout.CENTER, 20, 15);
		janela.getContentPane().setLayout(fL);
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		JButton primeiro = new JButton("PRIMEIRO");
		janela.add(primeiro);
		
		JButton segundo = new JButton("SEGUNDO");
		janela.add(segundo);
		
		JButton terceiro = new JButton("TERCEIRO");
		janela.add(terceiro);
		
		JButton quarto = new JButton("QUARTO");
		janela.add(quarto);
		
		JButton quinto = new JButton("QUINTO");
		janela.add(quinto);
		
		JButton sexto = new JButton("SEXTO");
		janela.add(sexto);		
		
		janela.pack();
		janela.setVisible(true);
		
	}
}