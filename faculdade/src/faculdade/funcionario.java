package faculdade;

public class funcionario {

	private String nome;
	private double salario;

	public funcionario() {
	}

	public funcionario(String nome, double salario) {
		this.nome = nome;
		this.salario = salario;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public void exibiDados() {
		System.out.println("Nome: " + getNome() + 
							"\nSalario: " + String.format("%.2f", getSalario()));
	}

}
