package com.beauty.staff.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("qiantai")
public class QiantaiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("qiantaizhanghao") private String qiantaizhanghao;
    @TableField("mima") private String mima;
    @TableField("qiantaixingming") private String qiantaixingming;
    @TableField("xingbie") private String xingbie;
    @TableField("nianling") private Integer nianling;
    @TableField("shouji") private String shouji;
    @TableField("zhaopian") private String zhaopian;
    @TableField("jifen") private Float jifen;
    @TableField("money") private Float money;
    @TableField("addtime") private LocalDateTime addtime;
}