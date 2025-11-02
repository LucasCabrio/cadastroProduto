# Cadastro de Produtos (Spring Boot + Spring Web + Spring Data JPA + Thymeleaf + Bootstrap + H2 + ViaCEP)

Aplicação web simples para **CRUD de Produtos** com formulário que integra **consulta de CEP (ViaCEP)** e
persistência via **Spring Data JPA** em **H2 em memória**.<br>
Interface server-side com **Thymeleaf** e
layout usando **Bootstrap**.<br>
Cada produto possui **Cliente**, **Descrição**, **Preço** e um **Endereço** (via `@Embedded`).

> **Stack:** Java (JDK 17+), Spring Boot 3, Spring MVC, Spring Data JPA, H2 Database, Thymeleaf, Bootstrap 5.

---

## Tecnologias

- Java 22 • Spring Boot 3.1.4
- Spring MVC, Spring Data JPA, Thymeleaf
- Banco **H2 (in-memory)**
- Integração REST com **ViaCEP**

---

## 🔍 Descrição do Projeto

- **Lista de produtos** com ações de _Listar_, _Cadastrar_, _Editar_ e _Excluir_;
- **Cadastro/Edição** com campos: `id`, `cliente`, `descricao`, `preco` e **endereço embutido** (`cep`, `logradouro`, `complemento`, `bairro`, `localidade`, `uf`);
- **Consulta de CEP** (rota REST `/api/cep/{cep}`) consumindo ViaCEP e preenchendo os campos do endereço no formulário;
- **PRG (Post/Redirect/Get)** no save/delete para evitar reenvio do formulário;
- **H2 Console** habilitado para consultas SQL durante o desenvolvimento.

---

## 📁 Estrutura (Simplificada)

```
docs/
 └─ images/
     ├─ Produtos.png
     ├─ Cadastro.png
     └─ Edição.png
     └─ Exclusão.png
     └─ Console.png
     └─ Inserir.png
     └─ Deletar.png
src/
 └─ main/
    ├─ java/org/example/
    │   ├─ controller/
    │   │   ├─ LojaController.java       <-- rotas web (/, /add, /edit/{id}, /save, /delete/{id})
    │   │   └─ CepController.java        <-- API REST /api/cep/{cep}
    │   ├─ model/
    │   │   ├─ Produto.java              <-- entidade Produto + @Embedded Endereco
    │   │   └─ Endereco.java             <-- objeto incorporado (cep, logradouro, ...)
    │   ├─ repository/
    │   │   └─ ProdutoRepository.java
    │   ├─ service/
    │   │   ├─ ProdutoService.java
    │   │   └─ CepService.java           <-- consulta ViaCEP
    │   └─ ProdutoApplication.java       <-- classe main
    └─ resources/
        ├─ templates/
        │   ├─ produto.html              <-- listagem
        │   └─ produtoAdd.html           <-- formulário
        └─ application.properties
README.md
pom.xml
```

---

## ▶️ Passos para Executar

### 1) Pré‑requisitos
- **JDK 17+** (recomendado 17, 21 ou superior)
- **Maven 3.8+**
- Porta **8080** livre no sistema

### 2) Clonar / Abrir no IDE
- Importe o projeto no **IntelliJ** ou **Eclipse** como projeto **Maven**.
- Garanta que a linguagem está usando o JDK instalado (Project SDK).

### 3) Executar (via Maven)
```bash
# na raiz do projeto
mvn spring-boot:run
```
ou gerar o jar:
```bash
mvn clean package
java -jar target/*.jar
```

### 4) Acessar
- **App**: http://localhost:8080  
- **H2 Console**: http://localhost:8080/h2-console  
  - **JDBC URL**: `jdbc:h2:mem:bancodb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`  
  - **User**: `sa`  
  - **Password**: `123`
- **API ViaCEP (proxy da app):** `GET /api/cep/{cep}`  
  Ex.: `http://localhost:8080/api/cep/14820470`

> **Observação:**<br>
O banco H2 é **em memória**.<br>
Ao reiniciar a aplicação, os dados são recriados.<br>
Insira produtos pela UI ou via H2 Console durante a sessão.

---

## ⚙️ Configurações importantes

Arquivo `application.properties`:
```properties
spring.datasource.url=jdbc:h2:mem:bancodb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=123

spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.thymeleaf.cache=false
```

> O padrão **PRG** foi aplicado no `LojaController` (métodos `/save` e `/delete`) para evitar duplicações de registros quando o navegador recarrega a página após um POST.

---

## 🧭 Como Usar

### CRUD de Produto pela UI:
  - **Listagem**: `GET /` apresenta todos os produtos.
  - **Novo**: botão **Adicionar** abre o formulário (`/add`).
  - **Editar**: botão **Editar** por linha (`/edit/{id}`).
  - **Salvar**: `POST /save` (usa PRG e redireciona para `/`) (usa PRG: `redirect:/`).
  - **Excluir**: `GET /delete/{id}` (redireciona para `/`) (exclui PRG).

### API de CEP (ViaCEP)
- `GET /api/cep/{cep}` (somente dígitos).  
  Retorna JSON com endereço. No formulário, digite o CEP e saia do campo (**blur**) para preencher automaticamente.
- **Busca de endereço por CEP** no formulário (evento `blur` do campo CEP chama `/api/cep/{cep}`).

### TESTES RÁPIDOS NO H2 CONSOLE

Exemplos:

```sql
-- Inserir
INSERT INTO PRODUTO (CLIENTE, DESCRICAO, PRECO) VALUES ('JOÃO PAULO','BERMUDA OAKLEY',200.00);
INSERT INTO PRODUTO (CLIENTE, DESCRICAO, PRECO) VALUES ('MARIA','VESTIDO',150.00);

-- Listar
SELECT * FROM PRODUTO;

-- Apagar
DELETE FROM PRODUTO WHERE ID = 1;
```
> Dica: se você inserir direto no H2 e também pela UI, lembre-se de **atualizar a página após um POST pois devido ao PRG o item não duplica o envio**. O projeto já usa PRG no `/save` e `/delete`.

---

## 🖼️ Prints das Telas

### UI

- **Listagem de Produtos**<br><br>

  ![Lista de Produtos](docs/images/Produtos.png)
  <br><br>

- **Formulário de Produto (Cadastro - UI)**<br><br>
  ![Formulário de Produto](docs/images/Cadastro.png)
  <br><br>

- **Formulário de Produto (Edição - UI)**<br><br>
  ![Formulário de Produto](docs/images/Edição.png)
  <br><br>

- **Formulário de Produto (Exclusão - UI)**<br><br>
  ![Formulário de Produto](docs/images/Exclusão.png)
  <br><br>

### H2 CONSOLE

- **H2 Console Conectado**<br><br>
  ![H2 Console](docs/images/Console.png)
  <br><br>

- **H2 Console Conectado (Inserir)**<br><br>
  ![H2 Console](docs/images/Inserir.png)
  <br><br>

- **H2 Console Conectado (Deletar)**<br><br>
  ![H2 Console](docs/images/Deletar.png)
  <br><br>

## ❓ Troubleshooting

- **Registros “duplicando” após salvar**: verifique se o método `save` retorna `redirect:/` (PRG). Evite atualizar a página em `/save`.
- **H2 não mostra dados**: lembre que é **em memória**; insira itens novamente após reiniciar a app.
- **ViaCEP não retorna**: teste o endpoint `/api/cep/01001000`. Cheque firewall/proxy.
- **Porta 8080 ocupada**: altere com `server.port=8081` (em `application.properties`).

---

## 📜 Licença
Uso acadêmico/educacional.