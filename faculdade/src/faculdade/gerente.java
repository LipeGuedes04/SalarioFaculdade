package faculdade;

public class gerente {

	private double bonus;

	public gerente() {

	}

	public gerente(double bonus) {
		this.bonus = bonus;
	}

	public double getBonus() {
		return bonus;
	}

	public void setBonus(double bonus) {
		this.bonus = bonus;
	}

	public void exibiDadosBonus() {
		System.out.println("Bonus " + String.format("%.2f", getBonus()));
	}
}
