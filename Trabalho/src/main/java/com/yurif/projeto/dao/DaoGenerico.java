package com.yurif.projeto.dao;

import java.util.List;
import java.util.Optional;

public interface DaoGenerico<V> {
    V cadastrar(V obj);
    Optional<V> remover(Integer numero);
    Optional<V> recuperar(Integer numero);
    List<V> recuperarTodos();
    boolean vazio();
}
