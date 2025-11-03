
-- 1. Criação do Banco de Dados
CREATE DATABASE IF NOT EXISTS db_agendamento_provas
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_0900_ai_ci;

USE db_agendamento_provas;


-- 2. TABELA: CURSO
CREATE TABLE curso (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL UNIQUE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;


-- 3. TABELA: PROFESSORES
CREATE TABLE professores (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(150) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  senha VARCHAR(255) NOT NULL
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;


-- 4. TABELA: LOCAL
CREATE TABLE local (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL UNIQUE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;


-- 5. TABELA: TURMA
CREATE TABLE turma (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(50) NOT NULL UNIQUE,
  curso_id INT NOT NULL,
  FOREIGN KEY (curso_id) REFERENCES curso(id)
    ON DELETE CASCADE
    ON UPDATE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;


-- 6. TABELA: DISCIPLINA
CREATE TABLE disciplina (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  curso_id INT NOT NULL,
  turma_id INT NOT NULL,
  UNIQUE KEY uk_disciplina_curso (nome, curso_id),
  FOREIGN KEY (curso_id) REFERENCES curso(id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  FOREIGN KEY (turma_id) REFERENCES turma(id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;


-- 7. TABELA: PROVAS
CREATE TABLE provas (
  id INT AUTO_INCREMENT PRIMARY KEY,
  data_hora DATETIME NOT NULL,
  professor_id INT NOT NULL,
  disciplina_id INT NOT NULL,
  local_id INT NOT NULL,
  FOREIGN KEY (professor_id) REFERENCES professores(id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  FOREIGN KEY (disciplina_id) REFERENCES disciplina(id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  FOREIGN KEY (local_id) REFERENCES local(id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  KEY idx_data_local (data_hora, local_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;


-- 8. DADOS INICIAIS (Opcional)
INSERT INTO curso (nome)
VALUES
  ('Análise e Desenvolvimento de Sistemas'),
  ('Engenharia Civil');

INSERT INTO professores (nome, email, senha)
VALUES
  ('Admin Master', 'admin@facul.com', 'admin123'),
  ('Prof. Maria', 'maria@facul.com', 'senha456');

INSERT INTO local (nome)
VALUES
  ('Sala 101'),
  ('Laboratório de Informática A'),
  ('Auditório Principal');

INSERT INTO turma (nome, curso_id)
VALUES
  ('ADS 2025/1', 1),
  ('EC 2024/2', 2);

INSERT INTO disciplina (nome, curso_id, turma_id)
VALUES
  ('Programação Orientada a Objetos', 1, 1),
  ('Estrutura de Dados', 1, 1),
  ('Cálculo I', 2, 2);
