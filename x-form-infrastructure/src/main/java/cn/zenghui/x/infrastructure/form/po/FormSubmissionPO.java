package cn.zenghui.x.infrastructure.form.po;

import java.util.Date;

/**
 * 表单提交数据持久化对象
 */
public class FormSubmissionPO {

    private Long submissionId;
    private Long formId;
    private String submitData;
    private String submitBy;
    private Date submitTime;

    public Long getSubmissionId() { return submissionId; }
    public void setSubmissionId(Long submissionId) { this.submissionId = submissionId; }

    public Long getFormId() { return formId; }
    public void setFormId(Long formId) { this.formId = formId; }

    public String getSubmitData() { return submitData; }
    public void setSubmitData(String submitData) { this.submitData = submitData; }

    public String getSubmitBy() { return submitBy; }
    public void setSubmitBy(String submitBy) { this.submitBy = submitBy; }

    public Date getSubmitTime() { return submitTime; }
    public void setSubmitTime(Date submitTime) { this.submitTime = submitTime; }
}