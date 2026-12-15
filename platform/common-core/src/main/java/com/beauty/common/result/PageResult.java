package com.beauty.common.result;
import lombok.Data;
import java.io.Serializable;
import java.util.List;

@Data
public class PageResult<T> implements Serializable {
    private long total;
    private long page;
    private long size;
    private List<T> records;
    public PageResult() {}
    public PageResult(long total, long page, long size, List<T> records) {
        this.total = total; this.page = page; this.size = size; this.records = records;
    }
}