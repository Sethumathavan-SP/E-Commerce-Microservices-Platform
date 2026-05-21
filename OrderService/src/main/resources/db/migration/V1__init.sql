CREATE TABLE orders (
    ID INTEGER(20) NOT NULL AUTO_INCREMENT,
    order_number varchar(255) NOT NULL,
    sku_Code varchar(255) NOT NULL,
    price decimal(19,2) NOT NULL,
    quantity int(11),
    primary key (ID)
);