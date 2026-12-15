package com.beauty.user.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("meirongbuwei")
public class MeirongbuweiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("meirongbuwei") private String meirongbuwei;
    @TableField("addtime") private LocalDateTime addtime;
}