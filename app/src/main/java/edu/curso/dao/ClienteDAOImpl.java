package edu.curso.dao;

import edu.curso.model.Cliente;
import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ClienteDAOImpl implements ClienteDAO {
    
    private Connection con;


    //Faz a conexão com o banco após instância dessa classe.
    public ClienteDAOImpl(){

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = System.getenv("DB_URL");
            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");


            con = DriverManager.getConnection(url, user, password);


            System.out.println("DAO criado: ");
            System.out.println("Conectado ao database");


        }catch(Exception e){

            System.out.println("Erro ao conectar no database");

            e.printStackTrace();
        }    
    }

    @Override
    public Cliente salvar(Cliente c){

        try{

            
            String sql = "INSERT INTO Cliente( Nome, Email, Nascimento ) VALUES (?, ?, ?)";


            //prepara o comando SQL e permite recuperar a chave primária gerada automaticamente pelo banco de dados.
            PreparedStatement stmt = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS
            );


            //Manda os dados corretos na ordem certa do INSERT INTO...
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getEmail());
            stmt.setObject(3, c.getNascimento());
            stmt.executeUpdate();

            /* ResultSet: é a classe JDBC utilizada para representar um conjunto de resultados.

                rs: é a variável que receberá esse conjunto de resultados.      
            */
            try (ResultSet rs = stmt.getGeneratedKeys()) {

                if (rs.next()) {

                    long idGerado = rs.getLong(1);

                    c.setId( idGerado );
                    
                    System.out.println("ID inserido: " + idGerado);
                }
            }

            System.out.println("Contato atualizado na tabela!");
            return c;

        }catch(Exception e){

            System.out.println("Erro ao conectar no database");
            e.printStackTrace();
        }

        return null;
    }


    @Override
    public void atualizar(long id, Cliente c){

        try{

            String sql = "UPDATE Cliente SET nome=?, email=?, nascimento=? WHERE id=?";

            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getEmail());
            stmt.setObject(3, c.getNascimento());
            stmt.setLong(4, id);
            stmt.executeUpdate();

            System.out.println("Contato atualizado na tabela");

        }catch(Exception e){

            System.out.println("Erro ao conectar no banco de dados.");
            e.printStackTrace();
        }

    }


    @Override 
    public List<Cliente> pesquisarTodos(){

        List<Cliente> lista = new ArrayList<>();

        try{

            String sql = "SELECT * FROM Cliente";
            PreparedStatement stmt = con.prepareStatement(sql);


            //rs: é a variável que receberá esse conjunto de resultados (nesse caso a lista de registros do banco (gerados por "SELECT * FROM Cliente")).
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){

                Cliente c = new Cliente();

                c.setId( rs.getLong("id"));
                c.setNome(rs.getString("nome"));
                c.setEmail(rs.getString("email"));
                c.setNascimento(rs.getDate("nascimento").toLocalDate());

                lista.add(c);
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return lista;
    }


    @Override
    public void excluir(Cliente c){

        try{
            String sql = "DELETE FROM Cliente WHERE id=?";


            /* Ao chamar prepareStatement(), você entrega a instrução SQL ao JDBC por meio da conexão con, 
            solicitando a criação de um PreparedStatement
            */
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setLong(1, c.getId());
            stmt.executeUpdate();

            System.out.println("Contato excluído com sucesso.");

        }catch(Exception e){
            
            System.out.println("Não foi possível se conectar ao banco de dados.");
            e.printStackTrace();
        }
    }

}
