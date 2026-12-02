DROP DATABASE IF EXISTS futfinancas_db;
CREATE DATABASE futfinancas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE futfinancas_db;

CREATE TABLE tipo_usuario (
    id INT NOT NULL,
    modulo_administrativo VARCHAR(1) NOT NULL,
    modulo_elenco VARCHAR(1) NOT NULL,
    modulo_financeiro VARCHAR(1) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE usuario (
    id INT NOT NULL,
    nome VARCHAR(50) NOT NULL,
    senha VARCHAR(128) NOT NULL,
    tipo_usuario_id INT NOT NULL,
    nascimento DATE,
    logradouro VARCHAR(100),
    numero VARCHAR(10),
    bairro VARCHAR(100),
    cidade VARCHAR(100),
    estado VARCHAR(50),
    uf VARCHAR(2),
    cep VARCHAR(10),
    PRIMARY KEY (id),
    CONSTRAINT usuario1 FOREIGN KEY (tipo_usuario_id) REFERENCES tipo_usuario(id)
);

CREATE TABLE clube (
    id INT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    sigla VARCHAR(3) NOT NULL UNIQUE,
    cnpj VARCHAR(18) NOT NULL UNIQUE,
    estadio VARCHAR(100) NOT NULL,
    orcamento DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    PRIMARY KEY (id)
);

CREATE TABLE atleta (
    id INT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    data_nascimento DATE NOT NULL,
    posicao VARCHAR(40) NOT NULL,
    numero_camisa INT NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE contrato (
    id INT NOT NULL,
    clube_id INT NOT NULL,
    atleta_id INT NOT NULL,
    salario DECIMAL(12, 2) NOT NULL,
    multa_rescisoria DECIMAL(15, 2) NOT NULL,
    data_inicio DATE NOT NULL,
    data_fim DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT contrato1 FOREIGN KEY (clube_id) REFERENCES clube(id) ON DELETE CASCADE,
    CONSTRAINT contrato2 FOREIGN KEY (atleta_id) REFERENCES atleta(id) ON DELETE CASCADE
);

CREATE TABLE lancamento_financeiro (
    id INT NOT NULL,
    clube_id INT NOT NULL,
    descricao VARCHAR(200) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    valor DECIMAL(15, 2) NOT NULL,
    data_competencia DATE NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT lancamento_financeiro1 FOREIGN KEY (clube_id) REFERENCES clube(id) ON DELETE CASCADE
);

-- Tipo usuario p/ acesso
INSERT INTO tipo_usuario (id, modulo_administrativo, modulo_elenco, modulo_financeiro) VALUES
    (1, 'S', 'S', 'S'),
    (2, 'N', 'S', 'N'),
    (3, 'N', 'N', 'S');

-- Login  senha = 1234 id, adm 1, gestor 2, analista 3 
INSERT INTO usuario (id, nome, senha, tipo_usuario_id, nascimento, logradouro, numero, bairro, cidade, estado, uf, cep) VALUES
    (1, 'Administrador FutFinanças', '3d2224f2879955330ce75167e313a67b4ea58b3e6421e580510eea255bfd5e10350b971da63ad2009fe80554af8a09410984e2c0c5a4c6861ddc9ed3d88bb5f', 1, '1990-05-15', 'Avenida Paulista', '1000', 'Bela Vista', 'São Paulo', 'São Paulo', 'SP', '01310-100'),
    (2, 'Gestor de Elenco', '6b2c1281a371574f06b6f97372a8c935f093bf6b97a4f6ce436fffdfd4a0905b46bb3984a1da8b4b251d46fc49874c790a059ae6e1d5e6ff7570fb4a524b2cff', 2, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL),
    (3, 'Analista Financeiro', '26329434076f3fcec68948d23fb5a137fdabdfca5707a45bcd6259554eb43d870e454932a0268c2a673ba971df4083a6754ee0941069e232a2ba097b918180ba', 3, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- Exemplos p/ crud
INSERT INTO clube (id, nome, sigla, cnpj, estadio, orcamento) VALUES
    (1, 'Sociedade Esportiva Palmeiras', 'SEP', '61.750.345/0001-57', 'NuBank Parque', 850000000.00),
    (2, 'Associação Ferroviária de Esportes', 'AFE', '43.963.164/0001-10', 'Fonte Luminosa', 45000000.00);

INSERT INTO atleta (id, nome, cpf, data_nascimento, posicao, numero_camisa) VALUES
    (1, 'Raphael Cavalcante Veiga', '123.456.789-01', '1995-06-19', 'Meia Atacante', 23),
    (2, 'Weverton Pereira da Silva', '987.654.321-09', '1987-12-13', 'Goleiro', 21);

INSERT INTO contrato (id, clube_id, atleta_id, salario, multa_rescisoria, data_inicio, data_fim, status) VALUES
    (1, 1, 1, 1200000.00, 300000000.00, '2024-01-01', '2027-12-31', 'ATIVO'),
    (2, 1, 2, 950000.00, 150000000.00, '2024-01-01', '2026-12-31', 'ATIVO');

INSERT INTO lancamento_financeiro (id, clube_id, descricao, tipo, categoria, valor, data_competencia) VALUES
    (1, 1, 'Renda bruta de bilheteria jogo campeonato nacional', 'RECEITA', 'Bilheteria', 3250000.00, '2026-05-10'),
    (2, 1, 'Pagamento mensal da folha salarial do elenco profissional', 'DESPESA', 'Folha Salarial', 18500000.00, '2026-05-05');
    
SELECT * FROM lancamento_financeiro;
DESCRIBE lancamento_financeiro;

SELECT * FROM clube;

