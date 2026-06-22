package cn.zenghui.x.domain.form.service;

import cn.zenghui.x.domain.form.model.aggregate.FormAggregate;
import cn.zenghui.x.domain.form.model.entity.FormEntity;
import cn.zenghui.x.domain.form.model.entity.FormFieldEntity;
import cn.zenghui.x.domain.form.repository.IFormRepository;
import cn.zenghui.x.types.enums.FormStatusEnum;

import java.util.Date;
import java.util.List;

/**
 * 表单领域服务
 */
public class FormDomainService {

    private final IFormRepository formRepository;

    public FormDomainService(IFormRepository formRepository) {
        this.formRepository = formRepository;
    }

    /**
     * 创建表单
     */
    public void createForm(FormAggregate formAggregate) {
        FormEntity form = formAggregate.getForm();
        // 初始化状态为草稿
        form.setStatus(FormStatusEnum.DRAFT.getCode());
        form.setVersion(1);
        form.setCreateTime(new Date());
        form.setUpdateTime(new Date());

        List<FormFieldEntity> fields = formAggregate.getFields();
        if (fields != null && !fields.isEmpty()) {
            for (int i = 0; i < fields.size(); i++) {
                FormFieldEntity field = fields.get(i);
                field.setFormId(form.getFormId());
                field.setSort(i + 1);
            }
        }

        formRepository.save(formAggregate);
    }

    /**
     * 发布表单
     */
    public void publishForm(Long formId) {
        FormAggregate aggregate = formRepository.queryById(formId);
        if (aggregate == null || aggregate.getForm() == null) {
            throw new RuntimeException("表单不存在");
        }
        FormEntity form = aggregate.getForm();
        form.setStatus(FormStatusEnum.PUBLISHED.getCode());
        form.setUpdateTime(new Date());
        formRepository.update(form);
    }

    /**
     * 归档表单
     */
    public void archiveForm(Long formId) {
        FormEntity form = formRepository.queryById(formId).getForm();
        if (form == null) {
            throw new RuntimeException("表单不存在");
        }
        form.setStatus(FormStatusEnum.ARCHIVED.getCode());
        form.setUpdateTime(new Date());
        formRepository.update(form);
    }
}
