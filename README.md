# Sistema de Empréstimo de Equipamentos

Projeto desenvolvido durante o bootcamp ElasTech – PagBank, com Java e Spring Boot.

## Descrição

API REST para gerenciamento de equipamentos, colaboradores e empréstimos, incluindo controle de disponibilidade, registro de devoluções e identificação de empréstimos atrasados.

## Tecnologias utilizadas

- Java 25
- Spring Boot
- Spring Data JPA
- Banco de dados H2
- Maven
- JUnit 5
- Docker
- Render

## Como executar o projeto localmente

1. Clone o repositório:
   ```bash
   git clone https://github.com/BELLY0721/sistema-emprestimo-equipamentos.git
   ```

2. Acesse a pasta:
   ```bash
   cd sistema-emprestimo-equipamentos
   ```

3. Execute a aplicação:
   ```bash
   .\mvnw.cmd spring-boot:run
   ```

4. A API estará disponível em:
   `http://localhost:8080`

## Rotas da API

### Equipamentos

| Método | Rota | Descrição |
|---|---|---|
| GET | `/equipamentos` | Lista equipamentos |
| GET | `/equipamentos/{id}` | Busca equipamento por ID |
| POST | `/equipamentos` | Cadastra equipamento |
| PUT | `/equipamentos/{id}` | Atualiza equipamento |
| DELETE | `/equipamentos/{id}` | Remove equipamento |

Filtros disponíveis: `tipo` e `disponivel`.

### Colaboradores

| Método | Rota | Descrição |
|---|---|---|
| POST | `/colaboradores` | Cadastra colaborador |
| GET | `/colaboradores` | Lista colaboradores |
| GET | `/colaboradores/{id}` | Busca colaborador por ID |
| GET | `/colaboradores/{id}/emprestimos` | Consulta histórico de empréstimos |

### Empréstimos

| Método | Rota | Descrição |
|---|---|---|
| POST | `/emprestimos?equipamentoId=1&colaboradorId=1` | Registra empréstimo |
| GET | `/emprestimos` | Lista empréstimos |
| GET | `/emprestimos?atrasados=true` | Lista empréstimos atrasados |
| GET | `/emprestimos/{id}` | Busca empréstimo por ID |
| PUT | `/emprestimos/{id}/devolucao` | Registra devolução |

## Regras de negócio

O sistema implementa as regras R1 a R10 definidas no enunciado do projeto, incluindo validação de patrimônio e e-mail, controle de disponibilidade, datas de empréstimo e devolução, histórico e identificação de atrasos.

## Testes

Testes unitários desenvolvidos com JUnit 5.

Resultado da execução: 12 testes executados, sem falhas ou erros.

## Deploy

API publicada no Render:

https://sistema-emprestimo-equipamentos-h0md.onrender.com

## Bônus

Os recursos opcionais do enunciado não foram implementados nesta versão.

## Repositório

https://github.com/BELLY0721/sistema-emprestimo-equipamentos
