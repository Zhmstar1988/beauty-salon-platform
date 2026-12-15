package com.beauty.user.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("putongyonghu")
public class PutongyonghuDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("zhanghao") private String zhanghao;
    @TableField("mima") private String mima;
    @TableField("xingming") private String xingming;
    @TableField("xingbie") private String xingbie;
    @TableField("nianling") private Integer nianling;
    @TableField("shouji") private String shouji;
    @TableField("shenfenzheng") private String shenfenzheng;
    @TableField("zhaopian") private String zhaopian;
    @TableField("jifen") private Float jifen;
    @TableField("money") private Float money;
    @TableField("addtime") private LocalDateTime addtime;
}