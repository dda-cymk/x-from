package cn.zenghui.x.domain.form.model.entity;

import java.io.Serializable;

/**
 * 表单字段实体
 */
public class FormFieldEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 字段ID */
    private Long fieldId;
    /** 表单ID */
    private Long formId;
    /** 字段名称 */
    private String fieldName;
    /** 字段标识 */
    private String fieldKey;
    /** 字段类型 */
    private String fieldType;
    /** 是否必填 */
    private Boolean required;
    /** 默认值 */
    private String defaultValue;
    /** 排序号 */
    private Integer sort;
    /** 选项配置（JSON格式，适用于select/checkbox/radio） */
    private String optionsJson;
    /** 占位文本 */
    private String placeholder;

    public Long getFieldId() {
        return fieldId;
    }

    public void setFieldId(Long fieldId) {
        this.fieldId = fieldId;
    }

    public Long getFormId() {
        return formId;
    }

    public void setFormId(Long formId) {
        this.formId = formId;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldKey() {
        return fieldKey;
    }

    public void setFieldKey(String fieldKey) {
        this.fieldKey = fieldKey;
    }

    public String getFieldType() {
        return fieldType;
    }

    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }

    public Boolean getRequired() {
        return required;
    }

    public void setRequired(Boolean required) {
        this.required = required;
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public String getOptionsJson() {
        return optionsJson;
    }

    public void setOptionsJson(String optionsJson) {
        this.optionsJson = optionsJson;
    }

    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    @Override
    public String toString() {
        return "FormFieldEntity{" +
                "fieldId=" + fieldId +
                ", fieldName='" + fieldName + '\'' +
                ", fieldKey='" + fieldKey + '\'' +
                ", fieldType='" + fieldType + '\'' +
                ", required=" + required +
                ", sort=" + sort +
                '}';
    }
}
