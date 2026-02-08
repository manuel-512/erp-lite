package com.example.erplite.modules.crm.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_follow_up")
public class FollowUp {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long customerId;

    private Long userId;

    private String content;

    private LocalDateTime contactTime;

    private LocalDateTime nextContactTime;

    /**
     * 0:Phone, 1:Visit, 2:Email, 3:WeChat
     */
    private Integer method;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
