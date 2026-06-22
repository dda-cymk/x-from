package cn.zenghui.x.types.common;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/**
 * 分页返回结果
 */
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer page;
    private Integer pageSize;
    private Long total;
    private List<T> records;

    public PageResult() {
    }

    public PageResult(Integer page, Integer pageSize, Long total, List<T> records) {
        this.page = page;
        this.pageSize = pageSize;
        this.total = total;
        this.records = records;
    }

    public static <T> PageResult<T> empty() {
        return new PageResult<>(1, 10, 0L, Collections.emptyList());
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public List<T> getRecords() {
        return records;
    }

    public void setRecords(List<T> records) {
        this.records = records;
    }
}
