package cn.zenghui.x.domain.form.service;

import cn.zenghui.x.domain.form.model.entity.FormEntity;
import cn.zenghui.x.domain.form.model.entity.FormSubmissionEntity;
import cn.zenghui.x.domain.form.repository.IFormRepository;
import cn.zenghui.x.domain.form.repository.IFormSubmissionRepository;
import cn.zenghui.x.types.enums.FormStatusEnum;

import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 表单提领域服务
 */
public class FormSubmitDomainService {

    private final IFormRepository formRepository;
    private final IFormSubmissionRepository submissionRepository;

    public FormSubmitDomainService(IFormRepository formRepository, IFormSubmissionRepository submissionRepository) {
        this.formRepository = formRepository;
        this.submissionRepository = submissionRepository;
    }

    /**
     * 提交表单数据
     */
    public void submitFormData(Long formId, String submitData, String submitBy) {
        // 验证表单存在且已发布
        var aggregate = formRepository.queryById(formId);
        if (aggregate == null || aggregate.getForm() == null) {
            throw new RuntimeException("表单不存在");
        }
        FormEntity form = aggregate.getForm();
        if (!FormStatusEnum.PUBLISHED.getCode().equals(form.getStatus())) {
            throw new RuntimeException("表单未发布，无法提交数据");
        }

        // 保存提交数据
        FormSubmissionEntity submission = new FormSubmissionEntity();
        submission.setFormId(formId);
        submission.setSubmitData(submitData);
        submission.setSubmitBy(submitBy);
        submission.setSubmitTime(new Date());
        submissionRepository.save(submission);
    }

    /**
     * 查询表单的提交记录
     */
    public List<FormSubmissionEntity> querySubmissions(Long formId) {
        return submissionRepository.queryByFormId(formId);
    }

    /**
     * 生成分享链接
     */
    public String generateShareUrl(Long formId) {
        var aggregate = formRepository.queryById(formId);
        if (aggregate == null || aggregate.getForm() == null) {
            throw new RuntimeException("表单不存在");
        }
        FormEntity form = aggregate.getForm();
        if (form.getShareUrl() != null) {
            return form.getShareUrl();
        }
        // 生成唯一分享码
        String shareCode = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        String shareUrl = "/form/fill/" + shareCode;
        form.setShareUrl(shareCode);
        form.setUpdateTime(new Date());
        formRepository.update(form);
        return shareUrl;
    }
}