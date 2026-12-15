package com.beauty.catalog.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("meirongyongpin")
public class MeirongyongpinDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("meirongpinming") private String meirongpinming;
    @TableField("tupian") private String tupian;
    @TableField("leixing") private String leixing;
    @TableField("kucun") private Integer kucun;
    @TableField("shiyongfangfa") private String shiyongfangfa;
    @TableField("shiyongnianling") private String shiyongnianling;
    @TableField("meirongbuwei") private String meirongbuwei;
    @TableField("meironggongxiao") private String meironggongxiao;
    @TableField("jifen") private Integer jifen;
    @TableField("price") private Float price;
    @TableField("addtime") private LocalDateTime addtime;
}