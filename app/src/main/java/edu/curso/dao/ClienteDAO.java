package edu.curso.dao;

import edu.curso.model.Cliente;
import java.util.List;


public interface ClienteDAO {
    
    public abstract Cliente salvar(Cliente c);

    public abstract void atualizar(long id, Cliente c);

    List<Cliente> pesquisarTodos();

    void excluir(Cliente c);
}
