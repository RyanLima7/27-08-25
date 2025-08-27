package aula_21_08;

public class Onibus extends VelocidadeMedia {

	private int numeroParadas;

	public Onibus(String nome, String modelo, double velocidade) {
		super(nome, modelo, velocidade);
	}

	public void setNumeroParadas(int numeroParadas) {
		this.numeroParadas = numeroParadas;
	}

	public int getNumeroParadas() {
		return numeroParadas;
	}

	public double calcularTempo(double distancia, int paradas) {
		return (distancia / getVelocidade()) + (paradas * 0.25);
	}
}
