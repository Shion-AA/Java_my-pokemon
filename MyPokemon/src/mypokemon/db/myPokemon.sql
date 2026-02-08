CREATE DATABASE IF NOT EXISTS myPokemon;
USE myPokemon;

CREATE TABLE monster_species (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    base_hp INT NOT NULL,
    base_atk INT NOT NULL,
    base_defense INT NOT NULL,
    base_speed INT NOT NULL,
    base_coin INT NOT NULL,
    base_exp INT NOT NULL,
    EV_type INT NOT NULL,
--  1:hp 2:atk 3:defence 4:speed
    EV_amount INT NOT NULL,
--  5 or 10
    catch_rate INT NOT NULL,
--  base 10
    type INT NOT NULL,
--  1:fire 2:water 3:grass
    img_path VARCHAR(100) NOT NULL,
    is_special BOOLEAN NOT NULL DEFAULT 0
);

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_name VARCHAR(20) NOT NULL,
    password VARCHAR(20) NOT NULL,
    is_admin BOOLEAN NOT NULL DEFAULT 0,
    is_owner BOOLEAN NOT NULL DEFAULT 0,
    money INT NOT NULL,
    ball INT NOT NULL,
    heal INT NOT NULL,
    x INT NOT NULL DEFAULT 6,
    y INT NOT NULL DEFAULT 21,
    monster_1_id INT NOT NULL DEFAULT 0,
    monster_2_id INT NOT NULL DEFAULT 0,
    monster_3_id INT NOT NULL DEFAULT 0,
    is_new_user BOOLEAN DEFAULT 1
);

CREATE TABLE monsters (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    monster_specie_id INT,
    level INT NOT NULL DEFAULT 1,
    exp INT NOT NULL DEFAULT 0,
    HP INT NOT NULL DEFAULT 0,
    nick_name VARCHAR(100) NOT NULL,
    IV_hp INT NOT NULL,
    IV_atk INT NOT NULL,
    IV_defense INT NOT NULL,
    IV_speed INT NOT NULL,
    EV_hp INT NOT NULL DEFAULT 0,
    EV_atk INT NOT NULL DEFAULT 0,
    EV_defense INT NOT NULL DEFAULT 0,
    EV_speed INT NOT NULL DEFAULT 0,
    is_special BOOLEAN NOT NULL DEFAULT 0,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (monster_specie_id) REFERENCES monster_species(id) ON DELETE CASCADE
);

INSERT INTO monster_species (name, base_hp, base_atk, base_defense, base_speed, base_coin, base_exp, EV_type, EV_amount, catch_rate, type, img_path)
VALUES 
('Tough Slimey', 45, 49, 49, 45, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/1.png'),
('Goblin', 39, 52, 43, 65, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/2.png'),
('Bush', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/3.png'),
('woodguy', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/4.png'),
('Fierce Slimey', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/5.png'),
('Spirit Slimey', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/6.png'),
('Walking Bird', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/7.png'),
('Bird', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/8.png'),
('Walk Egg', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/9.png'),
('Owl', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/10.png'),
('Feathered Duck', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/11.png'),
('Growling', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/12.png'),
('BubbleGum', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/13.png'),
('Weak Devil', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/14.png'),
('Devil', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/15.png'),
('Master Mind', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/16.png'),
('Red Guy', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/17.png'),
('Fake Slime', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/18.png'),
('Torch', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/19.png'),
('Zomby', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/20.png'),
('One Eye', 44, 48, 65, 43, 100, 100, 1, 5, 10, 1, '/mypokemon/images/monster-sprite/21.png'),
('[s]Tough Slimey', 45, 49, 49, 45, 1000, 1000, 1, 50, 10, 1, '/mypokemon/images/monster-sprite/1s.png');

INSERT INTO users (is_admin, user_name, password, money, ball, heal)
VALUES 
(1, 'admin1', 'admin123', 1000, 10, 10),  -- Admin user
(0, 'shion', 'testing', 1000, 10, 10);   -- Regular user

INSERT INTO monsters (user_id, monster_specie_id, level, exp, HP, nick_name, IV_hp, IV_atk, IV_defense, IV_speed, EV_hp, EV_atk, EV_defense, EV_speed)
VALUES 
(2, 1, 50, 100, 100, 'Tough Slimey', 10,10,10,10, 0, 0, 0, 0),
(2, 2, 20, 100, 100, 'goooooblin', 10,10,10,10, 0, 0, 0, 0);