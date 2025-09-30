package main;

import java.util.Scanner;

import bean.Cliente;

public class GDTec_play {

	public static void main(String[] args) {
		
		System.out.print("Bem-vindo ao GDTec \n\n"
				+ "Escolha umas das opcoes: \n\n"
				+ "1 - Cadastrar um cliente \n\n"
				+ "2 - Busca por cliente\n\n");
		
		Scanner entrada = new Scanner(System.in);
		Boolean teste = entrada.nextInt() == 1 ? true : false;
		Cliente cli = new Cliente();
		
		
		if (teste) {
			
			// --------------- CADASTRO DE CLIENTE ----------- //
			
			Scanner scanner = new Scanner(System.in);
			System.out.print("Cadastro de Cliente \n");
			
			System.out.print("NOME: ");
			cli.setNome(scanner.nextLine());
			
			System.out.print("ENDERECO: ");
			cli.setEndereco(scanner.nextLine());
			
			System.out.print("COMPLEMENTO: ");
			cli.setContato(scanner.nextLine());
			
			System.out.print("TELEFONE: ");
			cli.setContato(scanner.nextLine());
			
			
			
			System.out.println("O cliente " + cli.getNome() + " foi cadastrado com sucesso! \n");
			
			System.out.println("Deseja cadastrar um equipamento?");
			
			scanner.close();
			
			
		} else {
			
			System.out.print("Escolha uma opçao válida \n");
			
		}
		

	}

}       
