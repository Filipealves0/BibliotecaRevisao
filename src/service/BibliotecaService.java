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

    public void RemoverUsuario(Usuario usuario){
        usuarios.remove(usuario);
    }

    public void RemoverLivro(Livro livro){
        livros.remove(livro);
    }

    public List<Livro> getLivros(){
        return livros;
    }

    public List<Usuario> getUsuarios(){
        return usuarios;
    }



    

}
