package edu.curso.view;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.beans.binding.Bindings;
import javafx.util.converter.LocalDateStringConverter;
import javafx.util.converter.NumberStringConverter;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;
import javafx.util.Callback;
import javafx.beans.property.ReadOnlyStringWrapper;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import edu.curso.controller.ClienteControl;
import edu.curso.model.Cliente;

public class ClienteView extends Application{

    private ClienteControl control = new ClienteControl();
    private TableView<Cliente> table = new TableView<>();
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void start(Stage stage){

        BorderPane bp = new BorderPane();
        GridPane gp = new GridPane();

        Scene scn = new Scene(bp, 600, 400);

        stage.setScene(scn);

        //Criação de Botões
        Button btnSalvar = new Button("Salvar");
        Button btnPesquisar = new Button("Pesquisar");
        Button btnLimpar = new Button("Limpar");


        //Criação de Texts Field
        TextField txtID = new TextField();
        txtID.setEditable(false);
        txtID.setPrefWidth(250);

        TextField txtNome = new TextField();
        txtNome.setPrefWidth(250);

        TextField txtEmail = new TextField();
        txtEmail.setPrefWidth(250);

        TextField txtNascimento = new TextField();
        txtNascimento.setPrefWidth(250);


        //Adicionando TextField ao BorderPane
        gp.add(txtID, 1, 0);
        gp.add(txtNome, 1, 1);
        gp.add(txtEmail, 1, 2);
        gp.add(txtNascimento, 1, 3);


        //Adicionando LABELS ao BorderPane 
        gp.add(new Label("ID:"), 0, 0);
        gp.add(new Label("Nome:"), 0, 1);
        gp.add(new Label("Email:"), 0, 2);
        gp.add(new Label("Nascimento:"), 0, 3);


        //Add Botões ao BorderPane
        gp.add(btnSalvar, 0, 4);
        gp.add(btnPesquisar, 1, 4);
        gp.add(btnLimpar, 2, 4);


        //Criação de Colunas da tabela
        TableColumn<Cliente, String> colNome = new TableColumn<>("NOME");
        colNome.setCellValueFactory(item -> new ReadOnlyStringWrapper(item.getValue().getNome()));

        TableColumn<Cliente, String> colEmail = new TableColumn<>("EMAIL");
        colEmail.setCellValueFactory(item -> new ReadOnlyStringWrapper(item.getValue().getEmail()));

        TableColumn<Cliente, String> colNascimento = new TableColumn<>("NASCIMENTO");
        colNascimento.setCellValueFactory(item -> new ReadOnlyStringWrapper(item.getValue().getNascimento().format(formatter)));

        TableColumn<Cliente, Void> colAcoes = new TableColumn<>("AÇÕES");


        //BINDINGS: Comunicação entre os TextsFields e as propriedades do Control
        Bindings.bindBidirectional(txtID.textProperty(), control.idProperty(), new NumberStringConverter());
        Bindings.bindBidirectional(txtNome.textProperty(), control.nomeProperty());
        Bindings.bindBidirectional(txtEmail.textProperty(), control.emailProperty());
        Bindings.bindBidirectional(txtNascimento.textProperty(), control.nascimentoProperty(), new LocalDateStringConverter(formatter, formatter));


        //Ação do botão Salvar
        btnSalvar.setOnAction(event -> {

            if (control.salvar()) { 
                new Alert(
                    Alert.AlertType.INFORMATION, "Contato salvo com sucesso",
                    ButtonType.OK
                ).showAndWait();

            }else{

                new Alert(
                    Alert.AlertType.ERROR, "Não foi possível salvar o contato",
                    ButtonType.OK
                ).showAndWait();                
            }            
        });


        //Ação do botão pesquisar
        btnPesquisar.setOnAction(event -> control.pesquisar() );


        //Ação do botão Limpar
        btnLimpar.setOnAction(event -> control.limparCampos());


        //CALLBACK: Criação e modelagem das células da coluna "Ações" (Callback recebe uma coluna e retorna uma célula)
        Callback< TableColumn<Cliente, Void>, TableCell<Cliente, Void> > callBack = new Callback<>() {
            
            @Override 
            public TableCell<Cliente, Void> call( TableColumn<Cliente, Void> coluna){

                TableCell<Cliente, Void> celula = new TableCell<>(){

                    
                    //Criação dos botões das células da coluna Ação
                    private final Button btnExcluir = new Button( "Excluir");
                    private final Button btnAtualizar = new Button( "Atualizar");
                    private final HBox painelBotoes = new HBox();

                    {

                        //Ação do botão excluir
                        btnExcluir.setOnAction( e -> { 

                            control.excluir( getTableRow().getItem() );
                        });


                        //Ação do botão atualizar
                        btnAtualizar.setOnAction( e -> {

                            control.atualizar( getTableRow().getItem() );
                        });
                        
                        
                        //Inserindo os botões atualizar e excluir ao painel HBox da célula
                        painelBotoes.getChildren().addAll( btnAtualizar, btnExcluir );
                    }


                    @Override
                    protected void updateItem(Void item, boolean empty){
                        
                        //Atualiza o estado da célula
                        super.updateItem( item, empty );
                        
                        //Se houver um registro inserido naquela linha da tabela, adicone o painel com os botões "atualizar" e "excluir" na coluna Ações
                        if (!empty) { 
                            setGraphic( painelBotoes  );
                        
                        } else { 
                            setGraphic( null );
                        }
                    }
                };

                //retorna a célula
                return celula;
            }            
        };


        //efetivamente define como as células da coluna colAcoes serão construídas e exibidas, utilizando as instruções que você definiu no objeto callBack.
        colAcoes.setCellFactory(callBack);


        //permite que, ao clicar em uma linha da tabela, os dados do registro apareça nos TextsFields
        table.getSelectionModel().selectedItemProperty().addListener(
            (obs, antigo, novo) -> { 
                if (novo != null) {
                    txtID.setText(String.valueOf(novo.getId())); 
                    txtNome.setText( novo.getNome() );
                    txtEmail.setText( novo.getEmail() );
                    txtNascimento.setText( novo.getNascimento().format(formatter) );
                }
            }
        );


        //determina a lista como fonte de dados na tabela
        table.setItems( control.getLista() );
        
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        
        //adiciona às colunas à tabela
        table.getColumns().addAll(colNome, colEmail, colNascimento, colAcoes);


        bp.setTop(gp);
        bp.setCenter(table);

        stage.setTitle("Cadastro de clientes");
        stage.show();
    }



    public static void main(String[] args) {
        
        Application.launch(ClienteView.class, args);
    }

    
}
