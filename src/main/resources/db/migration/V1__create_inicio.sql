CREATE TABLE usuario(
    id         INTEGER PRIMARY KEY,
    authUserId UUID UNIQUE,
    ra VARCHAR(150) NOT NULL UNIQUE,
    nome       VARCHAR(150) NOT NULL,
    email      VARCHAR(150) NOT NULL UNIQUE,UNIQUE,
    telefone   VARCHAR(20)  NOT NULL UNIQUE,
    perfil     Varchar(20)  NOT NULL UNIQUE,
    setor VARCHAR(50),
    setor_cadastra      VARCHAR(150) NOT NULL DEFAULT 'PEDENTE',UNIQUE,
    cadastrado VARCHAR(150) NOT NULL DEFAULT
);

CREATE TABLE tarefas(

    id INTEGER PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    descricao VARCHAR(150),
    responsavel VARCHAR(150) NOT NULL,
    projeto VARCHAR(100) NOT NULL UNIQUE,
    sprint VARCHAR(140) NOT NULL,
    prazo TIMESTAMP WITH TIME ZONE,
    prioridade VARCHAR(30) NOT NULL,
    etapa VARCHAR(30) NOT NULL,
    FOREIGN KEY ==================================================
);

CREATE TABLE sprint(

    id INTEGER PRIMARY KEY,
    numero INTEGER NOT NULL,
    sprintName VARCHAR(150) NOT NULL,
    projeto VARCHAR(150),
    status VARCHAR(150) NOT NULL,
    projeto VARCHAR(100) NOT NULL UNIQUE,
    dataInicio TIMESTAMP WITH TIME ZONE,
    dataFim TIMESTAMP WITH TIME ZONE,
    dataCriado TIMESTAMP WITH TIME ZONE NOT NULL,
    atualizado TIMESTAMP WITH TIME ZONE,
    FOREIGN KEY ==================================================

);

CREATE TABLE projetos(

    id INTEGER PRIMARY KEY ,
    idDesafio VARCHAR(20),
    nome VARCHAR(20),
    setorProjeto VARCHAR(20),
    dataCriado TIMESTAMP WITH TIME ZONE,
    prazo TIMESTAMP WITH TIME ZONE,
    responsavel VARCHAR(140) NOT NULL UNIQUE ,
    grupo VARCHAR(140) NOT NULL UNIQUE ,
    descricao VARCHAR(150),
    tipoProjeto VARCHAR(30),
    status  VARCHAR(150) NOT NULL DEFAULT 'PLANEJADO',UNIQUE
);

CREATE TABLE grupo(

    id INTEGER PRIMARY KEY ,
    nome VARCHAR(150),
    lider VARCHAR(150),
    capacidade INTEGER,
    membros VARCHAR
)

CREATE TABLE grupo(

    id INTEGER PRIMARY KEY ,
    nome VARCHAR(150),
)