create database phanhoi_db

go

use phanhoi_db

create table PhanHoi
(
	maPhanHoi int identity primary key,
	hoTen varchar(50),
	email varchar(100),
	noiDung text
)