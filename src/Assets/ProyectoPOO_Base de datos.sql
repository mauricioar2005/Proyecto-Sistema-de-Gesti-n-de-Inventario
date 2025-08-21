create database if not exists sistema1;
use sistema1;

create table if not exists usuarios(
id int primary key auto_increment,
usuario varchar(50) unique,
password varchar(255) not null
);

-- Opcional: solo si aún no tienes usuarios cargados
insert into usuarios (usuario, password) values
('manuel','1234'),
('ilich','1234'),
('mauricio','1234');


create table if not exists producto(
idProducto int primary key auto_increment,
folio varchar(20),
nombre varchar(100),
precio float,
fechaCaducidad date,
cantidad int not null,
proveedor varchar(100),
status int default (0)
);


-- Crear tabla cliente
CREATE TABLE IF NOT EXISTS cliente (
idCliente INT PRIMARY KEY AUTO_INCREMENT,
numCliente VARCHAR(20),
nombre VARCHAR(100),
telefono VARCHAR(15),
fechaRegistro DATE,
domicilio VARCHAR(100),
ciudad VARCHAR(25),
estado VARCHAR(25),
status INT DEFAULT (0)
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS pedido (
idPedido INT PRIMARY KEY AUTO_INCREMENT,
folioPedido VARCHAR(20),
nombreCliente VARCHAR(100) NOT NULL,
telefono VARCHAR(15),
fecha DATE,
nombreProducto VARCHAR(100) NOT NULL,
cantidad INT NOT NULL,
status INT DEFAULT 0
) ENGINE=InnoDB;


select*from producto;









