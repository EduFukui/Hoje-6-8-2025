package Model;

public class Livro {
    private int id_livro;
    private String Titulo;
    private String Genero;
    private String Autor;
    private String ISBN;

    public Livro(int id_livro, String titulo, String genero, String autor, String ISBN) {
        this.id_livro = id_livro;
        Titulo = titulo;
        Genero = genero;
        Autor = autor;
        this.ISBN = ISBN;
    }

    public Livro(String titulo, String genero, String autor, String ISBN) {
        Titulo = titulo;
        Genero = genero;
        Autor = autor;
        this.ISBN = ISBN;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String autor) {
        Autor = autor;
    }

    public String getGenero() {
        return Genero;
    }

    public void setGenero(String genero) {
        Genero = genero;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public int getId_livro() {
        return id_livro;
    }

    public void setId_livro(int id_livro) {
        this.id_livro = id_livro;
    }

    @Override
    public String toString() {
        return "Dinossauro [ID_livro=" + id_livro + ", Titulo=" + Titulo + ", Genero=" + Genero +
                ", Autor=" +Autor+ ", ISBN=" +ISBN+"]";
    }
}
