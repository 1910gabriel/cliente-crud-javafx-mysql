package edu.curso.controller;

import java.util.List;
import java.util.Observable;
import java.time.LocalDate;
import java.util.ArrayList;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.LongProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import edu.curso.model.Cliente;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import edu.curso.dao.*;



public class ClienteControl {
    
    private ObservableList<Cliente> lista = FXCollections.observableArrayList();

    private ClienteDAO dao = new ClienteDAOImpl();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty email = new SimpleStringProperty("");
    private ObjectProperty<LocalDate> nascimento = new SimpleObjectProperty<>();

    private int contadorID = 1;


    //o pesquisarTodos() no construtor permite que a tabela recupere e mostre os registros do banco de dados já ao iniciar o programa.
    public ClienteControl(){
        pesquisarTodos();
    }
    

    public LongProperty idProperty() {
        return id;
    }


    public StringProperty nomeProperty() {
        return nome;
    }


    public StringProperty emailProperty() {
        return email;
    }


    public ObjectProperty<LocalDate> nascimentoProperty() {
        return nascimento;
    }

    ////o pesquisarTodos() permite que o programa mostre a tabela atualizada (sem o registro apagado) após a exclusão de um cliente.
    public void excluir(Cliente c){

        dao.excluir(c);
        limparCampos();
        pesquisarTodos();
    }


    //recupera os dados do respectivo registro da tabela e exibe no TextField afim de que possam ser alterados.
    public void atualizar(Cliente c){

        this.id.set( c.getId() );
        this.nome.set( c.getNome() );
        this.email.set( c.getEmail() );
        this.nascimento.set( c.getNascimento() );
    }



    public boolean salvar(){

        Cliente c = new Cliente();

        c.setNome( nomeProperty().get() );
        c.setEmail( emailProperty().get() );
        c.setNascimento( nascimentoProperty().get() );


        //Se id = 0 -> Cliente é novo e deve ser salvo, e não atualizado
        if(idProperty().get() == 0){

            Cliente salvo = dao.salvar(c);

            if(salvo == null){
                return false;
            }

            lista.add(salvo);

        }else{

            dao.atualizar(idProperty().get(), c);
        }


        /*pesquisarTodos() permite que a tabela seja atualizada com o novo registro que foi adicionado ou atualizada com os novos dados 
        de um registro já existente após o botão ter sido apertado
        */
        pesquisarTodos();
        limparCampos();
        return true;
    }


    //pesquisa um cliente no banco de dados de acordo com um nome e retorna os dados nos TextsFields
    public void pesquisar(){

        for(Cliente c : lista){

            if((c != null) && (c.getNome().contains( nome.get() ))){

                id.set( c.getId() );
                nome.set ( c.getNome() );
                email.set( c.getEmail() );
                nascimento.set( c.getNascimento() );
            }
        }
    }


    public void limparCampos(){

        this.id.set(0);
        this.nome.set("");
        this.email.set("");
        this.nascimento.set(null);
    }


    
    public void pesquisarTodos(){


        //Apaga todos os dados da lista
        lista.clear();

        /* pega todos os registros da lista que dao.pesquisarTodos() retorna do banco de dados e adiciona à lista retornada (do banco) 
        à lista principal que está ligada à tabela para que a lista principal seja atualizada após alterações/inserções */
        lista.addAll( dao.pesquisarTodos() );

    }
    
    public ObservableList<Cliente> getLista(){
        return this.lista;
    }
}