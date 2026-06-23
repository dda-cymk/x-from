package cn.zenghui.x.infrastructure.form.repository;

import cn.zenghui.x.domain.form.model.aggregate.FormAggregate;
import cn.zenghui.x.domain.form.model.entity.FormEntity;
import cn.zenghui.x.domain.form.model.entity.FormFieldEntity;
import cn.zenghui.x.domain.form.repository.IFormRepository;
import cn.zenghui.x.infrastructure.form.dao.FormDao;
import cn.zenghui.x.infrastructure.form.dao.FormFieldDao;
import cn.zenghui.x.infrastructure.form.po.FormFieldPO;
import cn.zenghui.x.infrastructure.form.po.FormPO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 表单仓储实现
 */
@Component
public class FormRepositoryImpl implements IFormRepository {

    private final FormDao formDao;
    private final FormFieldDao formFieldDao;

    public FormRepositoryImpl(FormDao formDao, FormFieldDao formFieldDao) {
        this.formDao = formDao;
        this.formFieldDao = formFieldDao;
    }

    @Override
    public void save(FormAggregate formAggregate) {
        // 保存表单
        FormPO formPO = convertFormEntityToPO(formAggregate.getForm());
        formDao.insert(formPO);
        // 回写ID
        formAggregate.getForm().setFormId(formPO.getFormId());

        // 保存字段
        List<FormFieldEntity> fields = formAggregate.getFields();
        if (fields != null && !fields.isEmpty()) {
            List<FormFieldPO> fieldPOList = fields.stream()
                    .map(this::convertFieldEntityToPO)
                    .collect(Collectors.toList());
            formFieldDao.insertBatch(fieldPOList);
        }
    }

    @Override
    public void update(FormEntity formEntity) {
        FormPO formPO = convertFormEntityToPO(formEntity);
        formDao.update(formPO);
    }

    @Override
    public FormAggregate queryById(Long formId) {
        FormPO formPO = formDao.selectById(formId);
        if (formPO == null) {
            return null;
        }
        List<FormFieldPO> fieldPOList = formFieldDao.selectByFormId(formId);

        FormEntity formEntity = convertPOToFormEntity(formPO);
        List<FormFieldEntity> fieldEntities = fieldPOList.stream()
                .map(this::convertPOToFieldEntity)
                .collect(Collectors.toList());

        return new FormAggregate(formEntity, fieldEntities);
    }

    @Override
    public List<FormEntity> queryList(FormEntity query) {
        FormPO queryPO = convertFormEntityToPO(query);
        List<FormPO> formPOList = formDao.selectList(queryPO);
        if (formPOList == null || formPOList.isEmpty()) {
            return Collections.emptyList();
        }
        return formPOList.stream()
                .map(this::convertPOToFormEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long formId) {
        formDao.deleteById(formId);
    }

    @Override
    public FormAggregate queryByShareCode(String shareCode) {
        FormPO formPO = formDao.selectByShareCode(shareCode);
        if (formPO == null) {
            return null;
        }
        List<FormFieldPO> fieldPOList = formFieldDao.selectByFormId(formPO.getFormId());
        FormEntity formEntity = convertPOToFormEntity(formPO);
        List<FormFieldEntity> fieldEntities = fieldPOList.stream()
                .map(this::convertPOToFieldEntity)
                .collect(Collectors.toList());
        return new FormAggregate(formEntity, fieldEntities);
    }

    // ========== 转换方法 ==========

    private FormPO convertFormEntityToPO(FormEntity entity) {
        if (entity == null) {
            return null;
        }
        FormPO po = new FormPO();
        po.setFormId(entity.getFormId());
        po.setFormName(entity.getFormName());
        po.setFormDesc(entity.getFormDesc());
        po.setStatus(entity.getStatus());
        po.setVersion(entity.getVersion());
        po.setShareUrl(entity.getShareUrl());
        po.setCreateBy(entity.getCreateBy());
        po.setCreateTime(entity.getCreateTime());
        po.setUpdateBy(entity.getUpdateBy());
        po.setUpdateTime(entity.getUpdateTime());
        return po;
    }

    private FormEntity convertPOToFormEntity(FormPO po) {
        if (po == null) {
            return null;
        }
        FormEntity entity = new FormEntity();
        entity.setFormId(po.getFormId());
        entity.setFormName(po.getFormName());
        entity.setFormDesc(po.getFormDesc());
        entity.setStatus(po.getStatus());
        entity.setVersion(po.getVersion());
        entity.setShareUrl(po.getShareUrl());
        entity.setCreateBy(po.getCreateBy());
        entity.setCreateTime(po.getCreateTime());
        entity.setUpdateBy(po.getUpdateBy());
        entity.setUpdateTime(po.getUpdateTime());
        return entity;
    }

    private FormFieldPO convertFieldEntityToPO(FormFieldEntity entity) {
        if (entity == null) {
            return null;
        }
        FormFieldPO po = new FormFieldPO();
        po.setFieldId(entity.getFieldId());
        po.setFormId(entity.getFormId());
        po.setFieldName(entity.getFieldName());
        po.setFieldKey(entity.getFieldKey());
        po.setFieldType(entity.getFieldType());
        po.setRequired(entity.getRequired());
        po.setDefaultValue(entity.getDefaultValue());
        po.setSort(entity.getSort());
        po.setOptionsJson(entity.getOptionsJson());
        po.setPlaceholder(entity.getPlaceholder());
        return po;
    }

    private FormFieldEntity convertPOToFieldEntity(FormFieldPO po) {
        if (po == null) {
            return null;
        }
        FormFieldEntity entity = new FormFieldEntity();
        entity.setFieldId(po.getFieldId());
        entity.setFormId(po.getFormId());
        entity.setFieldName(po.getFieldName());
        entity.setFieldKey(po.getFieldKey());
        entity.setFieldType(po.getFieldType());
        entity.setRequired(po.getRequired());
        entity.setDefaultValue(po.getDefaultValue());
        entity.setSort(po.getSort());
        entity.setOptionsJson(po.getOptionsJson());
        entity.setPlaceholder(po.getPlaceholder());
        return entity;
    }
}
