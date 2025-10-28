package br.gigliarly;

import org.junit.Test;
import static org.junit.Assert.*;

public class FilmeTest {

  @Test
  public void testConstrutorPadrao() {
    Filme filme = new Filme();
    assertNull(filme.getTitulo());
    assertEquals(0, filme.getDuracaoEmMinutos());
  }

  @Test
  public void testConstrutorParametrizado() {
    Filme filme = new Filme("Titanic", 194);
    assertEquals("Titanic", filme.getTitulo());
    assertEquals(194, filme.getDuracaoEmMinutos());
  }

  @Test
  public void testSettersEGetters() {
    Filme filme = new Filme();
    filme.setTitulo("Avatar");
    filme.setDuracaoEmMinutos(162);

    assertEquals("Avatar", filme.getTitulo());
    assertEquals(162, filme.getDuracaoEmMinutos());
  }

  @Test
  public void testSetDuracaoEmMinutosNegativa() {
    Filme filme = new Filme();
    filme.setDuracaoEmMinutos(-10);
    assertEquals(0, filme.getDuracaoEmMinutos());
  }

  @Test
  public void testSetDuracaoEmMinutosZero() {
    Filme filme = new Filme();
    filme.setDuracaoEmMinutos(0);
    assertEquals(0, filme.getDuracaoEmMinutos());
  }

  // TESTES SIMPLIFICADOS - Sem necessidade de capturar System.out
  @Test
  public void testGetDuracaoFormatada() {
    Filme filme = new Filme("Titanic", 194);
    String resultado = filme.getDuracaoFormatada();
    assertEquals("O filme Titanic possui 3 horas e 14 minutos de duração", resultado);
  }

  @Test
  public void testGetDuracaoFormatadaComValoresDiferentes() {
    Filme filme = new Filme("Teste", 90);
    String resultado = filme.getDuracaoFormatada();
    assertEquals("O filme Teste possui 1 horas e 30 minutos de duração", resultado);
  }

  @Test
  public void testGetDuracaoFormatadaComMinutosExatos() {
    Filme filme = new Filme("Filme Exato", 120);
    String resultado = filme.getDuracaoFormatada();
    assertEquals("O filme Filme Exato possui 2 horas e 0 minutos de duração", resultado);
  }

  @Test
  public void testGetDuracaoFormatadaComMenosDeUmaHora() {
    Filme filme = new Filme("Curta", 45);
    String resultado = filme.getDuracaoFormatada();
    assertEquals("O filme Curta possui 0 horas e 45 minutos de duração", resultado);
  }

  @Test
  public void testGetDuracaoFormatadaComTituloVazio() {
    Filme filme = new Filme("", 100);
    String resultado = filme.getDuracaoFormatada();
    assertEquals("O filme  possui 1 horas e 40 minutos de duração", resultado);
  }
}