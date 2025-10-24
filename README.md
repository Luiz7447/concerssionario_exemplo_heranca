# 🚗 Projeto Concessionária – Herança em Java

## 📘 Descrição

Este projeto foi desenvolvido em **Java** utilizando o **Apache NetBeans IDE 23** com o objetivo de **demonstrar o princípio da Herança**, um dos pilares da **Programação Orientada a Objetos (POO)**.  

A aplicação simula uma **concessionária de veículos**, permitindo criar e exibir objetos do tipo **Carro** e **Caminhão**, que herdam atributos e métodos da classe base **Veiculo**. O sistema exemplifica como reaproveitar código e especializar comportamentos em subclasses.

---

## ⚙️ Funcionalidades

- 🚗 **Criação de veículos** do tipo Carro e Caminhão  
- 🧾 **Exibição de informações detalhadas** de cada veículo  
- 🔹 **Herança de atributos e métodos** da classe base Veiculo  
- 🔄 **Especialização de métodos** nas subclasses para atributos específicos  
- 📋 **Interface de console simples**, exibindo dados completos dos objetos  

---

## 🧠 Conceitos Aplicados

- Herança em Java (`extends`)  
- Construtores de classe  
- Sobrescrita e especialização de métodos  
- Instanciação e manipulação de objetos  
- Organização de código orientada a objetos  

---

## 🧩 Estrutura do Projeto

- **Veiculo.java** → Classe base com atributos comuns (marca, modelo, ano, preço) e método para exibir informações.  
- **Carro.java** → Subclasse que herda de `Veiculo` e adiciona características específicas de um carro.  
- **Caminhão.java** → Subclasse que herda de `Veiculo` e adiciona atributos como tipo de carroceria, número de eixos, quantidade de pneus e refrigeração.  
- **Concessionária.java** → Classe principal que instancia objetos `Carro` e `Caminhão` e exibe seus dados.

---

## 🖥️ Como Executar

1. Abra o **Apache NetBeans IDE 23**  
2. Carregue o projeto **Concessionária**  
3. Compile e execute a classe `Concessionária.java`  
4. Observe a saída no console, mostrando os dados completos dos veículos criados

---

## 🧾 Exemplo de Saída

```text
Marca: Volksvagen
Modelo: Fusca
Ano de Fabricação: 1959
Preço: 20000.0

Marca: Volksvagen
Modelo: Fusca
Ano de Fabricação: 1959
Preço: 887000.0
Tipo de Carroceria: Variavel
Número de Eixos: 3
Quantidade de Pneus: 6
Refrigerador: Sim
