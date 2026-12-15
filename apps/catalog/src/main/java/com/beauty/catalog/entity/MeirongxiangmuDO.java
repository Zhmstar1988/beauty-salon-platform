package com.beauty.catalog.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("meirongxiangmu")
public class MeirongxiangmuDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("xiangmumingcheng") private String xiangmumingcheng;
    @TableField("xiangmutupian") private String xiangmutupian;
    @TableField("meirongbuwei") private String meirongbuwei;
    @TableField("shiyongnianling") private String shiyongnianling;
    @TableField("xiangmujiage") private Integer xiangmujiage;
    @TableField("xiangqing") private String xiangqing;
    @TableField("kaishishijian") private LocalDate kaishishijian;
    @TableField("jishigonghao") private String jishigonghao;
    @TableField("jishixingming") private String jishixingming;
    @TableField("lianxidianhua") private String lianxidianhua;
    @TableField("addtime") private LocalDateTime addtime;
}