CREATE TABLE usuario (
    nombreUsuario NVARCHAR(50) PRIMARY KEY,
    nombre NVARCHAR(50),
    apellido NVARCHAR(50),
    telefono NVARCHAR(20),
    email NVARCHAR(100),
    contrasena NVARCHAR(50)
);

CREATE TABLE producto (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nombre NVARCHAR(100),
    marca NVARCHAR(50),
    categoria NVARCHAR(50),
    precio DECIMAL(10, 2),
    cantidadDisponible INT
);