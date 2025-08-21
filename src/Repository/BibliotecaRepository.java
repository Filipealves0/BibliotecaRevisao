package Repository;

import Model.Livro;
import Model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaRepository {

    private List<Livro> livros  = new ArrayList<Livro>();
    private List<Usuario> usuarios=new ArrayList<Usuario>();


    public void CadastrarLivro(Livro livro){
        livros.add(livro);
    }

    public void CadastrarUsuario(Usuario usuario){
        usuarios.add(usuario);
    }


    public List<Livro> getLivros(){
        return livros;
    }

    public List<Usuario> getUsuarios(){
        return usuarios;
    }
}
