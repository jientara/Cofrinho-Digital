# 💰 Cofrinho Digital

Projeto Java demonstrando conceitos de **Programação Orientada a Objetos (POO)**: Herança, Polimorfismo e Encapsulamento.

## 📋 Descrição

Sistema de cofrinho digital que permite armazenar diferentes tipos de moedas (Real, Dólar e Euro) com conversão automática para Reais.

## 🎯 Conceitos de POO Aplicados

- **Herança**: Classes `Real`, `Dolar` e `Euro` herdam de `Moeda`
- **Polimorfismo**: Métodos `info()` e `converter()` implementados de forma específica em cada moeda
- **Encapsulamento**: Atributos privados com acesso controlado por métodos públicos

## 🚀 Como Executar

### Opção 1: Executável Rápido (Windows)
```bash
executar.bat
```

### Opção 2: Compilar e Executar
```bash
mvn clean package -DskipTests
java -jar target/cofrinho-digital-1.0-SNAPSHOT.jar
```

## 🛠️ Tecnologias

- Java 21
- Maven 3.9+
- Swing (Interface Gráfica)

## 📁 Estrutura

```
src/main/java/com/cofrinho/
├── Moeda.java          # Classe abstrata (mãe)
├── Real.java           # Moeda brasileira
├── Dolar.java          # Moeda americana
├── Euro.java           # Moeda europeia
├── Cofrinho.java       # Gerenciador de moedas
└── CofrinhoUI.java     # Interface gráfica
```

## 💡 Funcionalidades

- ✅ Adicionar moedas (Real, Dólar, Euro)
- ✅ Remover moedas selecionadas
- ✅ Visualizar todas as moedas armazenadas
- ✅ Calcular total convertido para Reais
- ✅ Interface gráfica intuitiva

## 📝 Licença

Projeto educacional - Livre para uso acadêmico.
