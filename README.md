🌳 Estrutura de Árvore Binária em Java

Este projeto implementa uma **árvore binária** em Java, com inserção por nível (árvore completa), percursos em profundidade (DFS) e busca em largura (BFS).

## 📌 Funcionalidades

* Inserção de nós na árvore (nível a nível)
* Percursos:

  * Pré-ordem (Pre-order)
  * Em-ordem (In-order)
  * Pós-ordem (Post-order)
* Busca de valores na árvore (BFS)

---

## 🧠 Estrutura do Projeto

```
📁 projeto
├── Arvore.java   // Lógica da árvore
├── No.java       // Estrutura do nó
└── Main.java     // Execução e testes
```

---

## 🚀 Como executar

1. Compile os arquivos:

```bash
javac Main.java
```

2. Execute o programa:

```bash
java Main
```

---

## 🔢 Exemplo de Entrada

Os valores inseridos na árvore são:

```java
int[] valores = {5, 3, 8, 1, 4, 7, 9, 2, 6};
```

---

## 📤 Saída esperada

```
=== Travessias em Profundidade (DFS) ===
Pré-ordem  (Raiz -> Esq -> Dir): 5 3 1 2 6 4 8 7 9 
Em-ordem   (Esq -> Raiz -> Dir): 2 1 6 3 4 5 7 8 9 
Pós-ordem  (Esq -> Dir -> Raiz): 2 6 1 4 3 7 9 8 5 

=== Busca na Árvore ===
Valor 7 encontrado na árvore.
Valor 42 NÃO encontrado na árvore.
```

---

## 🔍 Detalhes da Implementação

### 📥 Inserção

A inserção é feita em **nível (BFS)**, garantindo que a árvore fique o mais completa possível.

### 🔄 Percursos (DFS)

* **Pré-ordem:** Raiz → Esquerda → Direita
* **Em-ordem:** Esquerda → Raiz → Direita
* **Pós-ordem:** Esquerda → Direita → Raiz

### 🔎 Busca

A busca percorre a árvore em largura (BFS), verificando cada nó até encontrar o valor.

---

## ⚠️ Observação

Esta implementação **não é uma Árvore Binária de Busca (BST)**, ou seja:

* Os valores **não seguem ordenação**
* A posição dos nós depende apenas da ordem de inserção

---
