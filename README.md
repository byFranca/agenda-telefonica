# Agenda Telefônica

Agenda de contatos em Java (Swing + MySQL) com cadastro, edição, listagem e exclusão.
Cada contato tem nome, telefone (único) e endereço, salvos em duas tabelas relacionadas.

## Requisitos
- Java 25
- Maven
- MySQL

## Como rodar
1. Execute o script `sql/script.sql` no MySQL para criar o banco `agenda_telefonica`.
2. Copie `.env.example` para `.env` e preencha usuário e senha do seu MySQL.
3. Execute a classe `Main`.