package org.example;

import Classes.Autor;
import Classes.Biblioteca;
import Classes.Livro;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Cria biblioteca
        Biblioteca biblioteca = new Biblioteca();

        // Criando e adicionando autores na biblioteca
        Autor machado = new Autor("Machado de Assis", 1);
        Autor kafka = new Autor("Franz Kafka", 2);
        Autor limaBarreto = new Autor("Lima Barreto", 3);
        biblioteca.addAutor(machado);
        biblioteca.addAutor(kafka);
        biblioteca.addAutor(limaBarreto);

        // Criando livros e os adicionando na biblioteca
        Livro tristeFim = new Livro(1, "Triste Fim de Policarpo Quaresma", limaBarreto);
        Livro memoriasPostumas = new Livro(2, "Memórias Póstumas de Brás Cubas", machado);
        Livro quincasBorba = new Livro(3, "Quincas Borba", machado);
        Livro oProcesso = new Livro(4, "O Processo", kafka);
        oProcesso.setDisponivel(false);
        Livro metamorfose = new Livro(5, "A metamorfose", kafka);
        biblioteca.addLivro(tristeFim);
        biblioteca.addLivro(memoriasPostumas);
        biblioteca.addLivro(quincasBorba);
        biblioteca.addLivro(oProcesso);
        biblioteca.addLivro(metamorfose);

        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.print("Deseja pegar um livro? Digite Sim ou Não: ");
            String option = scanner.next();

            if(option.equals("Sim")){
                biblioteca.printMenu();
                Integer id = scanner.nextInt();
                biblioteca.pegaLivroPorId(id);
            }

            else if(option.equals("Não")){
                System.out.println("Ok! Encerrando o sistema!");
                break;
            }

            else {
                System.out.println("Não entendi sua resposta, tente novamente!");
            }
        }

        scanner.close();
    }
}