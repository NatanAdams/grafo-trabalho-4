# 🧭 Problema do Caixeiro Viajante (TSP)
### Heurísticas de Inserção em Grafos

---

## 🎓 Contexto Acadêmico

**Disciplina:** Resolução de Problemas com Grafos  
**Instituição:** Universidade de Fortaleza (UNIFOR)  

---

## 📌 Visão Geral

Este projeto apresenta uma abordagem eficiente para o clássico **Problema do Caixeiro Viajante (TSP - Traveling Salesman Problem)**, utilizando **heurísticas de construção incremental**.

Dado um conjunto de cidades representadas por coordenadas 2D, o objetivo é encontrar um circuito que:

- Visite todas as cidades exatamente uma vez  
- Retorne ao ponto de origem  
- Minimize a distância total percorrida  

---

## 🧠 Estratégia Utilizada

O sistema constrói a rota iterativamente utilizando uma:

> 🔁 **Lista Encadeada Circular**

---

## ⚙️ Heurísticas Implementadas

| Heurística | Estratégia | Vantagem | Desvantagem |
| :--- | :--- | :--- | :--- |
| **Nearest Insertion** | Insere a cidade mais próxima | Mais rápida | Menos otimizada |
| **Smallest Insertion** | Menor aumento no custo total | Melhor rota | Mais lenta |

---

##  LINK do video
https://youtu.be/s8Bc2dHobzM

## 💻 Tecnologias Utilizadas

- **Java (OpenJDK 24)**  
- Biblioteca baseada no ecossistema `algs4`
- Renderização gráfica com `StdDraw` 

---

## 👨‍💻 Equipe:

Luis Guilherme Melo - 2410504
José Guilherme De Lima - 2410501
Natan Adams Nunes - 2210351
Samuel Moreira Vieira - 2413536
