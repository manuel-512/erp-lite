package com.example.erplite.modules.crm.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("crm_customer")
public class Customer {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    /**
     * 0:Potential, 1:Normal, 2:VIP, 3:Key Account
     */
    private Integer level;

    private String contactPerson;

    private String phone;

    private String email;

    private String address;

    /**
     * Sales Rep ID. If null, it's in Public Sea.
     */
    private Long ownerId;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
