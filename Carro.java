package aula_21_08;

public class Carro extends VelocidadeMedia {

	private double velocidade = 80.0;

	public Carro(String nome, String modelo , double velocidade) {
		super(nome, modelo, velocidade);
	}

	public double calcularTempo(double distancia) {
		return distancia / velocidade;
	}

}
