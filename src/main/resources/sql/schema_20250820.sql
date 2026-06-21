-- ----------------------------
-- 博客
-- ----------------------------
drop table if exists `blog`;
create table `blog`
(
    id           bigint(20)  not null auto_increment comment '主键ID',
    title        varchar(50) null default '' comment '博客标题',
    author_id    bigint(20)  null default null comment '作者ID',
    co_author_id bigint(20)  null default null comment '共同作者ID',
    remark       varchar(500)     default '' comment '备注',
    create_by    varchar(64)      default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)      default '' comment '更新者',
    update_time  datetime comment '更新时间',
    deleted      int(1)      null default 0 comment '逻辑删除：0-未删除，1-已删除',
    tenant_id    bigint(20)  null default null comment '租户ID',
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 0
    comment = '博客';

-- ----------------------------
-- 博文
-- ----------------------------
drop table if exists `post`;
create table `post`
(
    id          bigint(20)  not null auto_increment comment '主键ID',
    subject     varchar(50) null default '' comment '主题',
    section     varchar(50) null default '' comment '章节',
    draft       varchar(50) null default '' comment '草稿',
    body        varchar(50) null default '' comment '主体',
    blog_id     bigint(20)  null default null comment '博客ID',
    author_id   bigint(20)  null default null comment '作者ID',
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
    comment = '博文';

-- ----------------------------
-- 评论
-- ----------------------------
drop table if exists `comment`;
create table `comment`
(
    id          bigint(20)  not null auto_increment comment '主键ID',
    content     varchar(50) null default '' comment '内容',
    post_id     bigint(20)  null default null comment '博文ID',
    author_id   bigint(20)  null default null comment '作者ID',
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
    comment = '评论';

-- ----------------------------
-- 标签
-- ----------------------------
drop table if exists `tag`;
create table `tag`
(
    id          bigint(20)  not null auto_increment comment '主键ID',
    name        varchar(50) null default '' comment '标签',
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
    comment = '标签';

-- ----------------------------
-- 博文和标签关联关系
-- ----------------------------
drop table if exists `post_tag`;
create table `post_tag`
(
    id          bigint(20) not null auto_increment comment '主键ID',
    post_id     bigint(20) null default null comment '博文ID',
    tag_id      bigint(20) null default null comment '标签ID',
    remark      varchar(500)    default '' comment '备注',
    create_by   varchar(64)     default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)     default '' comment '更新者',
    update_time datetime comment '更新时间',
    deleted     int(1)     null default 0 comment '逻辑删除：0-未删除，1-已删除',
    tenant_id   bigint(20) null default null comment '租户ID',
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 0
    comment = '博文和标签关联关系';

-- ----------------------------
-- 交通工具
-- ----------------------------
drop table if exists `vehicle`;
create table `vehicle`
(
    id                 bigint(20) not null auto_increment comment '主键ID',
    year               int(3)     null default null comment '年份',
    vehicle_type       int(1)     null default null comment '车辆类型：1-轿车，2-面包车，3-卡车',
    door_count         int(1)     null default null comment '车门数量',
    power_sliding_door int(1)     null default null comment '电动推拉门',
    box_volume         int(3)     null default null comment '车厢容积（立方米）',
    remark             varchar(500)    default '' comment '备注',
    create_by          varchar(64)     default '' comment '创建者',
    create_time        datetime comment '创建时间',
    update_by          varchar(64)     default '' comment '更新者',
    update_time        datetime comment '更新时间',
    deleted            int(1)     null default 0 comment '逻辑删除：0-未删除，1-已删除',
    tenant_id          bigint(20) null default null comment '租户ID',
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 0
    comment = '交通工具';

-- ----------------------------
-- 书籍
-- ----------------------------
drop table if exists `book`;
create table `book`
(
    id          bigint(20)  not null auto_increment comment '主键ID',
    name        varchar(50) null default '' comment '书名',
    author_id   bigint(20)  null default null comment '作者ID',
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
    comment = '书籍';
