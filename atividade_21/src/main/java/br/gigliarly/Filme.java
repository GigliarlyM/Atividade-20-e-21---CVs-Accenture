package br.gigliarly;

public class Filme {
  private String titulo;
  private int duracaoEmMinutos;

  public Filme() {}

  public Filme(String titulo, int duracaoEmMinutos) {
    this.titulo = titulo;
    this.duracaoEmMinutos = duracaoEmMinutos;
  }

  public String getTitulo() { return titulo; }
  public void setTitulo(String titulo) { this.titulo = titulo; }

  public int getDuracaoEmMinutos() { return duracaoEmMinutos; }
  public void setDuracaoEmMinutos(int duracaoEmMinutos) {
    if(duracaoEmMinutos > 0) this.duracaoEmMinutos = duracaoEmMinutos;
  }

  // Metodo para ser melhor utilizado nos testes
  public String getDuracaoFormatada() {
    int horas = duracaoEmMinutos / 60;
    int minutos = duracaoEmMinutos % 60;
    return String.format("O filme %s possui %d horas e %d minutos de duração",
            titulo, horas, minutos);
  }

  public void exibirDuracaoEmHoras() {
    System.out.println(getDuracaoFormatada());
  }
}