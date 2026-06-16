# 🎮 LUZA GAMES — Sistema de Classificação de Jogos

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Java%20Swing-UI-blue?style=for-the-badge)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-336791?style=for-the-badge&logo=postgresql&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ%20IDEA-IDE-000000?style=for-the-badge&logo=intellij-idea&logoColor=white)
![Status](https://img.shields.io/badge/Status-Conclu%C3%ADdo-success?style=for-the-badge)

Aplicação desktop desenvolvida em **Java** com interface gráfica **Swing** e banco de dados **PostgreSQL**, com tema visual cyberpunk/dark.

## 📋 Sobre o projeto

Sistema CRUD completo para catalogar e classificar jogos por gênero, com autenticação de usuários e controle de acesso baseado em perfil (admin/comum).

Desenvolvido como projeto prático da disciplina de **Análise e Desenvolvimento de Sistemas** no **IFRS – Instituto Federal do Rio Grande do Sul**.

##
<details>
<summary><h2>📸 Imagens do Projeto</h2></summary>

- Tela Login:
<img width="1328" height="716" alt="image" src="https://github.com/user-attachments/assets/3a415047-d8e7-4f13-855d-d0ba0ee0311b" />

- Tela Registro Novo Usuário:
<img width="1315" height="711" alt="image" src="https://github.com/user-attachments/assets/3c77ebb4-2b0b-4334-ad18-3d8a50d452aa" />

- Tela de Início: <br>

Admin:
<img width="1346" height="712" alt="image" src="https://github.com/user-attachments/assets/6e922c47-faf6-42db-879e-c33de731ce10" />

Normal:
<img width="1324" height="704" alt="image" src="https://github.com/user-attachments/assets/9dd025f6-732a-4a20-99f5-256fd9ae3c63" />

- Tela Jogos: <br>

Admin:
<img width="1355" height="728" alt="image" src="https://github.com/user-attachments/assets/0949bfb9-64cc-4694-aa5e-67c13086adb3" />

Normal:
<img width="1360" height="730" alt="image" src="https://github.com/user-attachments/assets/2e039aee-ed79-44d6-8a57-532ad66e70cb" />

- Tela Gêneros: (Somente Admin)
<img width="1350" height="730" alt="image" src="https://github.com/user-attachments/assets/788b2a37-1208-46c1-9272-608bc7e0178a" />

- Tela Usuários: (Somente Admin)
<img width="1353" height="735" alt="image" src="https://github.com/user-attachments/assets/191f5b38-3ebd-492c-aca6-905916e26fd4" />

</details>

## ✨ Funcionalidades

- 🔐 **Autenticação** — login com validação de credenciais e controle de sessão
- 👤 **Gerenciamento de usuários** — CRUD completo, acessível apenas para administradores
- 🎮 **Gerenciamento de jogos** — cadastro, edição e remoção com vínculo a gêneros
- 🏷️ **Gerenciamento de gêneros** — cadastro dos gêneros disponíveis (Ação, RPG, FPS, etc.)
- 🎨 **Interface cyberpunk** — tema dark com paleta cyan/azul neon, componentes Swing customizados

## 🛠️ Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 21 |
| Java Swing | (nativo JDK) |
| PostgreSQL | 15+ |
| JDBC Driver (postgresql) | 42.7.3 |
| Maven | 3.x |

## 🗂️ Estrutura do projeto

```
src/main/java/org/example/
├── db/
│   └── Conexao.java          # Configuração da conexão JDBC
├── model/
│   ├── Usuario.java
│   ├── Jogos.java
│   └── Genero.java
├── dao/
│   ├── UsuarioDAO.java
│   ├── JogosDAO.java
│   └── GeneroDAO.java
└── view/
    ├── TelaLogin.java
    ├── TelaInicial.java
    ├── TelaUsuarios.java     # Restrita a admins
    ├── TelaJogos.java
    └── TelaGenero.java
```

## ⚙️ Como executar

### Pré-requisitos

- JDK 21+
- Maven 3.x
- PostgreSQL instalado e rodando

### 1. Configurar o banco de dados

Execute o script SQL disponível em `src/main/java/org/example/SistemaClassificacaoJogos.sql`:

```sql
-- Cria as tabelas usuario, genero e jogo
-- Insere dados iniciais (gêneros e usuário admin)
```

### 2. Configurar a conexão

Edite o arquivo `src/main/java/org/example/db/Conexao.java` com suas credenciais locais:

```java
public static final String URL     = "URL DO SEU BANCO";
public static final String USUARIO = "SEU USUARIO";
public static final String SENHA   = "SUA SENHA";
```

> ⚠️ O arquivo já vem com placeholders — basta substituir pelos dados do seu PostgreSQL local.

### 3. Executar com Maven

```bash
mvn compile
mvn exec:java -Dexec.mainClass="org.example.view.TelaLogin"
```

Ou importe no IntelliJ IDEA e execute diretamente.

### Credenciais padrão (criadas pelo script SQL)

| Usuário | Senha | Perfil |
|---|---|---|
| admin | 123 | Administrador |

> ⚠️ Recomenda-se alterar a senha do admin após o primeiro acesso.

## 📸 Telas

| Tela | Descrição |
|---|---|
| **TelaLogin** | Autenticação com visual cyberpunk e borda neon |
| **TelaInicial** | Menu de navegação principal pós-login |
| **TelaJogos** | Listagem e CRUD de jogos com filtro por gênero |
| **TelaGenero** | Cadastro e gerenciamento de gêneros |
| **TelaUsuarios** | Gerenciamento de usuários (somente admin) |

## 📄 Licença

Projeto acadêmico — uso livre para fins educacionais.
