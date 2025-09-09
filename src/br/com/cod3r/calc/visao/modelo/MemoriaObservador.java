package br.com.cod3r.calc.visao.modelo;

@FunctionalInterface
public interface MemoriaObservador {

    void valorAlterado (String novoValor);
}
