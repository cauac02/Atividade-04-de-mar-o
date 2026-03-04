import java.util.Scanner;

public class Atividade04demarco {
	public static void main(String[] args) {

		// ENTRADA
		double Num1, Num2, Num3, Num4;

		Scanner senai = new Scanner(System.in);

		System.out.println("Informe a primeira nota");
		Num1 = senai.nextDouble();

		System.out.println("Informe a primeira nota");
		Num2 = senai.nextDouble();

		System.out.println("Informe a primeira nota");
		Num3 = senai.nextDouble();

		System.out.println("Informe a primeira nota");
		Num4 = senai.nextDouble();
		senai.close();
		// TERMINOU A ENTRADA

		// PROCESSAMENTO
		double media = (Num1 + Num2 + Num3 + Num4) / 4;

		// SAÍDA
		if (media >= 6) {
			System.out.println("A media é:  " + media + " Aprovado");

		} else {
			System.out.println("A media é: " + media + " Reprovado");
		}
	}
}
