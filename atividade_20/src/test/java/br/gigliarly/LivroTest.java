package br.gigliarly;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class LivroTest {

  @Test
  public void testConstrutorPadrao() {
    Livro livro = new Livro();
    assertNull(livro.getTitulo());
    assertEquals(0, livro.getQtdPaginas());
    assertEquals(0, livro.getPaginasLidas());
  }

  @Test
  public void testConstrutorParametrizado() {
    Livro livro = new Livro("Java", 300);
    assertEquals("Java", livro.getTitulo());
    assertEquals(300, livro.getQtdPaginas());
    assertEquals(0, livro.getPaginasLidas());
  }

  @Test
  public void testSettersEGetters() {
    Livro livro = new Livro();
    livro.setTitulo("Clean Code");
    livro.setQtdPaginas(200);
    livro.setPaginasLidas(50);

    assertEquals("Clean Code", livro.getTitulo());
    assertEquals(200, livro.getQtdPaginas());
    assertEquals(50, livro.getPaginasLidas());
  }

  @Test
  public void testSetPaginasLidasNegativas() {
    Livro livro = new Livro();
    livro.setPaginasLidas(-5);
    assertEquals(0, livro.getPaginasLidas());
  }

  @Test
  public void testSetQtdPaginasZero() {
    Livro livro = new Livro();
    livro.setQtdPaginas(0);
    assertEquals(0, livro.getQtdPaginas());
  }

  @Test
  public void testVerificarProgresso() {
    Livro livro = new Livro("Teste", 100);
    livro.setPaginasLidas(25);

    // Testa cálculo de 25%
    livro.verificarProgresso(); // Deve imprimir 25.0%

    livro.setPaginasLidas(100);
    livro.verificarProgresso(); // Deve imprimir 100.0%
  }

  @Test
  public void testVerificarProgressoComZeroPaginas() {
    Livro livro = new Livro("Livro Vazio", 0);
    livro.verificarProgresso(); // Não deve gerar exceção
  }
}
