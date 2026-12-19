# 04 — Polimorfismo

Módulo sobre polimorfismo: o mesmo método se comportando de formas diferentes dependendo do objeto que o executa.

## O que foi estudado

- Sobrescrita de métodos (`@Override`) mudando o comportamento da classe filha
- Listas do tipo da classe mãe guardando objetos das classes filhas
- Chamada polimórfica: o Java decide em tempo de execução qual versão do método roda
- Reaproveitamento do método da superclasse com `super`

## Exercícios

- `exercicio01` — funcionários comuns e terceirizados, com cálculo de pagamento diferente para cada um
- `exercicio02` — funcionários e gerentes, com cálculo de salário polimórfico

## Organização

Cada exercício tem sua própria pasta, com `application/` (programa executável) e `entities/` (classes do domínio):

```text
src/
├── exercicio01/
│   ├── application/
│   └── entities/
└── exercicio02/
    ├── application/
    └── entities/
```

## Minhas anotações

> Espaço para registrar dúvidas e revisões deste módulo.
