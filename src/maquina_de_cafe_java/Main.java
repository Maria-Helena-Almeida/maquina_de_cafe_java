package maquina_de_cafe_java;

/*EXERCICIO Máquina de Café JAVA
Objetivo
Desenvolver uma aplicação em Java que simule o funcionamento de uma máquina automática
de café.
O programa deverá permitir ao cliente escolher uma bebida, personalizar o pedido, efetuar o
pagamento e receber a confirmação da preparação da bebida.*/


import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);		
        Pedido pedido = new Pedido();
       
        int start = -1;

        while (start != 0) {
            System.out.print("""
            		==========================================
            		          MÁQUINA DE CAFÉ JAVA
            		==========================================
            		""");
            System.out.println("Bem-vindo!");
            System.out.println("1 - Iniciar sessão");
            System.out.println("Outro - Sair");
            System.out.print("Escolha: ");

            start = scanner.nextInt();
            scanner.nextLine(); 

            if (start != 1) {
            	System.out.println("A sair...");
            } else {
            	 menu(scanner, pedido);;
            }
        }
        scanner.close();
        }
    
        public static void menu(Scanner scanner,Pedido pedido) {

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=============== MENU ===============");
        	System.out.println("1 - Café Expresso ........................ 0.90 €");
            System.out.println("2 - Café Longo ............................ 1.00 €");
            System.out.println("3 - Galão ..................................... 1.60 €");
            System.out.println("4 - Cappuccino ............................ 2.20 €");
            System.out.println("5 - Chá Inglês .............................. 1.30 €");
            System.out.println("6 - Chá Inglês c/ leite .................. 1.70");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();                        	          
            
            switch (opcao) {
            case 1:
                pedido.setBebida("Café Expresso");
                pedido.setPreco(0.90f);
                acucar(scanner, pedido);
                return;
            case 2:
                pedido.setBebida("Café Longo");
                pedido.setPreco(1.00f);
                acucar(scanner, pedido);
                return;
            case 3:
                pedido.setBebida("Galão");
                pedido.setPreco(1.60f);
                personalizacao(scanner, pedido);
                return;
            case 4:
                pedido.setBebida("Cappuccino");
                pedido.setPreco(2.20f);
                personalizacao(scanner, pedido);
                return;
            case 5:
                pedido.setBebida("Chá Inglês");
                pedido.setPreco(1.30f);
                acucar(scanner, pedido);
                return;
            case 6:
                pedido.setBebida("Chá Inglês c/ leite");
                pedido.setPreco(1.70f);
                personalizacao(scanner, pedido);
                return;
            case 0:
                System.out.println("A sair...");
                break;
            default:
                System.out.println("Opção inválida!");
        }
        }
    }
        
        public static void acucar(Scanner scanner,Pedido pedido) {
            int acucar = -1;
            System.out.println("\n== Escolha o açúcar ==");
        	System.out.println("1 - Sem açúcar");
            System.out.println("2 - Pouco açúcar");
            System.out.println("3 - Muito açúcar");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            acucar = scanner.nextInt();
            scanner.nextLine();
            
            switch (acucar) {
            case 1:
                pedido.setAcucar("Sem açúcar");
                resumo(scanner, pedido);
                return;
            case 2:
                pedido.setAcucar("Pouco açúcar");
                resumo(scanner, pedido);
                return;
            case 3:
                pedido.setAcucar("Muito açúcar");
                resumo(scanner, pedido);
                return;
            case 0:
            	return;                
            default:
                System.out.println("Opção inválida!");
            }}
            	
        public static void personalizacao(Scanner scanner,Pedido pedido) {
        	int escolha = -1;

            while (escolha != 0) {
            System.out.println("\n== Personalização ==");
        	System.out.println("1 - Com leite");
            System.out.println("2 - Com leite e gelo");
            System.out.println("3 - Sem personalizaçao");
            System.out.println("0 - Voltar ao menu");
            System.out.print("Opção: ");
            int personalizacao = scanner.nextInt();
            scanner.nextLine();

            	switch (personalizacao) {
                case 1:
                	pedido.setPersonalizacao("Com leite");
                	acucar(scanner, pedido);
                	return;
                case 2:
                	pedido.setPersonalizacao("Com leite e gelo");
                	acucar(scanner, pedido);
                	return;
                case 3:  
                	pedido.setPersonalizacao("Sem personalizaçao");
                	acucar(scanner, pedido);
                	return;

                case 0:
                	return;
                    
                default:
                    System.out.println("Opção inválida!");
            }
            
        }
     }        
            public static void resumo(Scanner scanner,Pedido pedido) {

                	System.out.print("""
                    		==========================================
                    		RESUMO DO PEDIDO
                    		==========================================
                    		""");
                System.out.println("Bebida........: " + pedido.getBebida());
                System.out.println("Açúcar........: " + pedido.getAcucar());
            	System.out.println("Opção.........: " + pedido.getPersonalizacao());
                System.out.println("Preço.........: " + pedido.getPreco());
                pagamento(scanner, pedido);
            }
            
            public static void pagamento(Scanner scanner,Pedido pedido) {
                int pgto = -1;
                System.out.println("\n=== Forma de pagamento ===");
            	System.out.println("1 – Dinheiro");
                System.out.println("2 – Multibanco");
                System.out.println("3 - MB Way");
                System.out.println("0 - Voltar");
                System.out.print("Escolha: ");
                pgto = scanner.nextInt();
                scanner.nextLine();
                
                switch (pgto) {
                case 1:                    
                    dinheiro(scanner, pedido);
                    return;
                case 2:
                    multibanco(scanner, pedido);
                    return;
                case 3:
                    mbway(scanner, pedido);
                    return;
                case 0:
                	return;                
                default:
                    System.out.println("Opção inválida!");
                }
            }
            
            public static void dinheiro(Scanner scanner,Pedido pedido) {
            	// NOTA: o enunciado não especifica o comportamento exato quando o valor
                // é insuficiente. Assumido: pede novo valor até ser suficiente ou o
                // cliente cancelar (0). 
                float valor = -1;

                while (true) {
                    System.out.print("\nIntroduza o valor (0 para cancelar): ");
                    valor = scanner.nextFloat();
                    scanner.nextLine();

                    if (valor == 0) {
                        System.out.println("Operação cancelada.");
                        return;
                    }

                    if (valor < pedido.getPreco()) {
                        System.out.println("Valor insuficiente. Faltam " 
                            + String.format("%.2f", pedido.getPreco() - valor) + " €");
                        // volta ao início do while, pede novo valor
                    } else {
                        float troco = valor - pedido.getPreco();
                        if (troco > 0) {
                            System.out.println("Troco: " + String.format("%.2f", troco) + " €");
                        }
                        prepararBebida(scanner, pedido);
                        return;
                    }
                }
            }
                	
        
            public static void multibanco(Scanner scanner,Pedido pedido) {
            	Random random = new Random();
            	
            	float valormb = -1;            	
                System.out.print("\nIntroduza o valor: ");
                valormb = scanner.nextFloat();
                scanner.nextLine();
                
                if (valormb != pedido.getPreco()) {
                    System.out.println("Valor inserido incorreto!");
                    multibanco(scanner, pedido);
                } else {
             // Token				
				int codigo = random.nextInt(9000) + 1000;
				
				// VAR para saber se o código foi validado
				boolean autorizado = false;
				
				int tentativa = 0;
				
				while (tentativa < 2) {
					
					System.out.println("Código de Segurança: " + codigo);
					
					System.out.print("Digite o código:");
					int resposta = scanner.nextInt();
					scanner.nextLine();
					
					if(resposta == codigo) {
						autorizado = true;
												
						break;
					} else {
												
						tentativa++;
												
						if(tentativa < 2) {
							System.out.println("Código Incorreto");
						}
					}
					
                
            	
				} 
				if (!autorizado) {
					System.out.println("Operação cancelado");
				} else {
					prepararBebida(scanner, pedido);
								
				}
               }  

            }
            public static void mbway(Scanner scanner,Pedido pedido) {
            	// NOTA: MB Way exige valor exato, conforme enunciado (igual ao Multibanco).
                // cliente cancelar (0). 
            	Random random = new Random();

                float valormbway = -1;
                System.out.print("\nIntroduza o valor: ");
                valormbway = scanner.nextFloat();
                scanner.nextLine();

                if (valormbway != pedido.getPreco()) {
                    System.out.println("Valor inserido incorreto!");
                    mbway(scanner, pedido);
                } else {
                    // Código de validação
                    int codigo = random.nextInt(9000) + 1000;

                    boolean autorizado = false;
                    int tentativa = 0;

                    while (tentativa < 2) {
                        System.out.println("Código de Segurança: " + codigo);
                        System.out.print("Digite o código: ");
                        int resposta = scanner.nextInt();
                        scanner.nextLine();

                        if (resposta == codigo) {
                            autorizado = true;
                            break;
                        } else {
                            tentativa++;
                            if (tentativa < 2) {
                                System.out.println("Código Incorreto");
                            }
                        }
                    }

                    if (!autorizado) {
                        System.out.println("Operação cancelada");
                    } else {
                        prepararBebida(scanner, pedido);
                    }
                }
            }
            
            public static void prepararBebida(Scanner scanner,Pedido pedido) {
            	
				System.out.println("Pagamento autorizado!: ");
				System.out.println("A preparar a bebida... ");
				System.out.println("Bebida pronta! ");
				System.out.println("Retire a sua bebida. ");
				
				System.out.println("Obrigado pela preferência!");
            	
            }
            
            
}
          
