# Cliente CRUD JavaFX MySQL

Aplicação desktop para cadastro e gerenciamento de clientes, desenvolvida em Java com interface gráfica JavaFX e banco de dados MySQL.

O projeto utiliza JDBC para comunicação com o banco de dados e organiza suas responsabilidades em camadas, seguindo uma estrutura baseada no padrão MVC e na camada DAO para acesso aos dados.

## Tecnologias utilizadas

- Java 25
- JavaFX
- MySQL
- JDBC
- Gradle
- MySQL Connector/J 9.5.0

## Funcionalidades

- Cadastro de clientes
- Consulta e listagem de clientes
- Atualização de dados
- Exclusão de registros
- Armazenamento dos dados no MySQL

## Organização do projeto

```text
app/src/main/java/edu/curso/
├── controller/
│   └── ClienteControl.java
├── dao/
│   ├── ClienteDAO.java
│   └── ClienteDAOImpl.java
├── model/
│   └── Cliente.java
└── view/
    └── ClienteView.java
```

### Responsabilidades das camadas

- **Model:** representa os dados dos clientes.
- **View:** implementa a interface gráfica com JavaFX.
- **Controller:** coordena as interações entre a interface e as operações do sistema.
- **DAO:** define e implementa as operações de acesso ao banco de dados.

## Banco de dados

O projeto utiliza um banco de dados MySQL chamado `crud_cliente`, com uma tabela `Cliente` contendo os campos:

- `id`: identificador do cliente.
- `nome`: nome do cliente.
- `email`: endereço de e-mail.
- `nascimento`: data de nascimento.

Antes de executar a aplicação, é necessário configurar o MySQL e criar o banco de dados e a tabela conforme a estrutura esperada pelo código.

## Como executar

1. Instale o JDK 25 e o MySQL.
2. Configure o banco de dados `crud_cliente` e a tabela `Cliente`.
3. Configure as credenciais de acesso por meio das variáveis de ambiente `DB_URL`, `DB_USER` e `DB_PASSWORD`.
4. Abra um terminal na pasta raiz do projeto.
5. Execute a aplicação com o Gradle Wrapper:

```powershell
.\gradlew.bat :app:run
```

## Objetivo

Projeto acadêmico desenvolvido para praticar Java, programação orientada a objetos, interfaces gráficas, JDBC, persistência de dados e organização de código em camadas.


## Capturas de tela
![Tela principal do sistema](docs/Captura de tela interface (2).png)