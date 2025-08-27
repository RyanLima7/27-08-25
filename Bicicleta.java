package aula_21_08;

public class Bicicleta extends VelocidadeMedia {

	private double velocidade = 20;

	public Bicicleta(String nome, String modelo, double velocidade) {
		super(nome, modelo, velocidade);
	}

	public double calcularTempo(double distancia) {
		return distancia / velocidade;
	}

}
