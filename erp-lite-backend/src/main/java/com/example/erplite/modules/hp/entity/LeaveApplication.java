package com.example.erplite.modules.hp.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hr_leave_application")
public class LeaveApplication {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    /**
     * 0:Sick, 1:Casual, 2:Annual, etc.
     */
    private Integer type;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private String reason;

    /**
     * 0:Pending, 1:Approved, 2:Rejected
     */
    private Integer status;

    private Long approverId;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
