package cn.zenghui.x.domain.form.model.aggregate;

import cn.zenghui.x.domain.form.model.entity.FormEntity;
import cn.zenghui.x.domain.form.model.entity.FormFieldEntity;

import java.io.Serializable;
import java.util.List;

/**
 * 表单聚合根
 */
public class FormAggregate implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 表单信息 */
    private FormEntity form;
    /** 表单字段列表 */
    private List<FormFieldEntity> fields;

    public FormAggregate() {
    }

    public FormAggregate(FormEntity form, List<FormFieldEntity> fields) {
        this.form = form;
        this.fields = fields;
    }

    public FormEntity getForm() {
        return form;
    }

    public void setForm(FormEntity form) {
        this.form = form;
    }

    public List<FormFieldEntity> getFields() {
        return fields;
    }

    public void setFields(List<FormFieldEntity> fields) {
        this.fields = fields;
    }
}
