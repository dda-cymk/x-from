package cn.zenghui.x.infrastructure.form.dao;

import cn.zenghui.x.infrastructure.form.po.FormSubmissionPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 表单提交 DAO
 */
@Mapper
public interface FormSubmissionDao {

    void insert(FormSubmissionPO po);

    List<FormSubmissionPO> selectByFormId(@Param("formId") Long formId);

    FormSubmissionPO selectById(@Param("submissionId") Long submissionId);
}