# Teste Funcionários Java

Projeto desenvolvido como solução para um teste técnico de gerenciamento de funcionários, implementando integralmente os requisitos propostos com foco em boas práticas de desenvolvimento, organização de código e uso adequado de recursos da linguagem Java.

---

## Descrição

Aplicação em Java responsável pelo gerenciamento de uma lista de funcionários, contemplando operações de cadastro, manipulação, formatação, agrupamento e análise de dados.

O projeto utiliza conceitos fundamentais e avançados da linguagem, como Programação Orientada a Objetos (POO), API de datas (`java.time`), processamento com Streams e manipulação precisa de valores monetários com `BigDecimal`.

---

## Requisitos Implementados

### Estrutura de Classes

**Classe Pessoa**

* Atributos: `nome`, `dataNascimento`
* Construtor parametrizado
* Métodos getters e setters

**Classe Funcionario**

* Herança da classe Pessoa
* Atributos adicionais: `salario`, `funcao`
* Construtor completo
* Métodos getters e setters

---

### Funcionalidades

* Cadastro completo dos funcionários conforme especificação
* Remoção do funcionário "João"
* Impressão formatada:

  * Datas no padrão `dd/MM/yyyy`
  * Valores monetários no padrão brasileiro
* Aplicação de aumento salarial de 10%
* Agrupamento de funcionários por função utilizando `Map<String, List<Funcionario>>`
* Impressão dos grupos por função
* Filtro de funcionários aniversariantes dos meses 10 e 12
* Identificação do funcionário mais velho com cálculo de idade
* Ordenação alfabética por nome
* Cálculo do valor total dos salários
* Cálculo da quantidade de salários mínimos por funcionário

---

## Tecnologias Utilizadas

* Java 17+
* java.time (LocalDate, Period, DateTimeFormatter)
* BigDecimal
* Streams API
* Collectors
* Comparator
* NumberFormat

---

## Instruções de Execução

### Pré-requisitos

* JDK 17 ou superior
* Git instalado

---

### Clonar o repositório

```bash
git clone https://github.com/gustavoocosta/teste-funcionarios-java.git
cd teste-funcionarios-java
```

---

### Compilar o projeto

```bash
javac -d out src/com/gustavo/empresa/*.java src/com/gustavo/empresa/model/*.java
```

---

### Executar a aplicação

```bash
java -cp out com.gustavo.empresa.Main
```

---

## Estrutura do Projeto

```
teste-funcionarios-java/
├── .gitignore
├── README.md
└── src/
    └── com/
        └── gustavo/
            └── empresa/
                ├── Main.java
                └── model/
                    └── Funcionario.java
└── out/
```

---

## Resultados

A execução do programa apresenta:

* Listagem formatada dos funcionários
* Funcionários agrupados por função
* Identificação de aniversariantes
* Funcionário mais velho e respectiva idade
* Ordenação alfabética
* Total geral dos salários
* Equivalência em salários mínimos por funcionário

---

## Boas Práticas Aplicadas

* Separação de responsabilidades por camada
* Uso de tipos apropriados para domínio (BigDecimal para valores financeiros)
* Aplicação de Stream API para manipulação de coleções
* Código limpo e legível
* Organização de pacotes
* Commits semânticos

---

## Histórico de Desenvolvimento

O projeto foi desenvolvido com commits organizados e descritivos, contemplando:

* Estrutura inicial do projeto
* Modelagem das classes
* Implementação das funcionalidades
* Aplicação de regras de negócio
* Ajustes e refatorações
* Documentação

---

## Autor

Gustavo Costa
https://www.linkedin.com/in/gustavosocosta/

---

## Considerações Finais

Este projeto demonstra domínio sólido dos fundamentos de desenvolvimento em Java, com aplicação prática de conceitos essenciais como orientação a objetos, manipulação de dados e organização de código, atendendo integralmente aos requisitos propostos no desafio técnico.
