```mermaid
erDiagram
    Restaurant ||--o{ MenuItem : offers
    Customer ||--o{ Order : places
    Order ||--o{ OrderItem : contains
    MenuItem ||--o{ OrderItem : included_in
    Order ||--|| Payment : requires
    Order ||--o| DeliveryAgent : assigned_to
    Customer ||--o{ Review : writes
    Order }o--o| Promo : uses
```
