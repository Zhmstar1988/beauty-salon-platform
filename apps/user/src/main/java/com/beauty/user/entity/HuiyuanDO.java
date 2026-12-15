package com.beauty.user.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("huiyuan")
public class HuiyuanDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("huiyuanzhanghao") private String huiyuanzhanghao;
    @TableField("mima") private String mima;
    @TableField("huiyuanxingming") private String huiyuanxingming;
    @TableField("xingbie") private String xingbie;
    @TableField("nianling") private Integer nianling;
    @TableField("shouji") private String shouji;
    @TableField("shenfenzheng") private String shenfenzheng;
    @TableField("touxiang") private String touxiang;
    @TableField("jifen") private Float jifen;
    @TableField("money") private Float money;
    @TableField("addtime") private LocalDateTime addtime;
}