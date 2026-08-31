# SistemaBiblioteca

Sistema de gerenciamento de biblioteca desenvolvido em Java e PostgreSQL, com foco nos conceitos de Programação Orientada a Objetos (POO), modelagem de banco de dados e consultas SQL.

## 📚 Sobre o projeto

O sistema representa o funcionamento básico de uma biblioteca, permitindo trabalhar com:

- Cadastro de livros e revistas.
- Cadastro de alunos e professores.
- Controle de empréstimos e devoluções.
- Limite de empréstimos por tipo de usuário.
- Controle de disponibilidade dos itens.
- Cálculo e registro de multas.
- Consultas utilizando SQL.

## 🛠️ Tecnologias utilizadas

- Java
- IntelliJ IDEA
- PostgreSQL
- pgAdmin 4
- Git
- GitHub

## 🧠 Conceitos de POO

O projeto utiliza os principais conceitos de Programação Orientada a Objetos:

### Abstração

As classes `ItemBiblioteca` e `Usuario` são abstratas e definem comportamentos comuns.

### Herança

As classes:

- `Livro` herda de `ItemBiblioteca`.
- `Revista` herda de `ItemBiblioteca`.
- `Aluno` herda de `Usuario`.
- `Professor` herda de `Usuario`.

### Polimorfismo

Cada tipo de item implementa seus próprios métodos de prazo e multa:

- `getPrazoDias()`
- `getMultaPorDia()`

Os tipos de usuário também possuem limites diferentes de empréstimos.

### Encapsulamento

Os atributos das classes são privados e acessados por meio de métodos públicos.

## 🗂️ Estrutura do projeto

```text
SistemaBiblioteca
│
├── src
│   ├── Aluno.java
│   ├── Biblioteca.java
│   ├── ItemBiblioteca.java
│   ├── Livro.java
│   ├── Main.java
│   ├── Professor.java
│   ├── Revista.java
│   └── Usuario.java
│
├── sql
│   ├── 01_biblioteca.sql
│   └── 02_consultas.sql
│
└── README.md