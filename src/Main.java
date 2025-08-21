import java.util.Scanner;
import service.BibliotecaService;


public class Main {

        public static void main(String[] args) {
            BibliotecaService biblioteca = new BibliotecaService();
            Scanner sc = new Scanner(System.in);
            int opcao;

            do {
                System.out.println("\n===== MENU BIBLIOTECA =====");
                System.out.println("1 - Cadastrar Livro");
                System.out.println("2 - Listar Livros");
                System.out.println("3 - Cadastrar Usuário");
                System.out.println("4 - Listar Usuários"); 
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                opcao = sc.nextInt();

                sc.nextLine(); // consumir quebra de linha

                switch (opcao) {
                    case 1 -> biblioteca.CadastrarLivro(sc);
                    case 2 -> biblioteca.listarLivros();
                    case 3 -> biblioteca.CadastrarUsuario(sc);
                    case 4 -> biblioteca.listarUsuarios();
                    case 0 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida!");
                }
            } while (opcao != 0);

            sc.close();
        }
    }
