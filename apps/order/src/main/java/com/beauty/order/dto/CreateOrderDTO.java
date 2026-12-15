package com.beauty.order.dto;
import lombok.Data;
@Data
public class CreateOrderDTO {
    private String orderid;
    private String tablename;
    private Long userid;
    private Long goodid;
    private String goodname;
    private String picture;
    private Integer buynumber;
    private Float discountprice;
    private Integer type;
    private String address;
    private String tel;
    private String consignee;
}