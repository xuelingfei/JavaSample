truncate table `blog`;
insert into `blog`
values (1, 'Java 笔记', 1, 2, '', 'admin', sysdate(), '', null, 0, 1),
       (2, 'Spring Boot 笔记', 1, 2, '', 'admin', sysdate(), '', null, 0, 1),
       (3, 'Spring Cloud 笔记', 1, 2, '', 'admin', sysdate(), '', null, 0, 1),
       (4, 'MyBatis 笔记', 2, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (5, 'MyBatis-Plus 笔记', 2, 1, '', 'admin', sysdate(), '', null, 0, 1);

truncate table `post`;
insert into `post`
values (1, 'MyBatis简介', '第一章', '草稿', '内容', 1, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (2, 'XML配置', '第二章', '草稿', '内容', 1, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (3, 'XML映射文件', '第三章', '草稿', '内容', 1, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (4, '摘要笔记', '', '', '', 1, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (5, 'SQL存储过程', '', '', '', 2, 1, '', 'admin', sysdate(), '', null, 0, 1);

truncate table `comment`;
insert into `comment`
values (1, '用户2评论博文1', 1, 2, '', 'admin', sysdate(), '', null, 0, 1),
       (2, '用户1评论博文2', 2, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (3, '用户2评论博文4', 4, 2, '', 'admin', sysdate(), '', null, 0, 1);

truncate table `tag`;
insert into `tag`
values (1, '教程', '', 'admin', sysdate(), '', null, 0, 1),
       (2, '笔记', '', 'admin', sysdate(), '', null, 0, 1);

truncate table `post_tag`;
insert into `post_tag`
values (1, 1, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (2, 2, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (3, 3, 1, '', 'admin', sysdate(), '', null, 0, 1),
       (4, 4, 2, '', 'admin', sysdate(), '', null, 0, 1),
       (5, 5, 1, '', 'admin', sysdate(), '', null, 0, 1);

truncate table `vehicle`;
insert into `vehicle`
values (1, 2, 1, 4, null, null, '', 'admin', sysdate(), '', null, 0, 1),
       (2, 5, 2, 4, 1, null, '', 'admin', sysdate(), '', null, 0, 1),
       (3, 6, 3, 2, null, 30, '', 'admin', sysdate(), '', null, 0, 1);

truncate table `book`;
insert into `book`
values (1, 'MyBatis', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (2, 'Spring Boot', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (3, 'Spring Cloud', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (4, 'Spring Security', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (5, 'Spring Data JPA', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (6, 'Spring Data Redis', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (7, 'Spring Data MongoDB', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (8, 'Spring Data Elasticsearch', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (9, 'Spring Data Cassandra', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (10, 'Spring Data Neo4j', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (11, 'Spring Data Gemfire', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (12, 'Spring Data Solr', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (13, 'Spring Data Couchbase', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (14, 'Spring Data LDAP', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (15, 'Spring Data Kafka', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (16, 'Spring Data R2DBC', 5, '', 'admin', sysdate(), '', null, 0, 1),
       (17, 'Spring Data JMS', 5, '', 'admin', sysdate(), '', null, 0, 2),
       (18, 'Spring Data AMQP', 5, '', 'admin', sysdate(), '', null, 0, 2),
       (19, 'Spring Data Geode', 5, '', 'admin', sysdate(), '', null, 0, 2),
       (20, 'Spring Data Flow', 5, '', 'admin', sysdate(), '', null, 0, 2),
       (21, 'Spring Data Cloud', 5, '', 'admin', sysdate(), '', null, 0, 2);
