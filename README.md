# 🧼 Clean Code

Este módulo reúne exemplos práticos baseados nos princípios do livro **Clean Code (Robert C. Martin)**, com implementações `Antes → Depois` para demonstrar problemas comuns e como resolvê-los de forma limpa, clara e sustentável.

O objetivo é proporcionar um laboratório de refatoração, onde cada tópico contém um exemplo com foco em:

✔ Legibilidade  
✔ Clareza de intenção  
✔ Baixa complexidade  
✔ Facilidade de manutenção

---

## 📁 Estrutura

| Tópico | O que é tratado? |
|---|---|
| `nomes_significativos` | Nomear melhor variáveis, funções e classes |
| `metodos_pequenos` | Redução de responsabilidade e refino de tamanho de métodos |
| `numeros_magicos` | Eliminar literais soltos substituindo por constantes significativas |
| `objeto_parametro` | Reduzir número de parâmetros criando objeto único de intenção |
| `remocao_duplicidade` | DRY (Don't Repeat Yourself) – evitar lógica repetida |
| `retorno_antecipado` | Early Return – reduzir if aninhado e complexidade |

Cada diretório contém uma versão **Antes** e outra **Depois**, com refatoração aplicada.

---

## 1️⃣ Nomes Significativos

Variáveis, métodos e classes devem comunicar sua intenção.  
Se o leitor precisa **adivinhar** o que algo faz, o nome está ruim.

### 🔥 Problema abordado
- Código pouco expressivo
- Necessidade de comentários para entender
- Ambiguidade e falta de contexto

### ✔ Solução
Usar nomes que expliquem o propósito sem precisar de comentário.

### 📌 Exemplo aplicado no projeto
| Arquivo | Descrição                                |
|---|------------------------------------------|
| `ExemploNomesSignificativosAntes.java` | Código com variáveis e métodos vagos     |
| `ExemploNomesSignificativosDepois.java` | Refatoração com nomes claros e objetivos |

---

## 2️⃣ Métodos Pequenos

Métodos longos geram confusão, tornam testes difíceis e violam o SRP.

### 🔥 Problema abordado
- Métodos grandes com múltiplas responsabilidades
- Dificuldade de leitura e manutenção
- Complexidade escondida

### ✔ Solução
Quebrar etapas em métodos menores com nomes claros, cada uma fazendo apenas *uma coisa*.

### 📌 Exemplo aplicado no projeto
| Arquivo | Descrição |
|---|---|
| `ExemploMetodosPequenosAntes.java` | Método longo com múltiplas tarefas |
| `ExemploMetodosPequenosDepois.java` | Mesma lógica dividida em blocos menores e reutilizáveis |

---

## 3️⃣ Números Mágicos

Valores literais no código escondem significado e dificultam ajustes futuros.

### 🔥 Problema abordado
- Literais espalhados pelo código
- Dificuldade de manutenção
- Falta de clareza sem comentários

### ✔ Solução
Substituir literais por constantes nomeadas.

### 📌 Exemplo aplicado no projeto
| Arquivo | Descrição |
|---|---|
| `ExemploNumerosMagicosAntes.java` | Número solto no código (`120`) |
| `ExemploNumerosMagicosDepois.java` | Constante `LIMITE_VELOCIDADE` torna intenção explícita |

---

## 4️⃣ Objeto Parâmetro (Parameter Object)

Assinaturas de métodos cheias de parâmetros são difíceis de ler, testar e manter.

### 🔥 Problema abordado
- Muitos argumentos no método
- Ordem difícil de lembrar
- Complexidade de uso

### ✔ Solução
Criar uma classe que agrupe todos os parâmetros de intenção comum.

### 📌 Exemplo aplicado no projeto
| Arquivo | Descrição |
|---|---|
| `ExemploObjetoParametroAntes.java` | Método com lista extensa de parâmetros |
| `ExemploObjetoParametroDepois.java` | Refatoração com `ConfiguracaoRelatorio` como objeto único |

---

## 5️⃣ Remoção de Duplicidade (DRY)

Código duplicado aumenta risco de erro e demanda manutenção em vários lugares.

### 🔥 Problema abordado
- Mesma regra repetida em diferentes métodos
- Alterar lógica exige mutações múltiplas
- Dificuldade de evolução do código

### ✔ Solução
Extrair lógica comum para um método único reutilizável.

### 📌 Exemplo aplicado no projeto
| Arquivo | Descrição |
|---|---|
| `ExemploRemocaoDuplicidadeAntes.java` | Dois métodos com regra repetida |
| `ExemploRemocaoDuplicidadeDepois.java` | Extração de método comum `pedidoTemDireitoAFreteGratis()` |

---

## 6️⃣ Retorno Antecipado (Early Return)

Evitar aninhamento excessivo (`if` dentro de `if`) reduz complexidade e facilita leitura.

### 🔥 Problema abordado
- Código em forma de pirâmide
- Muitas condições aninhadas
- Necessidade constante de rolar tela para entender fluxo

### ✔ Solução
Retornar cedo quando condição inválida for encontrada.  
O fluxo principal fica limpo e direto.

### 📂 Exemplo aplicado no projeto
| Arquivo | Descrição |
|---|---|
| `ExemploRetornoAntecipadoAntes.java` | Aninhamento profundo usando múltiplos `if` |
| `ExemploRetornoAntecipadoDepois.java` | Uso de validações diretas com return imediato |

---

🚀 *O código limpo é aquele que você entende sem esforço.*


# 🧩 Design Patterns

Este módulo reúne exemplos práticos de **Design Patterns**, com foco em código limpo, flexível e fácil de aplicar no dia a dia.  
Uma referência rápida para consulta, aprendizado e experimentação. 🚀

---

## 🔥 Strategy Pattern

### 🔷 Características do Strategy
- Todas as implementações seguem **o mesmo contrato** (interface ou classe base).
- Cada comportamento é isolado em uma **classe específica**.
- O mesmo método pode gerar resultados diferentes conforme a implementação (estratégia) utilizada.
- O algoritmo pode ser trocado **sem alterar o código cliente**.
- Permite decidir o comportamento ideal **em tempo de execução**.
- Fácil de testar individualmente, devido ao isolamento das regras.
- Se integra muito bem com **Factory**, que pode escolher qual estratégia aplicar.

### 🧠 Quando usar
- Quando existem várias formas corretas de executar uma mesma operação.
- Quando o número de regras tende a crescer ou mudar ao longo do tempo.
- Quando a classe começa a ter muitos `if/else` para decidir o fluxo.
- Quando é desejável adicionar novos comportamentos sem modificar os existentes.

### 📌 Benefícios
- Código mais limpo e modular.
- Facilidade de extensão sem alterar código já implementado.
- Regras separadas e independentes, aumentando clareza.
- Melhor testabilidade e manutenção a longo prazo.

### 📂 Exemplo aplicado no projeto
| Estratégia | O que muda? |
|---|---|
| `CalculoFreteEconomico` | desconto por valor + frete grátis para VIP |
| `CalculoFreteExpresso`  | taxa extra por região + prazo menor para VIP |
| `CalculoFreteRetiradaLoja` | sem frete — prazo reduzido |

---

## 🏗 Template Method Pattern

### 🔷 Características do Template Method
- O fluxo de execução é definido em um método principal (template) e permanece fixo.
- Esse método costuma ser `final` para garantir a ordem das etapas.
- A classe base define a estrutura; subclasses personalizam apenas o que varia.
- Parte da lógica é compartilhada, outra parte é sobrescrita conforme a necessidade.
- Possui métodos abstratos (obrigatórios) e métodos concretos opcionais (hooks).

### 🧠 Quando usar
- Quando o processo é sempre o mesmo, mas os detalhes mudam em cada implementação.
- Quando deseja padronizar execução e ainda permitir variações controladas.
- Quando há repetição de fluxo com pequenas diferenças entre implementações.
- Quando adicionar um novo comportamento não deve exigir reescrever o processo todo.

### 📌 Benefícios
- Reduz duplicação ao centralizar o fluxo na classe base.
- Proporciona consistência entre implementações.
- Facilita extensão apenas sobrescrevendo etapas específicas.
- Mantém o código organizado e previsível para manutenção.

### 📂 Exemplo aplicado no projeto
| Classe | Função |
|---|---|
| `RelatorioTemplate` | Define o processo `gerar()` com etapas fixas |
| `RelatorioProdutos` | Implementação específica para produtos |
| `RelatorioClientes` | Implementação específica para clientes |
| `RelatorioVendas` | Implementação específica para vendas |

---

## 🧱 Builder Pattern

### 🔷 Características do Builder
- Construção incremental de objetos complexos.
- Evita construtores com muitos parâmetros.
- Facilita criação com campos opcionais e combinações variadas.
- Permite encadeamento fluente de métodos.
- Útil para montar SQL, HTML, JSON, relatórios, comandos e documentos.
- O foco é construir, passo a passo.

### 🧠 Quando usar
- Quando o objeto possui muitos argumentos possíveis.
- Quando há grande quantidade de campos opcionais.
- Quando a construção envolve validações e condicionais.
- Quando código de criação começa a se tornar confuso.
- Quando legibilidade e flexibilidade são prioridades.

### 📌 Benefícios
- Código mais claro ao criar estruturas complexas.
- Menor chance de erro por ordem de parâmetros incorreta.
- Fácil expansão para novos atributos.
- Evita repetições na montagem.
- Aumenta a legibilidade da intenção do código.

### 📂 Exemplo aplicado no projeto

Construção de SQL para relatório de vendas.

| Sem Builder | Com Builder |
|---|---|
| Concatenação manual via StringBuilder | API fluente com SqlSelect.builder() |
| Múltiplos if para montar trechos | whereIf() reduz ruído e repetição |
| Difícil de ler e manter | Extensível, claro e modular |
| Construção dispersa no método | Construção centralizada |