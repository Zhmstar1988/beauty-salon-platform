package com.beauty.inventory.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/** @TableName MUST use original pinyin table name from legacy db.sql */
@Data
@TableName("kucunxinxi")
public class KucunxinxiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("meirongpinming") private String meirongpinming;
    @TableField("tongjishijian") private LocalDateTime tongjishijian;
    @TableField("kucunyuliang") private Integer kucunyuliang;
    @TableField("leixing") private String leixing;
    @TableField("zhaopian") private String zhaopian;
    @TableField("addtime") private LocalDateTime addtime;
}