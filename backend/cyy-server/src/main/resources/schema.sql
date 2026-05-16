CREATE TABLE IF NOT EXISTS template (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    slug         VARCHAR(64)  NOT NULL UNIQUE,
    title        VARCHAR(128) NOT NULL,
    category     VARCHAR(32)  NOT NULL,
    tone         VARCHAR(32)  NOT NULL,
    summary      TEXT,
    description  TEXT,
    price        INT          NOT NULL DEFAULT 0,
    badge        VARCHAR(64),
    version      VARCHAR(64),
    compatibility VARCHAR(128),
    accent       VARCHAR(16),
    palette      JSON,
    pages        JSON,
    features     JSON,
    demo_url     VARCHAR(255),
    purchase_url VARCHAR(255),
    created_at   DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at   DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS orders (
    id            VARCHAR(32) PRIMARY KEY,
    template_slug VARCHAR(64)  NOT NULL,
    template_id   BIGINT,
    plan_id       VARCHAR(32)  NOT NULL,
    project_name  VARCHAR(128) NOT NULL,
    contact       VARCHAR(255) NOT NULL,
    note          TEXT,
    status        VARCHAR(32)  NOT NULL DEFAULT 'pending',
    created_at    DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS contact (
    id           VARCHAR(32) PRIMARY KEY,
    project_name VARCHAR(128) NOT NULL,
    template_id  BIGINT,
    plan_id      VARCHAR(32)  NOT NULL,
    contact      VARCHAR(255) NOT NULL,
    message      TEXT,
    created_at   DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS pricing_plan (
    id         VARCHAR(32) PRIMARY KEY,
    name       VARCHAR(64) NOT NULL,
    price      VARCHAR(32) NOT NULL,
    subtitle   VARCHAR(128),
    features   JSON,
    featured   TINYINT(1) DEFAULT 0,
    sort_order INT DEFAULT 0
);
