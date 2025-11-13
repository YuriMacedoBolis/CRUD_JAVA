CREATE DATABASE aula_15;
USE aula_15;

create table tb_produto(
id_produto int not null primary key auto_increment,
nome_produto varchar(100) not null,
preco_produto decimal(10,2) not null
);

insert into tb_produto(nome_produto , preco_produto) values
("Iphone" , 4000),
("Aspirador de pó" , 400),
("Fone de Ouvido" , 200),
("Tablet samsung" , 1900) , 
("O alienista" , 49.90),
("Whisky Macallan" , 350);

select * from tb_produto;

create table tb_cliente(
id_cliente int not null primary key auto_increment,
nome_cliente varchar(100) not null,
cartao_cliente varchar(16)
);

insert into tb_cliente(nome_cliente , cartao_cliente) values
("Junior" , "4984"),
("Fulano" , "1234"),
("Maria" , "5427");

select * from tb_cliente;

create table tb_compra(
id_compra int not null primary key auto_increment,
id_produto int,
id_cliente int,
data_compra datetime,
quantidade int not null,
foreign key(id_produto) references tb_produto(id_produto),
foreign key(id_cliente) references tb_cliente(id_cliente)
);

select * from tb_compra;
