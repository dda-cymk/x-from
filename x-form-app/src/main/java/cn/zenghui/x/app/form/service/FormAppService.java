package cn.zenghui.x.app.form.service;

import cn.zenghui.x.domain.form.model.aggregate.FormAggregate;
import cn.zenghui.x.domain.form.model.entity.FormEntity;
import cn.zenghui.x.domain.form.repository.IFormRepository;
import cn.zenghui.x.domain.form.service.FormDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 表单应用服务
 */
@Service
public class FormAppService {

    private final FormDomainService formDomainService;
    private final IFormRepository formRepository;

    public FormAppService(FormDomainService formDomainService, IFormRepository formRepository) {
        this.formDomainService = formDomainService;
        this.formRepository = formRepository;
    }

    /**
     * 创建表单
     */
    @Transactional(rollbackFor = Exception.class)
    public Long createForm(FormAggregate formAggregate) {
        formDomainService.createForm(formAggregate);
        return formAggregate.getForm().getFormId();
    }

    /**
     * 更新表单
     */
    @Transactional(rollbackFor = Exception.class)
    public void updateForm(FormEntity formEntity) {
        formEntity.setUpdateTime(new Date());
        formRepository.update(formEntity);
    }

    /**
     * 发布表单
     */
    @Transactional(rollbackFor = Exception.class)
    public void publishForm(Long formId) {
        formDomainService.publishForm(formId);
    }

    /**
     * 归档表单
     */
    @Transactional(rollbackFor = Exception.class)
    public void archiveForm(Long formId) {
        formDomainService.archiveForm(formId);
    }

    /**
     * 查询表单详情
     */
    public FormAggregate queryFormDetail(Long formId) {
        return formRepository.queryById(formId);
    }

    /**
     * 查询表单列表
     */
    public List<FormEntity> queryFormList(FormEntity query) {
        return formRepository.queryList(query);
    }

    /**
     * 按分享码查询
     */
    public FormAggregate queryFormByShareCode(String shareCode) {
        return formRepository.queryByShareCode(shareCode);
    }

    /**
     * 删除表单
     */
    @Transactional(rollbackFor = Exception.class)
    public void deleteForm(Long formId) {
        formRepository.deleteById(formId);
    }
}