package Classes;

import java.util.ArrayList;
import java.util.List;

public class Livro {
    private int id;
    private String titulo;
    private boolean disponivel;
    private Autor autor;

    public Livro(int id, String titulo, Autor autor) {
        this.id = id;
        this.autor = autor;
        this.disponivel = true;
        this.titulo = titulo;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String isDisponivel() {
        if(disponivel){
            return "Sim";
        };
        return "Não";
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}
