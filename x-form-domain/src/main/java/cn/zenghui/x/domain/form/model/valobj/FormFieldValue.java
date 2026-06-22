package cn.zenghui.x.domain.form.model.valobj;

import java.io.Serializable;

/**
 * 表单字段值 — 值对象
 */
public class FormFieldValue implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 字段标识 */
    private String fieldKey;
    /** 字段名称 */
    private String fieldName;
    /** 字段值 */
    private String fieldValue;
    /** 字段类型 */
    private String fieldType;

    public FormFieldValue() {
    }

    public FormFieldValue(String fieldKey, String fieldName, String fieldValue, String fieldType) {
        this.fieldKey = fieldKey;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
        this.fieldType = fieldType;
    }

    public String getFieldKey() {
        return fieldKey;
    }

    public void setFieldKey(String fieldKey) {
        this.fieldKey = fieldKey;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldValue() {
        return fieldValue;
    }

    public void setFieldValue(String fieldValue) {
        this.fieldValue = fieldValue;
    }

    public String getFieldType() {
        return fieldType;
    }

    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }
}
