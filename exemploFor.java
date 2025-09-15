package Aula1509;

import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class exemploFor {

	public static void main(String[] args) {
		final int total_de_numeros = 30;
		double soma = 0.0;
		JOptionPane.showMessageDialog(null, "Você irá inserir " + total_de_numeros + " números positivos", "Soma e média", 
				JOptionPane.INFORMATION_MESSAGE);
		for(int i=1; i<total_de_numeros;i++) {
			String entrada = JOptionPane.showInputDialog(null,"Digite o " + i + " ª número positivo: ", "Entrada("+ i + " de " + total_de_numeros + ")",JOptionPane.QUESTION_MESSAGE);
			
			if(entrada==null) {
				JOptionPane.showMessageDialog(null, "Operação cancelada", "Aviso", JOptionPane.WARNING_MESSAGE);
				return;
			}
			double numero = Double.parseDouble(entrada);
			if(numero<0) {
				JOptionPane.showMessageDialog(null, "Erro: O número deve ser positivo", "Entrada Inválida", JOptionPane.ERROR_MESSAGE);
				continue;
			}
			soma +=numero;
		}
		double media = soma/total_de_numeros;
		DecimalFormat df = new DecimalFormat("#.##");
		String mensagemResultado = "-- Resultado Final -- \n\n" + "A soma total dos " + total_de_numeros + "números é: " + df.format(soma) + "\n" + "A média dos números é: " + df.format(media);
		
		JOptionPane.showMessageDialog(null, mensagemResultado, "Calculo Concluido", JOptionPane.INFORMATION_MESSAGE);
	}

}
