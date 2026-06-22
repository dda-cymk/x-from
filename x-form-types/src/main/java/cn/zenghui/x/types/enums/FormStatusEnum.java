package cn.zenghui.x.types.enums;

/**
 * 表单状态枚举
 */
public enum FormStatusEnum {

    DRAFT("0", "草稿"),
    PUBLISHED("1", "已发布"),
    ARCHIVED("2", "已归档"),
    DELETED("9", "已删除");

    private final String code;
    private final String desc;

    FormStatusEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static FormStatusEnum getByCode(String code) {
        for (FormStatusEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }
}
