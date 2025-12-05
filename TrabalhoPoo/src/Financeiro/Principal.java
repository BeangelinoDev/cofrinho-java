package Financeiro;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		Cofrinho cofre = new Cofrinho();
		Moeda moeda = null;
		int opcao = -1;
		int opcaoMoeda;
		double valor;
		String tipo;
		
		
		 while (opcao != 0) {
	            // Exibe menu e lê a opção do usuário com tratamento de erro
	            cofre.menuCofrinho();
	            try {
	                opcao = teclado.nextInt();
	            } catch (InputMismatchException e) {
	                System.out.println("Entrada inválida. Digite um número inteiro para a opção.");
	                teclado.nextLine(); // limpar entrada inválida
	                continue;
	            }
			
			switch(opcao) {
			
			 case 1:
                 System.out.println("Opção 1 selecionada: Adicionar Moedas");
                 opcaoMoeda = -1;
                 // valida escolha da moeda
                 do {
                     Moeda.menuMoeda();
                     try {
                         opcaoMoeda = teclado.nextInt();
                     } catch (InputMismatchException e) {
                         System.out.println("Entrada inválida. Digite 1, 2 ou 3.");
                         teclado.nextLine();
                         opcaoMoeda = -1;
                     }
                 } while (opcaoMoeda < 1 || opcaoMoeda > 3);

                 System.out.println("Digite o valor a ser adicionado (ex: 1.50):");
                 try {
                     valor = teclado.nextDouble();
                     teclado.nextLine(); // consumir newline
                 } catch (InputMismatchException e) {
                     System.out.println("Valor inválido. Operação cancelada.");
                     teclado.nextLine();
                     break;
                 }

                 if (opcaoMoeda == 1) {
                     tipo = "Dolar";
                     moeda = new Dolar(valor, tipo);
                 } else if (opcaoMoeda == 2) {
                     tipo = "Euro";
                     moeda = new Euro(valor, tipo);
                 } else { // opcaoMoeda == 3
                     tipo = "Real";
                     moeda = new Real(valor, tipo);
                 }

                 cofre.adicionar(moeda);
                 System.out.println("Moeda adicionada: " + moeda);
                 break;

             case 2:
                 System.out.println("Opção 2 selecionada: Remover Moedas");
                 opcaoMoeda = -1;
                 do {
                     Moeda.menuMoeda();
                     try {
                         opcaoMoeda = teclado.nextInt();
                     } catch (InputMismatchException e) {
                         System.out.println("Entrada inválida. Digite 1, 2 ou 3.");
                         teclado.nextLine();
                         opcaoMoeda = -1;
                     }
                 } while (opcaoMoeda < 1 || opcaoMoeda > 3);

                 System.out.println("Digite o valor a ser removido (ex: 1.50):");
                 try {
                     valor = teclado.nextDouble();
                     teclado.nextLine();
                 } catch (InputMismatchException e) {
                     System.out.println("Valor inválido. Operação cancelada.");
                     teclado.nextLine();
                     break;
                 }

                 if (opcaoMoeda == 1) {
                     tipo = "Dolar";
                     moeda = new Dolar(valor, tipo);
                 } else if (opcaoMoeda == 2) {
                     tipo = "Euro";
                     moeda = new Euro(valor, tipo);
                 } else {
                     tipo = "Real";
                     moeda = new Real(valor, tipo);
                 }

                 cofre.remover(moeda);
                 break;

             case 3:
                 System.out.println("Opção 3 selecionada: Listar Moedas");
                 cofre.listar();
                 break;

             case 4:
                 System.out.println("Opção 4 selecionada: Mostrar total do valor em Real");
                 cofre.totalConvertido();
                 break;

             case 0:
                 System.out.println("Encerrando...");
                 break;

             default:
                 System.out.println("Opção Inválida. Digite uma opção do menu.");
                 break;
         }
     }

     teclado.close();
 }
}