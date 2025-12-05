package br.com.sistemapi.dao;

import java.util.List;

public interface ICrudDAO<T> {
    void salvar(T t);
    void atualizar(T t);
    void remover(int id);
    List<T> listar();
}
