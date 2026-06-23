package cn.zenghui.x.trigger.http;

import cn.zenghui.x.app.form.service.FormAppService;
import cn.zenghui.x.app.form.service.FormSubmitAppService;
import cn.zenghui.x.domain.form.model.aggregate.FormAggregate;
import cn.zenghui.x.domain.form.model.entity.FormEntity;
import cn.zenghui.x.domain.form.model.entity.FormFieldEntity;
import cn.zenghui.x.domain.form.model.entity.FormSubmissionEntity;
import cn.zenghui.x.types.common.Result;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 表单 HTTP 控制器 — 管理端 + 用户端 API
 */
@RestController
@RequestMapping("/api/form")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class FormController {

    private final FormAppService formAppService;
    private final FormSubmitAppService formSubmitAppService;

    public FormController(FormAppService formAppService, FormSubmitAppService formSubmitAppService) {
        this.formAppService = formAppService;
        this.formSubmitAppService = formSubmitAppService;
    }

    // ==================== 管理端 API ====================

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

    /**
     * 生成分享链接
     */
    @PostMapping("/share/{formId}")
    public Result<Map<String, String>> shareForm(@PathVariable Long formId) {
        String shareCode = formSubmitAppService.generateShareUrl(formId);
        Map<String, String> result = new HashMap<>();
        result.put("shareCode", shareCode);
        result.put("shareUrl", "/form/fill/" + shareCode);
        result.put("fullUrl", "http://120.48.85.15/form/fill/" + shareCode);
        return Result.success(result);
    }

    /**
     * 查询表单的提交数据列表（管理端）
     */
    @GetMapping("/submissions/{formId}")
    public Result<List<FormSubmissionEntity>> querySubmissions(@PathVariable Long formId) {
        List<FormSubmissionEntity> list = formSubmitAppService.querySubmissions(formId);
        return Result.success(list);
    }

    // ==================== 用户端 API ====================

    /**
     * 根据分享码获取表单（用户端打开链接时调用）
     */
    @GetMapping("/share/{shareCode}")
    public Result<FormAggregate> getFormByShareCode(@PathVariable String shareCode) {
        FormAggregate aggregate = formAppService.queryFormByShareCode(shareCode);
        if (aggregate == null) {
            return Result.failure("分享链接不存在或表单未发布");
        }
        return Result.success(aggregate);
    }

    /**
     * 用户提交表单数据
     */
    @PostMapping("/submit")
    public Result<Void> submitForm(@RequestBody Map<String, Object> params) {
        Long formId = Long.valueOf(params.get("formId").toString());
        String submitData = params.get("submitData").toString();
        String submitBy = params.getOrDefault("submitBy", "").toString();
        formSubmitAppService.submitForm(formId, submitData, submitBy);
        return Result.success();
    }
}