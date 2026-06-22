package cn.zenghui.x.infrastructure.form.dao;

import cn.zenghui.x.infrastructure.form.po.FormFieldPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 表单字段 DAO
 */
@Mapper
public interface FormFieldDao {

    /**
     * 批量插入字段
     */
    void insertBatch(@Param("list") List<FormFieldPO> list);

    /**
     * 根据表单ID查询字段列表
     */
    List<FormFieldPO> selectByFormId(@Param("formId") Long formId);

    /**
     * 根据表单ID删除字段
     */
    void deleteByFormId(@Param("formId") Long formId);
}
