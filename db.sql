use finanzas_personales;

create table users(
	id integer auto_increment primary key,
    username varchar(20) not null unique,
    email varchar(30) not null unique,
    hash_password varchar(300) not null,
    created_at timestamp not null default current_timestamp,
    update_at timestamp not null default current_timestamp on update current_timestamp
);

create table categories(
	id integer auto_increment primary key,
    category_name varchar(20) not null unique,
    created_at timestamp not null default current_timestamp,
    update_at timestamp not null default current_timestamp on update current_timestamp
);

create table incomes(
	id integer auto_increment primary key,
    amount decimal(15,2) not null,
    income_description varchar(100),
    user_id integer not null,
    created_at timestamp not null default current_timestamp,
    update_at timestamp not null default current_timestamp on update current_timestamp,
    constraint fk_income_user foreign key(user_id) references users(id)
);

create table expenses(
	id integer auto_increment primary key,
    amount decimal(15,2) not null,
    expense_description varchar(100),
    category_id integer not null,
    user_id integer not null,
    created_at timestamp not null default current_timestamp,
    update_at timestamp not null default current_timestamp on update current_timestamp,
    constraint fk_expense_user foreign key(user_id) references users(id),
    constraint fk_expense_category foreign key(category_id) references categories(id)
);