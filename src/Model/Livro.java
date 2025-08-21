package Model;

public class Livro {

    private Integer ID;
    private String titulo;
    private String autor;
    private Boolean emprestado;

    public Livro(Integer ID, String titulo, String autor) {
        this.ID = ID;
        this.titulo = titulo;
        this.autor = autor;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Boolean getEmprestado() {
        return emprestado;
    }

    public void setEmprestado(Boolean emprestado) {
        this.emprestado = emprestado;
    }


    @Override
    public String toString() {
        return "Model.Livro{" +
                "ID=" + ID +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                '}';
    }
}
