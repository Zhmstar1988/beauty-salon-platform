package com.beauty.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 订单 DO — @TableName MUST use ORIGINAL pinyin table name from legacy db.sql
 * Boot 3 + MyBatis-Plus 3.5.x: use com.baomidou.mybatisplus.annotation.TableName (NOT old annotations package)
 */
@Data
@TableName("orders")
public class OrdersDO implements Serializable {

    public static final String STATUS_PENDING   = "pending";
    public static final String STATUS_PAYED     = "payed";
    public static final String STATUS_COMPLETED = "completed";
    public static final String STATUS_REFUNDED  = "refunded";

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("orderid")
    private String orderid;

    @TableField("tablename")
    private String tablename;

    @TableField("userid")
    private Long userid;

    @TableField("goodid")
    private Long goodid;

    @TableField("goodname")
    private String goodname;

    @TableField("picture")
    private String picture;

    @TableField("buynumber")
    private Integer buynumber;

    @TableField("price")
    private Float price;

    @TableField("discountprice")
    private Float discountprice;

    @TableField("total")
    private Float total;

    @TableField("discounttotal")
    private Float discounttotal;

    @TableField("type")
    private Integer type;

    @TableField("status")
    private String status;

    @TableField("address")
    private String address;

    @TableField("tel")
    private String tel;

    @TableField("consignee")
    private String consignee;

    @TableField("addtime")
    private LocalDateTime addtime;
}