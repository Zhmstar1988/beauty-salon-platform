package com.beauty.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("yonghuyuyuexinxi")
public class YonghuyuyuexinxiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("xiangmumingcheng") private String xiangmumingcheng;
    @TableField("zhanghao") private String zhanghao;
    @TableField("xingming") private String xingming;
    @TableField("shouji") private String shouji;
    @TableField("zhaopian") private String zhaopian;
    @TableField("yuyueshijian") private LocalDateTime yuyueshijian;
    @TableField("yuyuexiangqing") private String yuyuexiangqing;
    @TableField("zhidingjishi") private String zhidingjishi;
    @TableField("sfsh") private String sfsh;
    @TableField("shhf") private String shhf;
    @TableField("userid") private Long userid;
    @TableField("addtime") private LocalDateTime addtime;
}