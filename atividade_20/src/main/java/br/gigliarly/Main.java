package br.gigliarly;

public class Main {
  public static void main(String[] args) {
    Livro livrofavorito = new Livro();

    livrofavorito.setTitulo("O Pequeno Príncipe");
    livrofavorito.setQtdPaginas(98);
    System.out.printf("O livro %s possui %d páginas\n",
            livrofavorito.getTitulo(), livrofavorito.getQtdPaginas());

    livrofavorito.setPaginasLidas(20);
    livrofavorito.verificarProgresso();

    livrofavorito.setPaginasLidas(50);
    livrofavorito.verificarProgresso();

    // Criando mais 10 livros
    for (int i = 1; i <= 10; i++) {
      Livro livro = new Livro();
      livro.setTitulo("Livro " + i);
      livro.setQtdPaginas(100 + i * 10);
      livro.setPaginasLidas(i * 5);

      System.out.printf("\nO livro %s possui %d páginas\n",
              livro.getTitulo(), livro.getQtdPaginas());
      livro.verificarProgresso();
    }
  }
}
