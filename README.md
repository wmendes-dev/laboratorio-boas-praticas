# 🧩 Design Patterns

Este projeto reúne exemplos práticos de **Design Patterns**, com foco em código limpo, flexível e fácil de aplicar no dia a dia.  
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