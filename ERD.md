# ERD đơn hàng Scalys (Flyway V24–V25)

```mermaid
erDiagram
    CUSTOMER_ACCOUNTS |o--o{ ORDERS : places
    CUSTOMER_PROMOTION_CODES |o--o{ ORDERS : discounts
    ORDERS ||--|{ ORDER_DETAILS : contains
    PRODUCTS ||--o{ ORDER_DETAILS : appears_in
    ORDERS ||--o{ EMAIL_OUTBOX : notifies
    ORDERS ||--o{ WARRANTY_CLAIMS : supports

    ORDERS {
        bigint id PK
        varchar public_code UK
        bigint customer_account_id FK
        bigint promotion_code_id FK
        varchar customer_name
        varchar phone
        varchar email
        varchar fulfillment_method
        numeric discount_amount
        numeric total_amount
        varchar payment_method
        varchar payment_status
        varchar status
        timestamptz created_at
    }

    ORDER_DETAILS {
        bigint id PK
        bigint order_id FK
        bigint product_id FK
        integer quantity
        numeric unit_price
        numeric discount_amount
    }

    PRODUCTS {
        bigint id PK
        varchar name
        varchar kind
        numeric price
        integer stock_quantity
        varchar status
    }

    CUSTOMER_ACCOUNTS {
        bigint id PK
        varchar email UK
    }

    CUSTOMER_PROMOTION_CODES {
        bigint id PK
        varchar code UK
    }

    EMAIL_OUTBOX {
        bigint id PK
        bigint order_id FK
    }

    WARRANTY_CLAIMS {
        bigint id PK
        bigint order_id FK
    }
```

Một lần thanh toán giỏ hàng tạo **một** dòng `orders` và **một hoặc nhiều** dòng
`order_details`. Ví dụ đặt hai sản phẩm cùng lúc: `orders` có 1 dòng,
`order_details` có 2 dòng cùng `order_id`. `unit_price` là giá chốt tại thời điểm
đặt hàng; `total_amount` là tổng sau giảm giá của cả đơn.

Flyway V24 sao chép mỗi đơn cũ sang một dòng chi tiết và giữ nguyên mã đơn cũ.
Các dòng giỏ hàng lịch sử vẫn là những đơn riêng vì chúng có thể đã được xác nhận,
hủy hoặc thanh toán khác nhau. `checkout_group` chỉ còn dùng để đối soát các giao
dịch lịch sử đó; đơn mới không cần cột này.
