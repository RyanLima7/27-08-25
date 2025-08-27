package aula_21_08;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int opcao = 0;
		Carro car = new Carro("Palio", "Fiat", 80.0);
		Bicicleta bic = new Bicicleta("BMX", "Yamaha", 20.0);
		Onibus oni = new Onibus("Caio", "Mercedes", 60.0);
		
		System.out.println("Olá!");
		System.out.println("Digite a opção que você deseja:");
		System.out.println("1. Carro");
		System.out.println("2. Bicicleta");
		System.out.println("3. Ônibus");
		System.out.print("Sua opção: ");
		opcao = scanner.nextInt();
		
		switch (opcao) {
			case 1:
				System.out.println("O nome do seu carro é " + car.getNome());
				System.out.println("O modelo do seu carro é " + car.getModelo());
				System.out.println("A velocidade é " + car.getVelocidade());
				System.out.printf("O tempo gasto é %.2f\n", car.calcularTempo(100));
				break;

			case 2:
				System.out.println("O nome da sua Bicicleta é " + bic.getNome());
				System.out.println("O modelo da sua Bicicleta é " + bic.getModelo());
				System.out.println("A velocidade é " + bic.getVelocidade());
				System.out.printf("O tempo gasto é %.2f\n", bic.calcularTempo(100));
				break;

			case 3:
				System.out.println("Quantas paradas o ônibus irá fazer durante o trajeto?");
				int paradas = scanner.nextInt();
				oni.setNumeroParadas(paradas);

				System.out.println("O nome do seu ônibus é " + oni.getNome());
				System.out.println("O modelo do seu ônibus é " + oni.getModelo());
				System.out.println("A velocidade é " + oni.getVelocidade());
				System.out.printf("O tempo gasto é %.2f\n", oni.calcularTempo(100, paradas));
				break;

			default:
				System.out.println("Não existe essa opção. Tente novamente.");
		}
		
		scanner.close();
	}
}
