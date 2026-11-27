ALTER TABLE order_details
    ADD CONSTRAINT chk_order_details_discount_limit
    CHECK (discount_amount <= unit_price * quantity);
