IF DB_ID('TareaLogin') IS NULL
    CREATE DATABASE TareaLogin;
GO

USE TareaLogin;
GO

-- Productos
IF OBJECT_ID('dbo.Productos', 'U') IS NOT NULL
    DROP TABLE dbo.Productos;
GO

CREATE TABLE dbo.Productos (
    idProducto        INT           PRIMARY KEY,
    NombreProducto    VARCHAR(140)  NOT NULL,
    MarcaProducto     VARCHAR(140)  NOT NULL,
    CategoriaProducto VARCHAR(140)  NOT NULL,
    PrecioProducto    DECIMAL(10,2) NOT NULL,
    StockProducto     INT           NOT NULL
);
GO

-- Usuarios
IF OBJECT_ID('dbo.Usuarios', 'U') IS NOT NULL
    DROP TABLE dbo.Usuarios;
GO

CREATE TABLE dbo.Usuarios (
    Idusuario        INT IDENTITY(1,1) PRIMARY KEY,
    Nombreusuario    VARCHAR(50)  NOT NULL,
    Apellidousuario  VARCHAR(50)  NOT NULL,
    Telefonousuario  bigint  NOT NULL,
    Correousuario    VARCHAR(100) NOT NULL,
    Usuario   VARCHAR(30)  NOT NULL UNIQUE,
    Contraseña     VARCHAR(50)  NOT NULL
);
GO

-- Datos Usuarios
INSERT INTO dbo.Usuarios
    (NombreUsuario, Apellidousuario, Telefonousuario, Correousuario, Usuario, Contraseña)
VALUES
    ('Juan', 'Perez', 8098572538, 'juan.perez@gmail.com', 'jperez', '1234'),
    ('Maria', 'Gomez', 8296950000, 'maria.gomez@gmail.com', 'mgomez', '7410'),
    ('Carlos', 'Santos', 8491540542, 'carlos.santos@hotmail.com', 'csantos', '9632'),
    ('Ana', 'Martinez', 8093266859, 'ana.martinez@gmail.com', 'amartinez', '7854'),
    ('Luis', 'Rodriguez', 8290211524, 'luis.rodriguez@outlook.com', 'lrodriguez', '9658');
GO

-- Datos Productos
INSERT INTO dbo.Productos
    (idProducto, NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto, StockProducto)
VALUES
    (253647, 'PlayStation5', 'Sony', 'Consola', 33999.99, 15),
    (485754, 'Lavadora', 'Samsung', 'Electrodomestico', 32999.99, 32),
    (859632, 'Nevera', 'Toshiba', 'Electrodomestico', 34999.99, 27),
    (245124, 'televisor', 'LG', 'Electrodomestico', 22999.99, 13),
    (021546, 'Colchon', 'Rex', 'Inmueble', 13999.99, 12);
GO

-- Verificar
SELECT * FROM dbo.Usuarios;
SELECT * FROM dbo.Productos;
GO