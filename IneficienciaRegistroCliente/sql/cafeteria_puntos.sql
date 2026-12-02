CREATE DATABASE IF NOT EXISTS cafeteria_puntos
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE cafeteria_puntos;

-- ---------------------- TABLAS ----------------------
CREATE TABLE IF NOT EXISTS cliente (
    id_cliente  INT           NOT NULL AUTO_INCREMENT,
    dni         CHAR(8)       NOT NULL,
    nombres     VARCHAR(60)   NOT NULL,
    apellidos   VARCHAR(80)   NOT NULL,
    telefono    VARCHAR(9)    NOT NULL DEFAULT '',
    email       VARCHAR(100)  NOT NULL DEFAULT '',
    puntos      INT           NOT NULL DEFAULT 0,
    PRIMARY KEY (id_cliente),
    UNIQUE KEY uq_cliente_dni (dni),
    CONSTRAINT ck_cliente_puntos CHECK (puntos >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS producto (
    id_producto INT           NOT NULL AUTO_INCREMENT,
    codigo      VARCHAR(10)   NOT NULL,
    nombre      VARCHAR(80)   NOT NULL,
    precio      DECIMAL(8,2)  NOT NULL,
    stock       INT           NOT NULL DEFAULT 0,
    PRIMARY KEY (id_producto),
    UNIQUE KEY uq_producto_codigo (codigo),
    UNIQUE KEY uq_producto_nombre (nombre),
    CONSTRAINT ck_producto_precio CHECK (precio > 0),
    CONSTRAINT ck_producto_stock  CHECK (stock >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS recompensa (
    id_recompensa     INT          NOT NULL AUTO_INCREMENT,
    nombre            VARCHAR(80)  NOT NULL,
    puntos_requeridos INT          NOT NULL,
    stock             INT          NOT NULL DEFAULT 0,
    PRIMARY KEY (id_recompensa),
    UNIQUE KEY uq_recompensa_nombre (nombre),
    CONSTRAINT ck_recompensa_puntos CHECK (puntos_requeridos > 0),
    CONSTRAINT ck_recompensa_stock  CHECK (stock >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS compra (
    id_compra      INT            NOT NULL AUTO_INCREMENT,
    id_cliente     INT            NOT NULL,
    fecha          DATETIME       NOT NULL,
    total          DECIMAL(10,2)  NOT NULL,
    puntos_ganados INT            NOT NULL DEFAULT 0,
    PRIMARY KEY (id_compra),
    CONSTRAINT fk_compra_cliente FOREIGN KEY (id_cliente)
        REFERENCES cliente (id_cliente)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS detalle_compra (
    id_detalle      INT           NOT NULL AUTO_INCREMENT,
    id_compra       INT           NOT NULL,
    id_producto     INT           NOT NULL,
    cantidad        INT           NOT NULL,
    precio_unitario DECIMAL(8,2)  NOT NULL,
    PRIMARY KEY (id_detalle),
    CONSTRAINT fk_detalle_compra   FOREIGN KEY (id_compra)
        REFERENCES compra (id_compra) ON DELETE CASCADE,
    CONSTRAINT fk_detalle_producto FOREIGN KEY (id_producto)
        REFERENCES producto (id_producto),
    CONSTRAINT ck_detalle_cantidad CHECK (cantidad > 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS canje (
    id_canje       INT       NOT NULL AUTO_INCREMENT,
    id_cliente     INT       NOT NULL,
    id_recompensa  INT       NOT NULL,
    fecha          DATETIME  NOT NULL,
    puntos_usados  INT       NOT NULL,
    PRIMARY KEY (id_canje),
    CONSTRAINT fk_canje_cliente    FOREIGN KEY (id_cliente)
        REFERENCES cliente (id_cliente),
    CONSTRAINT fk_canje_recompensa FOREIGN KEY (id_recompensa)
        REFERENCES recompensa (id_recompensa)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS usuario (
    id_usuario INT          NOT NULL AUTO_INCREMENT,
    usuario    VARCHAR(30)  NOT NULL,
    clave      CHAR(64)     NOT NULL,   -- SHA-256 de la contraseña
    nombre     VARCHAR(60)  NOT NULL,
    PRIMARY KEY (id_usuario),
    UNIQUE KEY uq_usuario_usuario (usuario)
) ENGINE=InnoDB;

-- ---------------------- DATOS INICIALES ----------------------
INSERT IGNORE INTO cliente (dni, nombres, apellidos, telefono, email) VALUES
    ('70123456', 'Ana',  'Torres Rojas', '987654321', 'ana@mail.com'),
    ('45678912', 'Luis', 'Gómez Paz',    '912345678', 'luis@mail.com');

INSERT IGNORE INTO producto (codigo, nombre, precio, stock) VALUES
    ('CAF-001', 'Espresso',          6.50, 100),
    ('CAF-002', 'Americano',         7.00, 100),
    ('CAF-003', 'Cappuccino',       10.50,  80),
    ('CAF-004', 'Latte',            11.00,  80),
    ('CAF-005', 'Mocaccino',        12.50,  60),
    ('CAF-006', 'Caramel Macchiato',13.50,  60),
    ('CAF-007', 'Café frío',        12.00,  50);

INSERT IGNORE INTO recompensa (nombre, puntos_requeridos, stock) VALUES
    ('Espresso gratis',          6, 30),
    ('Americano gratis',         8, 30),
    ('Cappuccino gratis',       12, 20),
    ('Café a elección gratis',  15, 20),
    ('2x1 en cualquier café',   25, 10);

-- Usuario del login:  admin  /  admin123
INSERT IGNORE INTO usuario (usuario, clave, nombre) VALUES
    ('admin', SHA2('admin123', 256), 'Administrador');