![image-20250520200327564](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520200327564.png)

![image-20250520200656290](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520200656290.png)

![image-20250520204935712](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520204935712.png)

![image-20250520210131400](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520210131400.png)

![image-20250520210246826](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520210246826.png)

![image-20250520213959357](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520213959357.png)

![image-20250520214118895](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520214118895.png)

![image-20250520214542797](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520214542797.png)

表格中插入一个字段

alter table [表名] add [字段名] [数据类型]; 

![image-20250520232332629](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520232332629.png)

![image-20250520232458158](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250520232458158.png)

![image-20250521074419992](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250521074419992.png)

```sql
-- 创建表格emp
CREATE TABLE emp(
    id INT COMMENT '编号',
    workno VARCHAR(10) COMMENT '工号',
    name VARCHAR(10) COMMENT '姓名',
    gender CHAR(1) COMMENT '性别',
    age TINYINT UNSIGNED COMMENT '年龄',
    idcard CHAR(18) COMMENT '身份证号',
    entrydate DATE COMMENT '入职时间' 
) COMMENT '员工表' ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 选中employee表
SELECT * from employee

-- emp表插入字段nickname empname cname card
alter table emp add nickname varchar(20);
alter table emp add empname varchar(20);
alter table emp add cname varchar(20);
alter table emp add card varchar(20);
alter table emp add goods varchar(20);
alter table emp add gid int;
alter table emp add cid int;
alter table emp add docdate date;

-- emp表更改字段nickname 为 username 并给定字符占用字节
alter table emp change nickname username varchar(30);

-- 删除字段
alter table emp drop username;

-- 修改表名
alter table emp rename to employee;

-- 查看表结构
desc employee;

-- 创建表emp
create table emp (
	id int,
	name varchar(50),
	age int,
	gender char(1)
)

-- 选中表emp
select * from emp

-- 删除表
drop table if exists emp

-- 删除指定表 并重新创建该表
truncate table emp

-- emp表插入字段workno
alter table emp add workno varchar(50);

-- emp表插入单条数据
insert into emp (id, workno, name) value(1, '测试001', '张三')

-- emp表插入多条数据
insert into emp (id, workno, name) values(2, '测试002', '李四'), (3, '测试003', '王五')

-- 修改id为1的name值
update emp set name = '张三丰' where id = 1
update emp set age = 18 where id = 1
update emp set gender = '男' where id = 1
update emp set name = '项羽' where id = 2
update emp set age = 19 where id = 2
update emp set gender = '女' where id = 2
update emp set age = 20 where id = 3
update emp set gender = '男' where id = 3 
update emp set name = '张飞' where id = 3
update emp set name = '李逵' where id = 4

-- 插入一条数据
insert into emp (id, name, age, gender, workno) value(4, '关羽', 21, '男', '测试004')

-- emp表插入字段entrydate
alter table emp add entrydate date;

-- 修改emp所有entrydate字段的值
update emp set entrydate = '2025-05-21' 

-- 删除gender为女的数据
delete from emp where gender = '女'

-- 删除emp表
delete from emp

-- emp中插入一条数据
insert into emp (id, name, age, gender, workno, entrydate) value(1, '张三', 19, '男', '测试人员', '2025-05-21')
```

services.msc进入服务

![image-20250904080909310](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250904080909310.png)

### DCL-管理用户(修改数据库链接的相关信息)

![image-20250904082453481](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250904082453481.png)

报错问题解决:ERROR 2061 (HY000): Authentication plugin 'caching_sha2_password' reported error: Authentication requires secure connection.

![image-20250904110054496](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250904110054496.png)

![image-20250904110557383](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250904110557383.png)

![image-20250904115709946](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250904115709946.png)

![image-20250904220315918](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250904220315918.png)

![image-20250916232915192](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20250916232915192.png)

```sql
show create table result

select concat(
	'insert into result (studentno, subjectno, examdate, studentresult) values (',
	studentno, ', ',
	ifnull(subjectno, 'null'), ',' ,
	ifnull(examdate, 'null'), ',' ,
	ifnull(studentresult, 'null'),
	')'
) as insert_sql from result

alter table result add subjectname varchar(50) not null

insert into result('subjectname') values ('C语言-1')

, ('高等数学-4'), ('高等数学-3'), ('高等数学-2'), ('高等数学-1')

update result set subjectname = 'C语言-1' where subjectno = 5
update result set subjectname = '高等数学-2' where subjectno = 2;
update result set subjectname = '高等数学-3' where subjectno = 3;
update result set subjectname = '高等数学-4' where subjectno = 4;
update result set subjectname = '高等数学-1' where subjectno = 1;


SELECT CONCAT(
  'INSERT INTO subject (subjectno, subjectname, classhour, gradeid) VALUES (',
  subjectno, ', ',
  QUOTE(subjectname), ', ',
  IFNULL(classhour, 'NULL'), ', ',
  IFNULL(gradeid, 'NULL'),
  ');'
) AS insert_sql
FROM subject;


select * from result


create table testmd5(
	id int(4) not null,
	name varchar(20) not null,
	pwd varchar(50) not null,
	primary key (id)
) engine = innodb default charset=utf8

insert into  values(1, '张三', '123456'),(2, '李四', '123456'),(3, '王五', '123456')

update testmd5 set pwd=md5(pwd)

select * from testmd5
```

![image-20251003103819024](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251003103819024.png)

![image-20251005170412282](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251005170412282.png)

![image-20251023214526409](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251023214526409.png)

![image-20251024100643640](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251024100643640.png)

![image-20251024105803679](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251024105803679.png)

![image-20251024163236657](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251024163236657.png)

### 数据库驱动报错

```java
com.mysql.cj.exceptions.UnableToConnectException: Public Key Retrieval is not allowed at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method) ~[na:na] at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77) ~[na:na] at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45) ~[na:na]
```

#### 原因

<span style="color: blue">com.mysql.cj.exceptions.UnableToConnectException: Public Key Retrieval is not allowed</span>

表示 **MySQL 连接时客户端不允许公钥检索（Public Key Retrieval）**。
 这是 MySQL 8+ 在启用 `caching_sha2_password` 身份验证时的常见问题。

#### 解决方案

![image-20251101111332626](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251101111332626.png)

### 事务

![image-20251101175236545](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251101175236545.png)

### case when语句

![image-20251105094637055](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251105094637055.png)

```ABAP
eyJhbGciOiJIUzI1NiJ9.
eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc2MjMyNzczNn0.
tWe_4nw-5S7TdpwF6f8wzQbGe7crVlRwXjfkVcxa1mg
```

请帮我基于如下单元测试方法。改造成一个JWT令牌操作的工具类，类名：JwtUtils,具体要求如下:

1.工具类中有两个方法，一个方法生成令牌，另一个是解析令牌。

2.生成令牌时使用的密钥，和测试类中的一致即可。

3.令牌的过期时间设置3小时.

原始的测试类的代码如下:

