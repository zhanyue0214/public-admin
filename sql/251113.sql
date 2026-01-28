CREATE TABLE `app4_game_trial_config`
(
    `id`                      bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
    `android_appid`           varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '渠道id',
    `android_appsecret`       varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT 'Appsecret',
    `android_service_key`     varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '服务端Key',
    `ios_appid`               varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '渠道id',
    `ios_appsecret`           varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT 'Appsecret',
    `ios_service_key`         varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '服务端Key',
    `commission`              decimal(10, 2)                                                 DEFAULT NULL COMMENT '佣金',
    `button_text`             varchar(255)                                                   DEFAULT NULL COMMENT '按钮文字',
    `try_api_list_url`        varchar(255)                                                   DEFAULT NULL COMMENT '获取广告列表',
    `my_action_ad_list_url`   varchar(255)                                                   DEFAULT NULL COMMENT '我参与的广告列表',
    `try_api_ad_info_url`     varchar(255)                                                   DEFAULT NULL COMMENT '广告详情',
    `try_api_ad_click_url`    varchar(255)                                                   DEFAULT NULL COMMENT '用户点击-下载APP',
    `service_we_chat`         varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '客服微信',
    `real_name_verification`  varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci    DEFAULT NULL COMMENT '实名提现',
    `withdrawal_instructions` varchar(2000) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL COMMENT '提现说明',
    `del_flag`                char(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci       DEFAULT '0' COMMENT '删除',
    `create_by`               varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci   DEFAULT '' COMMENT '创建者',
    `create_time`             datetime                                                       DEFAULT NULL COMMENT '创建时间',
    `update_by`               varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci   DEFAULT '' COMMENT '更新者',
    `update_time`             datetime                                                       DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1992985661506322435
  DEFAULT CHARSET = utf8mb3
  ROW_FORMAT = DYNAMIC COMMENT ='游戏管理基础配置';

INSERT INTO `sys_menu`(`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `route_name`,
                       `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`,
                       `create_time`, `update_by`, `update_time`, `remark`)
VALUES (2139, '游戏管理', 0, 8, 'app4GameTrial', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'color', 'admin',
        '2025-11-13 20:41:15', 'admin', '2025-11-13 21:59:17', '');

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('基础配置', '2139', '1', 'app4Config', 'app4GameTrial/app4Config/index', 1, 0, 'C', '0', '0',
        'app4GameTrial:app4Config:list', '#', 'admin', sysdate(), '', null, '基础配置菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('基础配置查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4Config:query', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('基础配置新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4Config:add', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('基础配置修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4Config:edit', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('基础配置删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4Config:remove', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('基础配置导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4Config:export', '#', 'admin',
        sysdate(), '', null, '');

CREATE TABLE `app4_game_trial_ad_type`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT 'id',
    `code_mes`    varchar(255) NOT NULL COMMENT '类型值',
    `name`        varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL COMMENT '名称',
    `sort`        int          NOT NULL                                         DEFAULT '0' COMMENT '排序',
    `version`     bigint       NOT NULL                                         DEFAULT '1' COMMENT '版本号',
    `del_flag`    char(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci      DEFAULT '0' COMMENT '删除',
    `create_by`   varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                      DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                      DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1989329391381393410
  DEFAULT CHARSET = utf8mb3
  ROW_FORMAT = DYNAMIC COMMENT ='广告类型';

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('广告类型', '2139', '1', 'app4AdType', 'app4GameTrial/app4AdType/index', 1, 0, 'C', '0', '0',
        'app4GameTrial:app4AdType:list', '#', 'admin', sysdate(), '', null, '广告类型菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('广告类型查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4AdType:query', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('广告类型新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4AdType:add', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('广告类型修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4AdType:edit', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('广告类型删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4AdType:remove', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('广告类型导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4AdType:export', '#', 'admin',
        sysdate(), '', null, '');

INSERT INTO `app4_game_trial_ad_type`(`id`, `code_mes`, `name`, `sort`, `version`, `del_flag`,
                                      `create_by`, `create_time`, `update_by`, `update_time`)
VALUES (1989909846728228866, '0', '全部', 100, 7, '0', '1', '2025-11-16 12:14:13', '1', '2025-11-16 12:49:18');
INSERT INTO `app4_game_trial_ad_type`(`id`, `code_mes`, `name`, `sort`, `version`, `del_flag`,
                                      `create_by`, `create_time`, `update_by`, `update_time`)
VALUES (1989911788388892673, '-99', '推荐', 10, 3, '0', '1', '2025-11-16 12:21:56', '1', '2025-11-16 12:44:41');
INSERT INTO `app4_game_trial_ad_type`(`id`, `code_mes`, `name`, `sort`, `version`, `del_flag`,
                                      `create_by`, `create_time`, `update_by`, `update_time`)
VALUES (1989911813177229314, '-98', '简单广告', 9, 7, '0', '1', '2025-11-16 12:22:02', '1', '2025-11-16 12:44:44');
INSERT INTO `app4_game_trial_ad_type`(`id`, `code_mes`, `name`, `sort`, `version`, `del_flag`,
                                      `create_by`, `create_time`, `update_by`, `update_time`)
VALUES (1989917136881565698, '-97', '有福利活动', 8, 2, '0', '1', '2025-11-16 12:43:11', '1', '2025-11-16 12:44:47');
INSERT INTO `app4_game_trial_ad_type`(`id`, `code_mes`, `name`, `sort`, `version`, `del_flag`,
                                      `create_by`, `create_time`, `update_by`, `update_time`)
VALUES (1989917180875620353, '1', '益智', 7, 2, '0', '1', '2025-11-16 12:43:21', '1', '2025-11-16 12:44:49');
INSERT INTO `app4_game_trial_ad_type`(`id`, `code_mes`, `name`, `sort`, `version`, `del_flag`,
                                      `create_by`, `create_time`, `update_by`, `update_time`)
VALUES (1989917247435030530, '3', '手游', 6, 2, '0', '1', '2025-11-16 12:43:37', '1', '2025-11-16 12:44:53');
INSERT INTO `app4_game_trial_ad_type`(`id`, `code_mes`, `name`, `sort`, `version`, `del_flag`,
                                      `create_by`, `create_time`, `update_by`, `update_time`)
VALUES (1989917273074810882, '6', '捕鱼', 5, 4, '0', '1', '2025-11-16 12:43:43', '1', '2025-11-16 12:53:51');
INSERT INTO `app4_game_trial_ad_type`(`id`, `code_mes`, `name`, `sort`, `version`, `del_flag`,
                                      `create_by`, `create_time`, `update_by`, `update_time`)
VALUES (1989917293895335937, ' 7', '免安装', 4, 2, '0', '1', '2025-11-16 12:43:48', '1', '2025-11-16 12:44:58');

CREATE TABLE `app4_user`
(
    `id`            bigint                                                       NOT NULL COMMENT 'id',
    `phone`         varchar(11) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '手机号',
    `pwd`           varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '密码',
    `pwd_temporary` varchar(255)                                                          DEFAULT NULL COMMENT '临时密码',
    `img`           varchar(255)                                                          DEFAULT NULL COMMENT '头像',
    `user_name`     varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '昵称',
    `balance`       decimal(10, 2) unsigned                                      NOT NULL DEFAULT '0.00' COMMENT '余额',
    `real_name`     varchar(255)                                                          DEFAULT NULL COMMENT '真实姓名',
    `status`        varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  NOT NULL DEFAULT '0' COMMENT '状态',
    `version`       bigint                                                       NOT NULL DEFAULT '1' COMMENT '版本号',
    `del_flag`      char(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci              DEFAULT '0' COMMENT '删除',
    `create_by`     varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci          DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                              DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci          DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                              DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `openid` (`pwd`, `del_flag`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb3
  ROW_FORMAT = DYNAMIC COMMENT ='用户表';

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户', '2139', '1', 'app4User', 'app4GameTrial/app4User/index', 1, 0, 'C', '0', '0',
        'app4GameTrial:app4User:list', '#', 'admin', sysdate(), '', null, '用户菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4User:query', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4User:add', '#', 'admin', sysdate(),
        '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4User:edit', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4User:remove', '#', 'admin',
        sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4User:export', '#', 'admin',
        sysdate(), '', null, '');

CREATE TABLE `app4_withdrawal_rules`
(
    `id`            bigint         NOT NULL COMMENT 'id',
    `amount`        decimal(10, 2) NOT NULL COMMENT '提现金额',
    `task_count`    int            NOT NULL COMMENT '要求完成任务数',
    `sort`          int            NOT NULL COMMENT '排序',
    `review_status` varchar(1)                                                   DEFAULT NULL COMMENT '提现审核',
    `status`        varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT NULL COMMENT '状态',
    `del_flag`      varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  DEFAULT '0' COMMENT '删除',
    `create_by`     varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                     DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb3
  ROW_FORMAT = DYNAMIC COMMENT ='提现规则';

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('提现规则', '2139', '1', 'app4WithdrawalRules', 'app4GameTrial/app4WithdrawalRules/index', 1, 0, 'C', '0', '0',
        'app4GameTrial:app4WithdrawalRules:list', '#', 'admin', sysdate(), '', null, '提现规则菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('提现规则查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4WithdrawalRules:query', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('提现规则新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4WithdrawalRules:add', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('提现规则修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4WithdrawalRules:edit', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('提现规则删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4WithdrawalRules:remove', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('提现规则导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4WithdrawalRules:export', '#',
        'admin', sysdate(), '', null, '');

CREATE TABLE `app4_user_balance_log`
(
    `id`                   bigint                                                        NOT NULL AUTO_INCREMENT COMMENT 'id',
    `user_tb_id`           varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  NOT NULL COMMENT '用户表id',
    `balance_before`       decimal(10, 2)                                                NOT NULL COMMENT '原本余额',
    `balance_change`       decimal(10, 2)                                                NOT NULL DEFAULT '0.00' COMMENT '变更余额',
    `balance_after`        decimal(10, 2)                                                NOT NULL DEFAULT '0.00' COMMENT '变更后金额',
    `type`                 varchar(5) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci   NOT NULL DEFAULT '0' COMMENT '变更类型',
    `task_id`              varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci          DEFAULT NULL COMMENT '任务广告id',
    `withdrawal_rules_id`  bigint                                                                 DEFAULT NULL COMMENT '提现规则id',
    `status`               varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '状态',
    `need_review_status`   varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci   NOT NULL COMMENT '是否需要审核',
    `reason_for_rejection` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci          DEFAULT NULL COMMENT '驳回理由',
    `review_by`            varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci           DEFAULT NULL COMMENT '审核者',
    `review_time`          datetime                                                               DEFAULT NULL COMMENT '审核时间',
    `del_flag`             char(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci               DEFAULT '0' COMMENT '删除',
    `create_by`            varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci           DEFAULT '' COMMENT '创建者',
    `create_time`          datetime                                                               DEFAULT NULL COMMENT '创建时间',
    `update_by`            varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci           DEFAULT '' COMMENT '更新者',
    `update_time`          datetime                                                               DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `userId` (`user_tb_id`, `del_flag`) USING BTREE,
    KEY `idx_user_time_flag` (`user_tb_id`, `create_time`, `del_flag`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2000172195930214402
  DEFAULT CHARSET = utf8mb3 COMMENT ='用户余额变更表';


-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户余额变更', '2139', '1', 'app4UserBalanceLog', 'app4GameTrial/app4UserBalanceLog/index', 1, 0, 'C', '0',
        '0', 'app4GameTrial:app4UserBalanceLog:list', '#', 'admin', sysdate(), '', null, '用户余额变更菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户余额变更查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserBalanceLog:query', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户余额变更新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserBalanceLog:add', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户余额变更修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserBalanceLog:edit', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户余额变更删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserBalanceLog:remove',
        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户余额变更导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserBalanceLog:export',
        '#', 'admin', sysdate(), '', null, '');

CREATE TABLE `app4_user_real_name`
(
    `id`                   bigint                                                        NOT NULL COMMENT 'id',
    `user_tb_id`           varchar(32) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci  NOT NULL COMMENT '用户表id',
    `real_name`            varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '真实姓名',
    `id_card`              varchar(30)                                                   NOT NULL DEFAULT '0.00' COMMENT '身份证',
    `phone`                varchar(30)                                                            DEFAULT '0.00' COMMENT '手机号',
    `qq`                   varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci          DEFAULT NULL COMMENT 'QQ',
    `we_chat`              varchar(255)                                                           DEFAULT '0' COMMENT '微信号',
    `alipay_logon_id`      varchar(255)                                                           DEFAULT NULL COMMENT '支付宝登录号',
    `alipay_name`          varchar(255)                                                           DEFAULT NULL COMMENT '支付宝姓名',
    `status`               varchar(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci   NOT NULL DEFAULT '0' COMMENT '状态',
    `reason_for_rejection` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci          DEFAULT NULL COMMENT '驳回理由',
    `version`              bigint                                                        NOT NULL DEFAULT '1' COMMENT '版本号',
    `del_flag`             char(1) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci               DEFAULT '0' COMMENT '删除',
    `create_by`            varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci           DEFAULT '' COMMENT '创建者',
    `create_time`          datetime                                                               DEFAULT NULL COMMENT '创建时间',
    `update_by`            varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci           DEFAULT '' COMMENT '更新者',
    `update_time`          datetime                                                               DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `openid` (`user_tb_id`, `del_flag`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb3
  ROW_FORMAT = DYNAMIC COMMENT ='用户实名表';

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户实名', '2139', '1', 'app4UserRealName', 'app4GameTrial/app4UserRealName/index', 1, 0, 'C', '0', '0',
        'app4GameTrial:app4UserRealName:list', '#', 'admin', sysdate(), '', null, '用户实名菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户实名查询', @parentId, '1', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserRealName:query', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户实名新增', @parentId, '2', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserRealName:add', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户实名修改', @parentId, '3', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserRealName:edit', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户实名删除', @parentId, '4', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserRealName:remove', '#',
        'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status,
                      perms, icon, create_by, create_time, update_by, update_time, remark)
values ('用户实名导出', @parentId, '5', '#', '', 1, 0, 'F', '0', '0', 'app4GameTrial:app4UserRealName:export', '#',
        'admin', sysdate(), '', null, '');



