-- ------------------------- info -------------------------
-- @@ver: 1_000_008
-- @@info: 表单和流程定义图标转换为 JSON 配置
-- ------------------------- info -------------------------

ALTER TABLE flow_form MODIFY COLUMN icon TEXT NULL;
UPDATE flow_form SET icon = CASE WHEN TRIM(icon) = '' THEN NULL
    ELSE JSON_OBJECT('type', 'builtin', 'value', icon) END WHERE icon IS NOT NULL;
ALTER TABLE flow_form MODIFY COLUMN icon JSON NULL COMMENT '图标';

ALTER TABLE flow_process MODIFY COLUMN process_icon TEXT NULL;
UPDATE flow_process SET process_icon = CASE WHEN TRIM(process_icon) = '' THEN NULL
    ELSE JSON_OBJECT('type', 'builtin', 'value', process_icon) END WHERE process_icon IS NOT NULL;
ALTER TABLE flow_process MODIFY COLUMN process_icon JSON NULL COMMENT '图标';
