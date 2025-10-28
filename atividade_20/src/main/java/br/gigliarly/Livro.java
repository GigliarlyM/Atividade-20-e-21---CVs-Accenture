package br.gigliarly;

public class Livro {
  private String titulo;
  private int qtdPaginas;
  private int paginasLidas;

  public Livro() {
  }

  public Livro(String titulo, int qtdPaginas) {
    this.titulo = titulo;
    this.qtdPaginas = qtdPaginas;
  }

  // Getters e Setters
  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public int getQtdPaginas() {
    return qtdPaginas;
  }

  public void setQtdPaginas(int qtdPaginas) {
    if (qtdPaginas > 0) this.qtdPaginas = qtdPaginas;
  }

  public int getPaginasLidas() {
    return paginasLidas;
  }

  public void setPaginasLidas(int paginasLidas) {
    if (paginasLidas >= 0) this.paginasLidas = paginasLidas;
  }

  public void verificarProgresso() {
    if (qtdPaginas <= 0) {
      System.out.println("Livro não possui páginas");
      return;
    }
    double porcentagem = (paginasLidas * 100.0) / qtdPaginas;
    System.out.printf("Você já leu %.1f%% do livro\n", porcentagem);
  }
}