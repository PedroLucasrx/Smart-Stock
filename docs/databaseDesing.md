# SmartStock — Database Design

> **AI-assisted documentation:** Prepared with assistance from ChatGPT (OpenAI). Technical decisions are reviewed and maintained by the project developer.

## 1. Entity Relationship Diagram

The initial database consists of eight entities:

```mermaid
erDiagram
    CATEGORY ||--o{ PRODUCT : categorizes
    SUPPLIER ||--o{ STOCK_ENTRY : supplies
    STOCK_ENTRY ||--|{ STOCK_ENTRY_ITEM : contains
    PRODUCT ||--o{ STOCK_ENTRY_ITEM : received
    CUSTOMER ||--o{ CUSTOMER_ORDER : places
    CUSTOMER_ORDER ||--|{ ORDER_ITEM : contains
    PRODUCT ||--o{ ORDER_ITEM : included_in
```

## 2. Key Design Decisions

**Pricing — Historical snapshots**

- `Product.price`: current sales price.
- `OrderItem.unit_price`: price at the time of purchase.
- `StockEntryItem.unit_cost`: acquisition cost at the time of receipt.

Historical prices are preserved to prevent future changes from affecting previous transactions.

**Inventory — Physical and reserved quantities**

- `quantity_on_hand`: physical stock.
- `quantity_reserved`: stock committed to pending orders.
- Available stock is calculated as `quantity_on_hand - quantity_reserved`.

This approach simplifies inventory queries while supporting stock reservations.

**Product-Supplier — Transaction-based relationship**

Products and suppliers have a conceptual many-to-many relationship, represented through `StockEntry` and `StockEntryItem`.

This records actual purchases, including quantities and acquisition costs, rather than simply associating suppliers with products.

## 3. Initial Scope

The model prioritizes:

- Referential integrity and database constraints.
- Historical order and purchase records.
- Product deactivation instead of physical deletion.
- Transactional inventory updates.

Inventory movement history, advanced concurrency control, and additional supplier-product management remain subjects for future development.

---

*AI disclosure: ChatGPT (OpenAI) assisted in drafting and organizing this documentation.*