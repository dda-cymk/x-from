package cn.zenghui.x.types.enums;

/**
 * 表单字段类型枚举
 */
public enum FieldTypeEnum {

    TEXT("text", "文本"),
    NUMBER("number", "数字"),
    DATE("date", "日期"),
    SELECT("select", "下拉选择"),
    CHECKBOX("checkbox", "多选"),
    RADIO("radio", "单选"),
    TEXTAREA("textarea", "多行文本"),
    FILE("file", "文件上传");

    private final String code;
    private final String desc;

    FieldTypeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static FieldTypeEnum getByCode(String code) {
        for (FieldTypeEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }
}
