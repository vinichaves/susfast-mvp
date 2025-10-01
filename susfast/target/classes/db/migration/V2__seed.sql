insert into facility (name, cnes, address, city, uf) values
 ('UBS Vila Nova', '12345', 'Rua A, 100', 'Americana', 'SP'),
 ('UBS Centro', '67890', 'Rua B, 200', 'Americana', 'SP');

insert into patient (cpf, name, birth_date, phone, email, city, uf)
values ('111.111.111-11', 'Vinicius Chaves', '2001-01-01', '(19) 99999-9999', 'vinicius@mail.com', 'Americana','SP')
on conflict (cpf) do nothing;
