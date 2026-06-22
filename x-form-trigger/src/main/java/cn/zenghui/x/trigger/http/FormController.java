package cn.zenghui.x.trigger.http;

import cn.zenghui.x.app.form.service.FormAppService;
import cn.zenghui.x.domain.form.model.aggregate.FormAggregate;
import cn.zenghui.x.domain.form.model.entity.FormEntity;
import cn.zenghui.x.types.common.Result;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 表单 HTTP 控制器
 */
@RestController
@RequestMapping("/api/form")
public class FormController {

    private final FormAppService formAppService;

    public FormController(FormAppService formAppService) {
        this.formAppService = formAppService;
    }

    /**
     * 创建表单
     */
    @PostMapping("/create")
    public Result<Long> createForm(@RequestBody FormAggregate formAggregate) {
        Long formId = formAppService.createForm(formAggregate);
        return Result.success(formId);
    }

    /**
     * 更新表单
     */
    @PutMapping("/update")
    public Result<Void> updateForm(@RequestBody FormEntity formEntity) {
        formAppService.updateForm(formEntity);
        return Result.success();
    }

    /**
     * 发布表单
     */
    @PostMapping("/publish/{formId}")
    public Result<Void> publishForm(@PathVariable Long formId) {
        formAppService.publishForm(formId);
        return Result.success();
    }

    /**
     * 归档表单
     */
    @PostMapping("/archive/{formId}")
    public Result<Void> archiveForm(@PathVariable Long formId) {
        formAppService.archiveForm(formId);
        return Result.success();
    }

    /**
     * 查询表单详情
     */
    @GetMapping("/detail/{formId}")
    public Result<FormAggregate> queryDetail(@PathVariable Long formId) {
        FormAggregate aggregate = formAppService.queryFormDetail(formId);
        return Result.success(aggregate);
    }

    /**
     * 查询表单列表
     */
    @PostMapping("/list")
    public Result<List<FormEntity>> queryList(@RequestBody FormEntity query) {
        List<FormEntity> list = formAppService.queryFormList(query);
        return Result.success(list);
    }

    /**
     * 删除表单
     */
    @DeleteMapping("/delete/{formId}")
    public Result<Void> deleteForm(@PathVariable Long formId) {
        formAppService.deleteForm(formId);
        return Result.success();
    }
}
