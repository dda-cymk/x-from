package cn.zenghui.x.infrastructure.form.repository;

import cn.zenghui.x.domain.form.model.entity.FormSubmissionEntity;
import cn.zenghui.x.domain.form.repository.IFormSubmissionRepository;
import cn.zenghui.x.infrastructure.form.dao.FormSubmissionDao;
import cn.zenghui.x.infrastructure.form.po.FormSubmissionPO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 表单提交仓储实现
 */
@Component
public class FormSubmissionRepositoryImpl implements IFormSubmissionRepository {

    private final FormSubmissionDao submissionDao;

    public FormSubmissionRepositoryImpl(FormSubmissionDao submissionDao) {
        this.submissionDao = submissionDao;
    }

    @Override
    public void save(FormSubmissionEntity submission) {
        FormSubmissionPO po = convertToPO(submission);
        submissionDao.insert(po);
        submission.setSubmissionId(po.getSubmissionId());
    }

    @Override
    public List<FormSubmissionEntity> queryByFormId(Long formId) {
        return submissionDao.selectByFormId(formId)
                .stream()
                .map(this::convertToEntity)
                .collect(Collectors.toList());
    }

    @Override
    public FormSubmissionEntity queryById(Long submissionId) {
        FormSubmissionPO po = submissionDao.selectById(submissionId);
        return po != null ? convertToEntity(po) : null;
    }

    private FormSubmissionPO convertToPO(FormSubmissionEntity entity) {
        FormSubmissionPO po = new FormSubmissionPO();
        po.setSubmissionId(entity.getSubmissionId());
        po.setFormId(entity.getFormId());
        po.setSubmitData(entity.getSubmitData());
        po.setSubmitBy(entity.getSubmitBy());
        po.setSubmitTime(entity.getSubmitTime());
        return po;
    }

    private FormSubmissionEntity convertToEntity(FormSubmissionPO po) {
        FormSubmissionEntity entity = new FormSubmissionEntity();
        entity.setSubmissionId(po.getSubmissionId());
        entity.setFormId(po.getFormId());
        entity.setSubmitData(po.getSubmitData());
        entity.setSubmitBy(po.getSubmitBy());
        entity.setSubmitTime(po.getSubmitTime());
        return entity;
    }
}