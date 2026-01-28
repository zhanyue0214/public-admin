-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('闲玩回调', '2139', '1', 'app4CallBack', 'app4GameTrial/app4CallBack/index', 1, 0, 'C', '0', '0',
        'app4GameTrial:app4CallBack:list', '#', 'admin', sysdate(), '', null, '闲玩回调菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('闲玩回调查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4CallBack:query', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('闲玩回调新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4CallBack:add', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('闲玩回调修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4CallBack:edit', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('闲玩回调删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4CallBack:remove', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('闲玩回调导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4CallBack:export', '#', 'admin',
        sysdate(), '', null, '');


CREATE TABLE `app4_game_trial_call_back`
(
    `id`          bigint                                                      NOT NULL AUTO_INCREMENT COMMENT 'id',
    `appid`       varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci        DEFAULT NULL COMMENT '开发者ID',
    `ordernum`    varchar(100)                                                NOT NULL COMMENT '订单编号',
    `adtype`      varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci        DEFAULT NULL COMMENT '任务奖励类型',
    `adicon`      varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci        DEFAULT NULL COMMENT '广告图片',
    `appsign`     varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci        DEFAULT NULL COMMENT '用户id',
    `price`       varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci        DEFAULT NULL COMMENT '平台总佣金',
    `money`       varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci        DEFAULT NULL COMMENT '用户建议佣金',
    `commission`  decimal(10, 2)                                                       DEFAULT NULL COMMENT '用户实际佣金',
    `itime`       datetime                                                             DEFAULT NULL COMMENT '用户获得奖励时间',
    `status`      varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '状态',
    `mes`         text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci COMMENT '回调内容',
    `err_mes`     varchar(255)                                                         DEFAULT NULL COMMENT '失败原因',
    `version`     bigint                                                      NOT NULL DEFAULT '1' COMMENT '版本号',
    `del_flag`    char(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci             DEFAULT '0' COMMENT '删除',
    `create_by`   varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci         DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                             DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci         DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                             DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb3 COMMENT ='闲玩回调';



CREATE TABLE `app4_payment_record`
(
    `id`                           bigint                                                       NOT NULL COMMENT 'id',
    `user_tb_id`                   varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '用户表id',
    `rel_balance_log`              bigint                                                         DEFAULT NULL COMMENT '关联的变更记录表',
    `amount`                       decimal(10, 2)                                               NOT NULL COMMENT '打款金额',
    `identity_type`                varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '标识类型',
    `identity`                     varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '参与方的标识 ID',
    `real_name`                    varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '收款真实姓名',
    `status`                       varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci    DEFAULT NULL COMMENT '状态',
    `secondary_verification_label` varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci    DEFAULT '0' COMMENT '二次校验',
    `remark_mes`                   varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '备注',
    `response_code`                varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '网关返回码',
    `response_sub_code`            varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '业务返回码',
    `response_sub_mes`             varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL COMMENT '业务返回码描述',
    `response_json`                varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL COMMENT '业务返回json',
    `del_flag`                     varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci    DEFAULT '0' COMMENT '删除',
    `create_by`                    varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci   DEFAULT '' COMMENT '创建者',
    `create_time`                  datetime                                                       DEFAULT NULL COMMENT '创建时间',
    `update_by`                    varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci   DEFAULT '' COMMENT '更新者',
    `update_time`                  datetime                                                       DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb3 COMMENT ='打款记录';


-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('打款记录', '2139', '1', 'app4PaymentRecord', 'app4GameTrial/app4PaymentRecord/index', 1, 0, 'C', '0', '0',
        'app4GameTrial:app4PaymentRecord:list', '#', 'admin', sysdate(), '', null, '打款记录菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('打款记录查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4PaymentRecord:query', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('打款记录新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4PaymentRecord:add', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('打款记录修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4PaymentRecord:edit', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('打款记录删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4PaymentRecord:remove', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('打款记录导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4PaymentRecord:export', '#',
        'admin', sysdate(), '', null, '');


