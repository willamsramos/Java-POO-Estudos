# 02 — Enums e composição

Neste módulo o foco foi modelar objetos que se relacionam: um objeto dentro do outro (composição) e tipos com valores fixos (enums).

## O que foi estudado

- Enumerações (`enum`) e conversão de texto para enum com `valueOf`
- Composição: objetos que contêm outros objetos e listas
- Relacionamento um-para-muitos (um pedido com vários itens, um trabalhador com vários contratos)
- Datas com `Date`, `Calendar` e `SimpleDateFormat`
- Encapsulamento de listas internas

## Exercícios em destaque

- `Program01` — trabalhador, departamento e contratos por hora, com cálculo de renda por mês
- `Program02` — pedido com itens, status (`OrderStatus`) e total
- `Program03` — post com comentários
- `Program04` — biblioteca com livros e autores

## Organização

- `src/application/` — programas executáveis (`main`)
- `src/entities/` — classes do domínio (`Worker`, `Order`, `Post` etc.)
- `src/entities/enums/` — enumerações (`WorkerLevel`, `OrderStatus`)

## Minhas anotações

> Espaço para registrar dúvidas e revisões deste módulo.
