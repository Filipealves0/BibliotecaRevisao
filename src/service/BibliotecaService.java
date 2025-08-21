package service;


import Model.Livro;
import Model.Usuario;
import Repository.BibliotecaRepository;

import java.util.Scanner;

public class BibliotecaService {

    private BibliotecaRepository bibliotecaRepository  = new BibliotecaRepository();
    private Integer cont = 1;
    private Integer contUsu = 1;

    public void CadastrarLivro(Scanner leitor){
        System.out.println("Digite o nome do livro: ");
        String titulo = leitor.nextLine();
        System.out.println("Digite o autor do livro: ");
        String autor = leitor.nextLine();

        Livro livro = new Livro(cont++,titulo,autor);
        bibliotecaRepository.CadastrarLivro(livro);
    }

    public void listarLivros(){
        if(bibliotecaRepository.getLivros().isEmpty()){
            System.out.println("Não há lvros cadastrados");

        }else{
            bibliotecaRepository.getLivros().forEach(System.out::println);
        }
    }


    public void CadastrarUsuario(Scanner leitor){
        System.out.println("Digite o nome do usuario: ");
        String nome = leitor.nextLine();
        System.out.println("Digite o email do usuario: ");
        String email = leitor.nextLine();

        Usuario usuario = new Usuario(contUsu++,nome,email);
        bibliotecaRepository.CadastrarUsuario(usuario);
    }

    public void listarUsuarios(){
        if(bibliotecaRepository.getUsuarios().isEmpty()){
            System.out.println("Não há usuários cadastrados");

        }else{
            bibliotecaRepository.getUsuarios().forEach(System.out::println);
        }
    }



}
