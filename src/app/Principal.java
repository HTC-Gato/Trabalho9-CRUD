package app;

import java.util.Scanner;

public class Principal {

			    public static void main(String[] args) {

			        Scanner sc = new Scanner(System.in);
			        Objeto crud = new Objeto();

			        int opcao = 0;

			        do {
			        	System.out.println("""
			   				 |!-Menu-!
			   				 |1 - Criar
			   				 |2 - Editar
			   				 |3 - Listar
			   				 |4 - Excluir
			   				 |0 - Sair
			   				 """);

			            try {
			                opcao = Integer.parseInt(sc.nextLine());
			            } catch (Exception e) {
			                System.out.println("Entrada inválida!");
			                continue;
			            }

			            switch (opcao) {

			                case 1: 
			                    System.out.print("ID: ");
			                    int id = Integer.parseInt(sc.nextLine());

			                    System.out.print("Nome: ");
			                    String nome = sc.nextLine();

			                    System.out.print("CPF: ");
			                    String cpf = sc.nextLine();

			                    System.out.println("Sexo: 1-MASCULINO  2-FEMININO");
			                    int sx = Integer.parseInt(sc.nextLine());
			                    Sexo sexo = (sx == 1 ? Sexo.MASCULINO : Sexo.FEMININO);

			                    System.out.print("Curso: ");
			                    String curso = sc.nextLine();

			                    System.out.print("Ano de conclusão: ");
			                    int ano = Integer.parseInt(sc.nextLine());

			                    C2 c2 = new C2(curso, ano);
			                    C1 c1 = new C1(nome, cpf, sexo, c2);

			                    crud.incluir(id, c1);
			                    System.out.println("Incluído com sucesso!");
			                    break;

			                case 2: 
			                    System.out.print("ID para editar: ");
			                    int ida = Integer.parseInt(sc.nextLine());
			                    
                                //tentei fazer com que você pudesse alterar apenas um atributo ao invés de todos mais não consegui :(
			                    
			                    if (!crud.excluir(ida)) {
			                        System.out.println("ID não encontrado!");
			                        break;
			                    }
			                  
			                    System.out.print("Novo nome: ");
			                    nome = sc.nextLine();
			                    
			                    System.out.print("Novo CPF: ");
			                    cpf = sc.nextLine();

			                    System.out.println("Novo sexo: 1-MASCULINO  2-FEMININO");
			                    sx = Integer.parseInt(sc.nextLine());
			                    sexo = (sx == 1 ? Sexo.MASCULINO : Sexo.FEMININO);

			                    System.out.print("Novo curso: ");
			                    curso = sc.nextLine();

			                    System.out.print("Novo ano de conclusão: ");
			                    ano = Integer.parseInt(sc.nextLine());

			                    c2 = new C2(curso, ano);
			                    c1 = new C1(nome, cpf, sexo, c2);

			                    crud.incluir(ida, c1);
			                    System.out.println("Alterado com sucesso!");
			                    break;
			                case 3: 
			                    var lista = crud.listarOrdenado();
			                    for (var entry : lista) {
			                        System.out.println("\nID: " + entry.getKey());
			                        System.out.println(entry.getValue());
			                    }
			                    break;
			                    
			                case 4: 
			                    System.out.print("ID para excluir: ");
			                    int ide = Integer.parseInt(sc.nextLine());

			                    if (crud.excluir(ide))
			                        System.out.println("Excluído com sucesso!");
			                    else
			                        System.out.println("Erro: ID não encontrado!");
			                    break;

			                case 0:
			                    System.out.println("Encerrando...");
			                    break;

			                default:
			                    System.out.println("Opção inválida!");
			            }

			        } while (opcao != 0);

			        sc.close();
			    }
			}

