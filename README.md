# 🎓 Exercício 2 – FlowLayout

![Java](https://img.shields.io/badge/Java-8%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-blueviolet?style=for-the-badge&logo=java&logoColor=white)
![Layout](https://img.shields.io/badge/Layout-FlowLayout-yellow?style=for-the-badge)
![Status](https://img.shields.io/badge/status-conclu%C3%ADdo-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/license-MIT-lightgrey?style=for-the-badge)
![OO](https://img.shields.io/badge/Paradigma-Orienta%C3%A7%C3%A3o%20a%20Objetos-9cf?style=for-the-badge)

Repositório de exercícios da disciplina de **Orientação a Objetos — PPOO**, com foco em interfaces gráficas utilizando a biblioteca **Swing** do Java.

> Aula 03 PPOO 

---

## 📚 Sobre a aula

Dando continuidade ao estudo de gerenciadores de layout, esta aula aborda o **`FlowLayout`**, o layout mais simples do Swing (e o padrão de containers como `JPanel`). Ele organiza os componentes **em linha**, da esquerda para a direita, quebrando automaticamente para a linha seguinte quando não há mais espaço horizontal disponível. São explorados:

- Alinhamento dos componentes na linha (`FlowLayout.LEFT`, `CENTER`, `RIGHT`);
- Espaçamento **horizontal (hgap)** e **vertical (vgap)** entre os componentes, configuráveis via construtor;
- Comportamento responsivo do layout ao redimensionar a janela (os botões se reorganizam automaticamente);
- Uso do `pack()` para ajustar a janela ao conteúdo, assim como visto no `BorderLayout`.

## 🎯 Objetivo

Criar uma aplicação Swing com uma janela contendo **seis botões**:

- Primeiro
- Segundo
- Terceiro
- Quarto
- Quinto
- Sexto

Configuração do `FlowLayout`:

1. Alinhamento **centralizado**;
2. Espaçamento **horizontal** de **20 pixels**;
3. Espaçamento **vertical** de **15 pixels**.

A janela deve ser dimensionada com `pack()`.

## 🗂 Estrutura do projeto

```
swing-flowlayout/
├── ExFlowLayout.java   # Código-fonte da aplicação
└── README.md           # Este arquivo
```

## ▶️ Como executar

1. Certifique-se de ter o **JDK** instalado (Java 8 ou superior).
2. Compile o código:
   ```bash
   javac ExFlowLayout.java
   ```
3. Execute a aplicação:
   ```bash
   java ExFlowLayout
   ```

## 🖥️ Funcionamento

- A janela **"FlowLayout"** exibe os 6 botões em sequência horizontal, centralizados.
- O layout é criado com `new FlowLayout(FlowLayout.CENTER, 20, 15)`, garantindo 20px de espaço entre botões na horizontal e 15px na vertical (caso haja quebra de linha).
- O tamanho da janela é calculado automaticamente pelo `pack()`, de acordo com o tamanho preferido dos botões e os espaçamentos definidos.
- Ao redimensionar a janela manualmente, os botões se reorganizam dinamicamente — comportamento típico do `FlowLayout`.
- Fechar a janela encerra a aplicação (`EXIT_ON_CLOSE`).

## ⚙️ Parâmetros do FlowLayout utilizados

| Parâmetro | Valor | Significado |
|---|---|---|
| Alinhamento | `FlowLayout.CENTER` | Componentes centralizados em cada linha |
| `hgap` | 20 px | Espaço horizontal entre componentes |
| `vgap` | 15 px | Espaço vertical entre linhas de componentes |

## 🛠 Tecnologias utilizadas

- ☕ Java (Swing)
- 🧩 Programação Orientada a Objetos
- 📐 Gerenciador de layout `FlowLayout`

## ✅ Checklist do exercício

- [x] Seis botões: Primeiro, Segundo, Terceiro, Quarto, Quinto, Sexto
- [x] Uso do `FlowLayout`
- [x] Alinhamento centralizado
- [x] Espaçamento horizontal de 20 pixels
- [x] Espaçamento vertical de 15 pixels
- [x] Janela dimensionada com `pack()`

## ✍️ Autor

Exercício desenvolvido como parte das atividades práticas da disciplina de Orientação a Objetos — Aula 03 PPOO
