CREATE DATABASE agenda_telefonica;
USE agenda_telefonica;

CREATE TABLE contatos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    telefone VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE enderecos (
      id INT AUTO_INCREMENT PRIMARY KEY,
      contato_id INT NOT NULL UNIQUE,
      logradouro VARCHAR(250) NOT NULL,
      numero VARCHAR(10) NOT NULL,
      bairro VARCHAR(100) NOT NULL,
      cidade VARCHAR(100) NOT NULL,
      estado CHAR(2) NOT NULL,
      FOREIGN KEY (contato_id) REFERENCES contatos(id) ON DELETE CASCADE
);

INSERT INTO contatos (nome, telefone) VALUES ('Ana', '14999990001');
INSERT INTO enderecos (contato_id, logradouro, numero, bairro, cidade, estado)
VALUES (LAST_INSERT_ID(), 'Rua A', '10', 'Centro', 'Marília', 'SP');

INSERT INTO contatos (nome, telefone) VALUES ('Bruno', '14999990002');
INSERT INTO enderecos (contato_id, logradouro, numero, bairro, cidade, estado)
VALUES (LAST_INSERT_ID(), 'Rua B', '20', 'Jardim', 'Marília', 'SP');