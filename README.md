# Java POO — Estudos e exercícios

Repositório dos meus estudos de **Java e Programação Orientada a Objetos (POO)**, organizados por assunto, na ordem em que foram estudados.

A ideia é registrar a evolução: cada módulo guarda os exemplos das aulas e os exercícios que fiz para fixar o conteúdo, com um README próprio explicando o que foi estudado ali.

## Módulos

| Pasta | Conteúdo | Status |
|---|---|---|
| [`01-fundamentos-java`](01-fundamentos-java/) | Classes, objetos, métodos, construtores, encapsulamento, vetores, matrizes e listas | Concluído |
| [`02-enums-e-composicao`](02-enums-e-composicao/) | Enumerações, composição de objetos e datas | Concluído |
| [`03-heranca`](03-heranca/) | Herança, upcasting, downcasting, sobreposição e classes/métodos `final` | Concluído |
| [`04-polimorfismo`](04-polimorfismo/) | Polimorfismo com sobrescrita de métodos e listas de objetos | Concluído |
| `05-excecoes-e-interfaces` | Tratamento de exceções, arquivos e interfaces | Próximo |

## Estrutura de cada módulo

```text
modulo/
├── README.md        # o que foi estudado e os exercícios do módulo
└── src/
    ├── application/ # programas com o método main, para executar e testar
    ├── entities/    # classes que representam os objetos do problema
    └── util/        # classes auxiliares (quando existem)
```

## Como executar

É preciso o **JDK 25** instalado (alguns exemplos usam a sintaxe nova do método `main`).

Abra o módulo na sua IDE (uso o IntelliJ IDEA) e execute a classe desejada dentro de `src/application`. Ou, pelo terminal, a partir da pasta do módulo:

```bash
# compilar todos os arquivos do módulo
javac -d out $(find src -name "*.java")

# executar um programa (troque pelo nome da classe)
java -cp out exercicio01.application.Program
```

## Observação

Este é um repositório de aprendizado. Os exemplos são revisados e melhorados conforme avanço nos estudos e revisito os conceitos.
