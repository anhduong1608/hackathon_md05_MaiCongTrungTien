create database if not exists hackathon_db_01;
use hackathon_db_01;


create table if not exists categogy
(
    category_id   int primary key auto_increment,
    category_name varchar(50) not null unique,
    description   text,
    status        bit default 1
);

create table product
(
    product_id   int primary key auto_increment,
    product_name varchar(100) not null,
    description  text,
    price        double       not null check ( price > 0 ),
    image_url    varchar(255),
    status       bit default 1,
    created_at   datetime,
    category_id  int,
    foreign key (category_id) references categogy (category_id)
);

delimiter &&
create procedure delete_category(id int, out result int)
begin
    if exists(select 1 from product where category_id = id) then
        set result = 0;
    else
        set result = 1;
    end if;

end &&
delimiter &&
