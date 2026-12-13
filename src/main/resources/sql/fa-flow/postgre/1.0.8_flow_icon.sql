-- ------------------------- info -------------------------
-- @@ver: 1_000_008
-- @@info: 表单和流程定义图标转换为 JSON 配置
-- ------------------------- info -------------------------

ALTER TABLE flow_form ALTER COLUMN icon DROP DEFAULT,
    ALTER COLUMN icon TYPE jsonb USING CASE WHEN NULLIF(btrim(icon), '') IS NULL THEN NULL
    ELSE jsonb_build_object('type', 'builtin', 'value', icon) END;

ALTER TABLE flow_process ALTER COLUMN process_icon DROP DEFAULT,
    ALTER COLUMN process_icon TYPE jsonb USING CASE WHEN NULLIF(btrim(process_icon), '') IS NULL THEN NULL
    ELSE jsonb_build_object('type', 'builtin', 'value', process_icon) END;
