package cn.zenghui.x.app.form.service;

import cn.zenghui.x.domain.form.model.aggregate.FormAggregate;
import cn.zenghui.x.domain.form.model.entity.FormSubmissionEntity;
import cn.zenghui.x.domain.form.repository.IFormSubmissionRepository;
import cn.zenghui.x.domain.form.service.FormSubmitDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 表单提应用服务
 */
@Service
public class FormSubmitAppService {

    private final FormSubmitDomainService submitDomainService;
    private final IFormSubmissionRepository submissionRepository;

    public FormSubmitAppService(FormSubmitDomainService submitDomainService,
                                 IFormSubmissionRepository submissionRepository) {
        this.submitDomainService = submitDomainService;
        this.submissionRepository = submissionRepository;
    }

    /**
     * 提交表单数据
     */
    @Transactional(rollbackFor = Exception.class)
    public void submitForm(Long formId, String submitData, String submitBy) {
        submitDomainService.submitFormData(formId, submitData, submitBy);
    }

    /**
     * 查询表单提交记录
     */
    public List<FormSubmissionEntity> querySubmissions(Long formId) {
        return submitDomainService.querySubmissions(formId);
    }

    /**
     * 生成分享链接
     */
    public String generateShareUrl(Long formId) {
        return submitDomainService.generateShareUrl(formId);
    }

    /**
     * 根据分享码查询表单
     */
    public FormAggregate queryFormByShareCode(String shareCode) {
        // 使用 IFormRepository 按 share_url 查询
        // 这里简化处理，在 controller 层实现
        return null;
    }
}