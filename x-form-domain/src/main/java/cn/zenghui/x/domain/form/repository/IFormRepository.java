package cn.zenghui.x.domain.form.repository;

import cn.zenghui.x.domain.form.model.aggregate.FormAggregate;
import cn.zenghui.x.domain.form.model.entity.FormEntity;

import java.util.List;

/**
 * 表单仓储接口
 */
public interface IFormRepository {

    /**
     * 保存表单（含字段）
     */
    void save(FormAggregate formAggregate);

    /**
     * 更新表单
     */
    void update(FormEntity formEntity);

    /**
     * 根据ID查询表单聚合
     */
    FormAggregate queryById(Long formId);

    /**
     * 查询表单列表
     */
    List<FormEntity> queryList(FormEntity query);

    /**
     * 删除表单（逻辑删除）
     */
    void deleteById(Long formId);

    /**
     * 根据分享码查询表单聚合
     */
    FormAggregate queryByShareCode(String shareCode);
}
