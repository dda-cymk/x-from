package cn.zenghui.x.domain.form.model.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * 表单提交数据实体
 */
public class FormSubmissionEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 提交ID */
    private Long submissionId;
    /** 表单ID */
    private Long formId;
    /** 提交数据 (JSON字符串) */
    private String submitData;
    /** 提交人 */
    private String submitBy;
    /** 提交时间 */
    private Date submitTime;

    public Long getSubmissionId() {
        return submissionId;
    }

    public void setSubmissionId(Long submissionId) {
        this.submissionId = submissionId;
    }

    public Long getFormId() {
        return formId;
    }

    public void setFormId(Long formId) {
        this.formId = formId;
    }

    public String getSubmitData() {
        return submitData;
    }

    public void setSubmitData(String submitData) {
        this.submitData = submitData;
    }

    public String getSubmitBy() {
        return submitBy;
    }

    public void setSubmitBy(String submitBy) {
        this.submitBy = submitBy;
    }

    public Date getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(Date submitTime) {
        this.submitTime = submitTime;
    }
}