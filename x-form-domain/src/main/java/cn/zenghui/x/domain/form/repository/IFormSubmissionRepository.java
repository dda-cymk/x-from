package cn.zenghui.x.domain.form.repository;

import cn.zenghui.x.domain.form.model.entity.FormSubmissionEntity;

import java.util.List;

/**
 * 表单提交数据仓储接口
 */
public interface IFormSubmissionRepository {

    /**
     * 保存提交数据
     */
    void save(FormSubmissionEntity submission);

    /**
     * 根据表单ID查询提交记录
     */
    List<FormSubmissionEntity> queryByFormId(Long formId);

    /**
     * 查询单条提交记录
     */
    FormSubmissionEntity queryById(Long submissionId);
}