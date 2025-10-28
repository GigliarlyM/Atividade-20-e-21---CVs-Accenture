package br.gigliarly;

import java.util.Arrays;

public class Main {
  public static void main(String[] args) {
    // Filme 1
    Filme filme1 = new Filme();
    filme1.setTitulo("Os Vingadores");
    filme1.setDuracaoEmMinutos(142);
    filme1.exibirDuracaoEmHoras();

    // Filme 2
    Filme filme2 = new Filme();
    filme2.setTitulo("Hotel Transilvânia");
    filme2.setDuracaoEmMinutos(93);
    filme2.exibirDuracaoEmHoras();

    System.out.printf("Os filmes em cartaz são %s e %s\n",
            filme1.getTitulo(), filme2.getTitulo());

    // Criando mais 5 filmes
    Filme[] outrosFilmes = {
            new Filme("Titanic", 194),
            new Filme("O Poderoso Chefão", 175),
            new Filme("Interestelar", 169),
            new Filme("Coringa", 122),
            new Filme("Toy Story", 81)
    };

//    Arrays.stream(outrosFilmes).forEach(Filme::exibirDuracaoEmHoras);
    for (Filme filme : outrosFilmes) {
      filme.exibirDuracaoEmHoras();
    }

    // Exibindo todos os títulos
    System.out.print("\nTodos os filmes em cartaz: ");
    System.out.print(filme1.getTitulo() + ", " + filme2.getTitulo());
    for (Filme filme : outrosFilmes) {
      System.out.print(", " + filme.getTitulo());
    }
    System.out.println();
  }
}