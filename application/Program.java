package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.PessoaFisica;
import entities.PessoaJuridica;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		List<PessoaFisica> pessoaFisica = new ArrayList<PessoaFisica>();
		List<PessoaJuridica> pessoaJuridica = new ArrayList<PessoaJuridica>();
		int opcao;
		
		try {
			
		
			do {
				System.out.print("Digite a opção desejada (Pessoa Fisica-1 / Pessoa Juridica-2 / Sair-3): ");
				opcao = Integer.parseInt(sc.next());
				switch (opcao) {
				case 1: 
					System.out.print("Digite nome do Cliente: ");
					sc.nextLine();
					String nome = sc.nextLine();
					System.out.print("Digite o endereço: ");
					String endereco = sc.nextLine();
					System.out.print("Digite o telefone: ");
					String telefone = sc.nextLine();
					System.out.print("Digite o cpf: ");
					String cpf = sc.nextLine();
					System.out.println();
					
					pessoaFisica.add(new PessoaFisica(nome, endereco, telefone, cpf));
					
					System.out.println(pessoaFisica.toString());
					System.out.println();
					
					break;
				case 2:
					System.out.print("Digite nome da Empresa: ");
					sc.nextLine();
					String nomeEmpresa = sc.nextLine();
					System.out.print("Digite o endereço: ");
					String enderecoEmpresa = sc.nextLine();
					System.out.print("Digite o telefone: ");
					String telefoneEmpresa = sc.nextLine();
					System.out.print("Digite o CNPJ: ");
					String cnpj = sc.nextLine();
					System.out.print("Digite o nome Fantasia da Empresa: ");
					String nomeFantasia = sc.nextLine();
					System.out.println();
					
					pessoaJuridica.add(new PessoaJuridica(nomeEmpresa, enderecoEmpresa, telefoneEmpresa, cnpj, nomeFantasia));
					
					System.out.println(pessoaJuridica.toString());
					System.out.println();
					
					break;
				case 3:
					System.out.println("Saindo...");
					break;
				
				default:
					throw new IllegalArgumentException("Opção invalida");
				}
			}while(opcao != 3);
		}
		catch (NumberFormatException e) {
			System.out.println("Digite um numero valido...");
		}

		sc.close();
	}

}
