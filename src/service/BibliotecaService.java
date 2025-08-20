package service;

import Model.Livro;
import Model.Usuario;

import java.util.List;

public class BibliotecaService {

    private List<Livro> livros;
    private List<Usuario> usuarios;


    public void CadastrarLivro(Livro livro){
        livros.add(livro);
    }

    public void CadastrarUsuario(Usuario usuario){
        usuarios.add(usuario);
    }
}
