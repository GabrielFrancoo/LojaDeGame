# 🎮 Sistema de Loja de Jogos

Um sistema simples de gerenciamento de loja de jogos desenvolvido em Java, demonstrando conceitos de Programação Orientada a Objetos (POO).

## 📋 Descrição

Este projeto implementa um sistema básico de loja de jogos onde clientes podem comprar jogos, gerenciar saldo e visualizar histórico de compras. O sistema demonstra conceitos fundamentais de POO como encapsulamento, associação entre classes e gerenciamento de estado.

## 🏗️ Estrutura do Projeto

```
Game/
├── src/
│   ├── bin/           # Arquivos compilados (.class)
│   ├── Cliente.java   # Classe para gerenciar clientes
│   ├── Game.java      # Classe para representar jogos
│   └── Main.java      # Classe principal com demonstração
└── README.md
```

## 🎯 Funcionalidades

### Classe Game
- **Atributos**: nome, preço, categoria, classificação etária
- **Métodos**: getters e setters com validação
- **Validações**:
  - Nome não pode ser nulo ou vazio
  - Preço deve ser maior ou igual a zero
  - Classificação etária deve estar entre 0 e 18

### Classe Cliente
- **Atributos**: nome, email, saldo, lista de jogos comprados
- **Funcionalidades**:
  - Comprar jogos (verificando saldo disponível)
  - Exibir histórico de compras
  - Calcular total gasto
  - Depositar dinheiro na conta
  - Gerenciar saldo

### Classe Main
- Demonstração do sistema criando instâncias de jogos e clientes
- Simulação de compras e exibição de resultados

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 8 ou superior
- Compilador Java (javac)

### Compilação
```bash
# Navegar para o diretório do projeto
cd Game

# Compilar todos os arquivos Java
javac -d src/bin src/*.java
```

### Execução
```bash
# Executar o programa principal
java -cp src/bin src.Main
```

## 📊 Exemplo de Saída

O programa demonstra:
- Criação de jogos com diferentes características
- Criação de clientes com saldo inicial
- Processo de compra de jogos
- Exibição do histórico de compras
- Cálculo de saldo restante

## 🔧 Conceitos de POO Demonstrados

1. **Encapsulamento**: Atributos privados com acesso via getters/setters
2. **Construtores**: Inicialização de objetos com parâmetros
3. **Associação**: Relacionamento 1:N entre Cliente e Game
4. **Validação**: Verificações nos setters para manter integridade dos dados
5. **Coleções**: Uso de ArrayList para gerenciar jogos comprados

## 👨‍💻 Desenvolvido por

**Gabriel Franco** - Projeto desenvolvido para a disciplina de Programação Orientada a Objetos.

## 📚 Tecnologias Utilizadas

- **Linguagem**: Java
- **Paradigma**: Programação Orientada a Objetos
- **IDE**: Desenvolvido em ambiente Java padrão

## 📝 Notas

- Este é um projeto educacional para demonstrar conceitos básicos de POO
- O sistema não possui persistência de dados (todos os dados são mantidos em memória)
- Foco na estrutura de classes e relacionamentos entre objetos

## 🔮 Possíveis Melhorias

- Implementar sistema de persistência de dados
- Adicionar interface gráfica (GUI)
- Implementar sistema de categorias mais robusto
- Adicionar funcionalidade de busca e filtros
- Implementar sistema de avaliações e comentários
