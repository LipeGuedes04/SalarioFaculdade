package faculdade;

import java.util.Locale;
import java.util.Scanner;

public class Salario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Insira seu nome: ");
		String nome = sc.nextLine();
		System.out.println("Insira o valor do seu salário: ");
		double salario = sc.nextDouble();
		funcionario func = new funcionario(nome, salario);

		func.exibiDados();

		System.out.println("\nInsira seu cargo: 1 - Gerente // 2 - Desenvolvedor: ");
		char tipo = sc.next().charAt(0);
		sc.nextLine();

		gerente g = null;
		desenvolvedor d = null;

		if (tipo == '1') {
			System.out.println("Insira seu Bonus: ");
			double bonus = sc.nextDouble();
			g = new gerente(bonus);
		} else if (tipo == '2') {
			System.out.println("Insira a linguagem: ");
			String linguagem = sc.nextLine();
			d = new desenvolvedor(linguagem);
		} else {
			System.out.println("Valor invalido");
		}

		if (tipo == '1' && g != null) {
			func.exibiDados();
			g.exibiDadosBonus();
		} else if (tipo == '2' && d != null) {
			func.exibiDados();
			d.exibiDadosDesenvolvedor();
		}

		sc.close();

	}

}
