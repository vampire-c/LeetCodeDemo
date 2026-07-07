Create table If Not Exists Customer (id int, name varchar (25), referee_id int);
Truncate table Customer;
insert into Customer (id, name, referee_id) values ('1', 'Will', NULL);
insert into Customer (id, name, referee_id) values ('2', 'Jane', NULL);
insert into Customer (id, name, referee_id) values ('3', 'Alex', '2');
insert into Customer (id, name, referee_id) values ('4', 'Bill', NULL);
insert into Customer (id, name, referee_id) values ('5', 'Zack', '1');
insert into Customer (id, name, referee_id) values ('6', 'Mark', '2');

-- +-------------+---------+
-- | Column Name | Type    |
-- +-------------+---------+
-- | id          | int     |
-- | name        | varchar |
-- | referee_id  | int     |
-- +-------------+---------+
-- 在 SQL 中，id 是该表的主键列。
-- 该表的每一行表示一个客户的 id、姓名以及推荐他们的客户的 id。
-- 找出以下客户的姓名：
--
-- 被任何 id != 2 的用户推荐。
-- 没有被 任何用户推荐。
-- 以 任意顺序 返回结果表。
--
-- 结果格式如下所示。

select name
from Customer
where referee_id is null
   or referee_id != 2;