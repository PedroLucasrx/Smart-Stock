# SmartStock — Modelagem do Banco de Dados

> **Documentação assistida por IA:** Elaborada com o auxílio do ChatGPT (OpenAI). As decisões técnicas são revisadas e mantidas pelo desenvolvedor do projeto.

## 1. Diagrama de Entidades e Relacionamentos

O modelo inicial do banco de dados é composto por oito entidades:

```mermaid
erDiagram
    CATEGORY ||--o{ PRODUCT : categoriza
    SUPPLIER ||--o{ STOCK_ENTRY : fornece
    STOCK_ENTRY ||--|{ STOCK_ENTRY_ITEM : contem
    PRODUCT ||--o{ STOCK_ENTRY_ITEM : recebido
    CUSTOMER ||--o{ CUSTOMER_ORDER : realiza
    CUSTOMER_ORDER ||--|{ ORDER_ITEM : contem
    PRODUCT ||--o{ ORDER_ITEM : incluido
```

## 2. Principais Decisões de Modelagem

**Preços — Preservação histórica**

- `Product.price`: preço de venda atual.
- `OrderItem.unit_price`: preço no momento da compra.
- `StockEntryItem.unit_cost`: custo de aquisição no momento do recebimento.

Os valores históricos são preservados para evitar que alterações futuras modifiquem registros de transações anteriores.

**Estoque — Quantidades físicas e reservadas**

- `quantity_on_hand`: quantidade física em estoque.
- `quantity_reserved`: quantidade comprometida com pedidos pendentes.
- Estoque disponível: `quantity_on_hand - quantity_reserved`.

Essa abordagem permite controlar reservas sem armazenar uma terceira quantidade redundante.

**Produto e fornecedor — Relacionamento por transações**

A relação conceitual entre produtos e fornecedores é muitos-para-muitos, representada por `StockEntry` e `StockEntryItem`.

Assim, cada entrada registra as quantidades e os custos de aquisição, em vez de apenas associar um fornecedor a um produto.

## 3. Escopo Inicial

O modelo prioriza:

- Integridade referencial e restrições no banco de dados.
- Preservação do histórico de vendas e compras.
- Desativação de produtos em vez de exclusão definitiva.
- Atualizações transacionais do estoque.

Histórico detalhado de movimentações, controle avançado de concorrência e gerenciamento adicional de fornecedores poderão ser implementados em etapas futuras.

---

*Declaração de uso de IA: O ChatGPT (OpenAI) auxiliou na elaboração e organização desta documentação.*