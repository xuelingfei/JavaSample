-- ----------------------------
-- 原初对象（不继承基类）
-- ----------------------------
drop table if exists `origin`;
create table `origin`
(
    id      bigint(20)  not null auto_increment comment '主键ID',
    name    varchar(50) null default '' comment '名称',
    deleted int(1)      null default 0 comment '逻辑删除：0-未删除，1-已删除',
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 0
    comment = '原初对象';

-- ----------------------------
-- 租户
-- ----------------------------
drop table if exists `tenant`;
create table `tenant`
(
    id          bigint(20)  not null auto_increment comment '主键ID',
    name        varchar(50) null default '' comment '租户名',
    phone       varchar(50) null default '' comment '电话',
    contact     varchar(50) null default '' comment '联系人',
    remark      varchar(500)     default '' comment '备注',
    create_by   varchar(64)      default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)      default '' comment '更新者',
    update_time datetime comment '更新时间',
    deleted     int(1)      null default 0 comment '逻辑删除：0-未删除，1-已删除',
    tenant_id   bigint(20)  null default null comment '租户ID',
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 0
    comment = '租户';

-- ----------------------------
-- 用户
-- ----------------------------
drop table if exists `user`;
create table `user`
(
    id          bigint(20)  not null auto_increment comment '主键ID',
    name        varchar(50) null default '' comment '用户名',
    password    varchar(50) null default '' comment '密码',
    email       varchar(50) null default '' comment '邮箱',
    remark      varchar(500)     default '' comment '备注',
    create_by   varchar(64)      default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)      default '' comment '更新者',
    update_time datetime comment '更新时间',
    deleted     int(1)      null default 0 comment '逻辑删除：0-未删除，1-已删除',
    tenant_id   bigint(20)  null default null comment '租户ID',
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 0
    comment = '用户';
