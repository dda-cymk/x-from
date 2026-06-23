package cn.zenghui.x.domain.form.model.valobj;

import java.io.Serializable;
import java.util.List;

/**
 * 表单字段定义值对象 — 用于前端渲染
 */
public class FormFieldDefine implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long fieldId;
    private String fieldName;
    private String fieldKey;
    private String fieldType;
    private Boolean required;
    private String defaultValue;
    private Integer sort;
    private List<FieldOption> options;
    private String placeholder;

    public Long getFieldId() {
        return fieldId;
    }

    public void setFieldId(Long fieldId) {
        this.fieldId = fieldId;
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

    public List<FieldOption> getOptions() {
        return options;
    }

    public void setOptions(List<FieldOption> options) {
        this.options = options;
    }

    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    /**
     * 字段选项内部类
     */
    public static class FieldOption implements Serializable {
        private static final long serialVersionUID = 1L;
        private String label;
        private String value;

        public FieldOption() {}

        public FieldOption(String label, String value) {
            this.label = label;
            this.value = value;
        }

        public String getLabel() { return label; }
        public void setLabel(String label) { this.label = label; }
        public String getValue() { return value; }
        public void setValue(String value) { this.value = value; }
    }
}