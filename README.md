# Sistema de Cadastro de Currículos - Gerenciamento de Vagas de Emprego

Sistema web para gerenciar vagas de emprego e submissões de currículos, com interfaces separadas para Administradores e Usuários regulares.

## Funcionalidades

### Funcionalidades do Administrador
- Criar, editar e excluir vagas de emprego
- Visualizar todas as candidaturas de cada vaga
- Baixar e visualizar currículos dos candidatos (PDF)
- Atualizar status das candidaturas (Pendente, Revisado, Aceito, Rejeitado)

### Funcionalidades do Usuário
- Cadastrar-se e fazer login no sistema
- Enviar currículo em PDF
- Navegar pelas vagas de emprego disponíveis
- Candidatar-se a vagas de emprego
- Visualizar status das candidaturas
- Acompanhar todas as candidaturas enviadas

## Stack Tecnológico

- **Backend**: Spring Boot 4.0.0
- **Banco de Dados**: H2 (banco de dados em memória)
- **Segurança**: Spring Security com controle de acesso baseado em roles
- **Frontend**: Templates Thymeleaf com Bootstrap 5
- **Armazenamento de Arquivos**: Sistema de arquivos local para currículos PDF

## Como Começar

### Pré-requisitos

- Java 17 ou superior
- Maven 3.6+

### Instalação

1. Clone o repositório ou navegue até o diretório do projeto
2. Compile o projeto:
   ```bash
   mvn clean install
   ```

3. Execute a aplicação:
   ```bash
   mvn spring-boot:run
   ```

4. Acesse a aplicação em: `http://localhost:8080`

### Conta de Administrador Padrão

Na primeira inicialização, uma conta de administrador padrão é criada automaticamente:
- **Nome de Usuário**: `admin`
- **Senha**: `admin123`

**Importante**: Altere a senha padrão do administrador após o primeiro login!

## Guia de Uso

### Para Administradores

1. **Login** com credenciais de administrador
2. **Criar Vagas de Emprego**:
   - Clique em "Criar Nova Vaga" no painel do administrador
   - Preencha o cargo, empresa, localização, descrição e requisitos
   - Clique em "Criar Vaga"

3. **Visualizar Candidaturas**:
   - Clique em "Ver Candidaturas" em qualquer card de vaga
   - Veja todos os candidatos com seus detalhes
   - Baixe currículos clicando em "Ver Currículo"
   - Atualize o status da candidatura usando o menu dropdown

4. **Gerenciar Vagas**:
   - Edite detalhes da vaga ou desative/ative vagas
   - Exclua vagas se necessário

### Para Usuários Regulares

1. **Cadastro**:
   - Clique em "Cadastrar-se" na página de login
   - Preencha seus dados (Nome Completo, Nome de Usuário, E-mail, Senha)
   - Aceite os Termos de Uso
   - Clique em "Cadastrar"

2. **Enviar Currículo**:
   - Após o login, vá para seu painel
   - Clique em "Enviar Currículo (PDF)"
   - Selecione um arquivo PDF (máximo 10MB)
   - Clique em "Enviar Currículo"

3. **Navegar pelas Vagas**:
   - Clique em "Ver Vagas" ou "Vagas" na navegação
   - Visualize todas as posições de trabalho disponíveis
   - Clique em "Ver Detalhes" para ver a descrição completa da vaga

4. **Candidatar-se a Vagas**:
   - Abra uma página de detalhes da vaga
   - Opcionalmente adicione uma carta de apresentação
   - Clique em "Enviar Candidatura"
   - Acompanhe o status da sua candidatura no seu painel

## Estrutura do Projeto

```
src/main/java/matheus/zenere/sistemadecadastrodecurriculos/
├── config/
│   ├── SecurityConfig.java          # Configuração do Spring Security
│   └── DataInitializer.java         # Cria usuário administrador padrão
├── controller/
│   ├── AdminController.java         # Endpoints do administrador
│   ├── AuthController.java          # Endpoint de cadastro
│   ├── HomeController.java          # Roteamento inicial e dashboard
│   └── UserController.java          # Endpoints do usuário
├── model/
│   ├── Application.java             # Entidade de candidatura
│   ├── ApplicationStatus.java       # Enum de status da candidatura
│   ├── JobVacancy.java              # Entidade de vaga de emprego
│   ├── Resume.java                  # Entidade de currículo
│   ├── Role.java                    # Enum de role do usuário
│   └── User.java                    # Entidade de usuário
├── repository/
│   ├── ApplicationRepository.java   # Acesso a dados de candidaturas
│   ├── JobVacancyRepository.java   # Acesso a dados de vagas
│   ├── ResumeRepository.java        # Acesso a dados de currículos
│   └── UserRepository.java          # Acesso a dados de usuários
└── service/
    ├── ApplicationService.java      # Lógica de negócio de candidaturas
    ├── FileStorageService.java      # Manipulação de upload/download de arquivos
    ├── JobVacancyService.java       # Lógica de negócio de vagas
    ├── ResumeService.java           # Lógica de negócio de currículos
    └── UserService.java             # Lógica de usuários e autenticação
```

## Configuração

### Banco de Dados
A aplicação usa o banco de dados H2 em memória por padrão. O console do banco de dados está disponível em:
`http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (vazio)

### Armazenamento de Arquivos
Os currículos enviados são armazenados no diretório `uploads/resumes` (criado automaticamente).

Para alterar o diretório de upload, modifique `file.upload-dir` no `application.properties`.

### Segurança
- Controle de acesso baseado em roles (roles ADMIN e USER)
- Criptografia de senha usando BCrypt
- Autenticação baseada em sessão

## Endpoints da API

### Endpoints Públicos
- `GET /` - Redireciona para o dashboard
- `GET /login` - Página de login
- `GET /register` - Página de cadastro
- `GET /terms` - Página de Termos de Uso
- `POST /register` - Cadastro de usuário

### Endpoints do Usuário (requer role USER ou ADMIN)
- `GET /user/dashboard` - Painel do usuário
- `GET /user/vacancies` - Listar todas as vagas ativas
- `GET /user/vacancies/{id}` - Visualizar detalhes da vaga
- `POST /user/vacancies/{id}/apply` - Candidatar-se a uma vaga
- `GET /user/resume/upload` - Página de upload de currículo
- `POST /user/resume/upload` - Enviar arquivo de currículo

### Endpoints do Administrador (requer role ADMIN)
- `GET /admin/dashboard` - Painel do administrador
- `GET /admin/vacancies/new` - Formulário de criação de vaga
- `POST /admin/vacancies` - Criar nova vaga
- `GET /admin/vacancies/{id}/edit` - Formulário de edição de vaga
- `POST /admin/vacancies/{id}` - Atualizar vaga
- `POST /admin/vacancies/{id}/delete` - Excluir vaga
- `GET /admin/vacancies/{id}/applications` - Visualizar candidaturas
- `GET /admin/applications/{id}/resume` - Baixar currículo
- `POST /admin/applications/{id}/status` - Atualizar status da candidatura

## Notas de Desenvolvimento

- A aplicação usa Spring Boot DevTools para hot reloading
- O banco de dados H2 é reiniciado a cada reinicialização da aplicação
- Uploads de arquivos são limitados a 10MB
- Apenas arquivos PDF são aceitos para upload de currículos
- O sistema está totalmente em português brasileiro
- Termos de Uso são obrigatórios no cadastro

## Licença

Este projeto foi criado para fins educacionais.

## Suporte

Para problemas ou dúvidas, consulte a documentação do Spring Boot ou crie uma issue no repositório.
