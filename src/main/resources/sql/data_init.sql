truncate table `origin`;
insert into `origin` (id, name)
values (1, '初一'),
       (2, '初二');

truncate table `tenant`;
insert into `tenant`
values (1, '租户一', '13666666666', '张三', '', 'admin', sysdate(), '', null, 0, 1),
       (2, '租户二', '13888888888', '李四', '', 'admin', sysdate(), '', null, 0, 2);

truncate table `user`;
insert into `user` (id, name, password, email,
                    remark, create_by, create_time, update_by, update_time, deleted, tenant_id)
values (1, '小万', '91c0eda011d083363259069b36f4e4b0', '', '', 'admin', sysdate(), '', null, 0, 1),
       (2, '小涂', '91c0eda011d083363259069b36f4e4b0', '', '', 'admin', sysdate(), '', null, 0, 1),
       (5, '佚名', '91c0eda011d083363259069b36f4e4b0', '', '', 'admin', sysdate(), '', null, 0, 1);
