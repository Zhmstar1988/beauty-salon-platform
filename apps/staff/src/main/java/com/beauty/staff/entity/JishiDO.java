package com.beauty.staff.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("jishi")
public class JishiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("jishigonghao") private String jishigonghao;
    @TableField("mima") private String mima;
    @TableField("jishixingming") private String jishixingming;
    @TableField("xingbie") private String xingbie;
    @TableField("nianling") private Integer nianling;
    @TableField("lianxidianhua") private String lianxidianhua;
    @TableField("shenfenzheng") private String shenfenzheng;
    @TableField("zhaopian") private String zhaopian;
    @TableField("jifen") private Float jifen;
    @TableField("money") private Float money;
    @TableField("addtime") private LocalDateTime addtime;
}