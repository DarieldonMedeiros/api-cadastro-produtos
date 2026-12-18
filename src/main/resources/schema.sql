create table if not exists produto (
    id uuid primary key,
    nome varchar(80) not null,
    centavos integer not null check (centavos > 0)
);