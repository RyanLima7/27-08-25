package aula_21_08;

public class VelocidadeMedia {

	private String nome;
	private String modelo;
	private double velocidade;
	
	public VelocidadeMedia(String nome, String modelo, double velocidade) {
		this.modelo = modelo;
		this.nome = nome;
		this.velocidade = velocidade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getModelo() {
		return modelo;
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	

	public double getVelocidade() {
		return velocidade;
	}

	public void setVelocidade(double velocidade) {
		this.velocidade = velocidade;
	}

	public double calcularTempo(double distancia) {
		return distancia / velocidade;
}}
