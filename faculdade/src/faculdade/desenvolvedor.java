package faculdade;

public class desenvolvedor {

	private String linguagem;

	public desenvolvedor() {

	}

	public desenvolvedor(String linguagem) {
		this.linguagem = linguagem;
	}

	public String getLinguagem() {
		return linguagem;
	}

	public void setLinguagem(String linguagem) {
		this.linguagem = linguagem;
	}

	public void exibiDadosDesenvolvedor() {
		System.out.println("Linguagem usada: " + getLinguagem());
	}

}
