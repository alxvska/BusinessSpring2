-- Создание таблицы при старте приложения
-- H2 выполняет этот файл автоматически благодаря spring.sql.init.mode=always

CREATE TABLE IF NOT EXISTS barakhlo (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    category    VARCHAR(50),
    state       VARCHAR(50),
    description VARCHAR(500),
    price       DOUBLE
);

CREATE TABLE IF NOT EXISTS deal (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    item_id      BIGINT       NOT NULL,
    seller_name  VARCHAR(255) NOT NULL,
    buyer_name   VARCHAR(255) NOT NULL,
    status       VARCHAR(50)  NOT NULL DEFAULT 'NEGOTIATING',
    agreed_price DOUBLE       NOT NULL,
    FOREIGN KEY (item_id) REFERENCES barakhlo(id) ON DELETE CASCADE
);
