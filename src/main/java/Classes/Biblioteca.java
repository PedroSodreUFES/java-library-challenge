package Classes;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;
    private List<Autor> autores;

    public Biblioteca() {
        this.livros = new ArrayList<>();
        this.autores = new ArrayList<>();
    }

    public void addLivro(Livro livro){
        livros.add(livro);
    }

    public void addAutor(Autor autor){
        autores.add(autor);
    }

    public void printMenu(){
        System.out.println("Qual dos livros você deseja escolher:");
        for(Livro x:livros){
            if(x.isDisponivel().equals("Sim")) {
                System.out.printf("Livro: %s | Disponível: %s | Id: %d | Autor: %s\n", x.getTitulo(), x.isDisponivel(), x.getId(), x.getAutor().getNome());
            }
        }
        System.out.println("Digite o id do livro que você deseja pegar: ");
    }

    public void pegaLivroPorId(Integer id){
        for(Livro l: livros){
            if(l.getId() == id){
                if(l.isDisponivel().equals("Não")){
                    System.out.printf("Livro %s não está disponível para empréstimo!\n", l.getTitulo());
                } else {
                    l.setDisponivel(false);
                    System.out.printf("Livro %s foi emprestado para você!\n", l.getTitulo());
                }
                return;
            }
        }
        System.out.println("Livro não encontrado!");
    }
}
