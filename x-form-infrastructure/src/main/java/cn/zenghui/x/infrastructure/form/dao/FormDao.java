package cn.zenghui.x.infrastructure.form.dao;

import cn.zenghui.x.infrastructure.form.po.FormPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 表单 DAO
 */
@Mapper
public interface FormDao {

    /**
     * 插入表单
     */
    void insert(FormPO formPO);

    /**
     * 更新表单
     */
    void update(FormPO formPO);

    /**
     * 根据ID查询
     */
    FormPO selectById(@Param("formId") Long formId);

    /**
     * 查询列表
     */
    List<FormPO> selectList(FormPO query);

    /**
     * 逻辑删除
     */
    void deleteById(@Param("formId") Long formId);

    /**
     * 根据分享码查询
     */
    FormPO selectByShareCode(@Param("shareCode") String shareCode);
}
