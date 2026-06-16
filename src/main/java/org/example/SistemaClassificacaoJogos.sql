CREATE TABLE usuario (
                         id SERIAL PRIMARY KEY,
                         username VARCHAR(50) NOT NULL UNIQUE,
                         senha VARCHAR(50) NOT NULL,
                         admin BOOLEAN DEFAULT FALSE
);

INSERT INTO usuario (username, senha) VALUES ('admin', '123');

CREATE TABLE genero (
                        id SERIAL PRIMARY KEY,
                        nome VARCHAR(100) NOT NULL
)

    INSERT INTO genero (nome) VALUES
('ACAO'), ('AVENTURA'), ('RPG'), ('CORRIDA'), ('ESPORTE'), ('TERROR'), ('ESTRATEGIA'), ('FPS');

CREATE TABLE jogo (
                      id SERIAL PRIMARY KEY,
                      nome VARCHAR(100) NOT NULL,
                      genero_id INTEGER NOT NULL,
                      FOREIGN KEY (genero_id) REFERENCES genero(id)
);

UPDATE usuario SET admin = TRUE WHERE username = 'admin';