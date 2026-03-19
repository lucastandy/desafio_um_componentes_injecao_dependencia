# Primeiro Desafio da Formação Desenvolvedor Moderno (DEVSUPERIOR)
## DESAFIO: Componentes e injeção de dependência

## 📦 Descrição:

Este projeto foi desenvolvido como parte do módulo de Back-end da formação Desenvolvedor Moderno, com o objetivo de praticar os conceitos de componentes e injeção de dependência utilizando o framework Spring Boot.

## 🎯 Objetivo:

Implementar um sistema capaz de calcular o valor total de um pedido, considerando:

* Valor básico do pedido;

* Percentual de desconto;

* Cálculo de frete baseado em regras específicas.

## 🧠 Regras de Negócio:

O valor total do pedido é calculado da seguinte forma:

Valor Total = (Valor básico - desconto) + frete

## 🚚 Regras de Frete:

| Valor do Pedido                        | Frete    |
| -------------------------------------- | -------- |
| Abaixo de R$ 100,00                    | R$ 20,00 |
| De R$ 100,00 até R$ 200,00 (exclusive) | R$ 12,00 |
| R$ 200,00 ou mais                      | Grátis   |

## 🏗️ Estrutura do Projeto:

O sistema foi estruturado seguindo o princípio de separação de responsabilidades, utilizando componentes do Spring:
* Order → Classe que representa o pedido;
* OrderService → Responsável pelo cálculo do valor total do pedido;
* ShippingService → Responsável pelo cálculo do frete.

Os serviços foram implementados como componentes Spring utilizando a anotação @Service, com injeção de dependência entre eles.

## ⚙️ Tecnologias Utilizadas:

* Java;
* Spring Boot;
* Maven.

## ▶️ Execução:

A aplicação é executada via terminal, utilizando a interface CommandLineRunner para simular pedidos e exibir o resultado no console.

## 🚀 Conceitos Aplicados:

* Inversão de Controle (IoC);
* Injeção de Dependência;
* Componentização com Spring;
* Boas práticas de organização de código.

## 📎 Observação:

Este projeto tem fins educacionais e foi desenvolvido para reforçar conceitos fundamentais do ecossistema Spring no desenvolvimento back-end.


## 👨‍💻 Autor:

Lucas Tandy do Nascimento Silva
 https://www.linkedin.com/in/lucas-tandy/
