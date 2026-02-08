package com.example.erplite.modules.finance.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

import java.math.BigDecimal;
import java.util.List;

@Data
@TableName("fin_reimbursement")
public class Reimbursement {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String title;

    private BigDecimal totalAmount;

    private String attachmentUrls;

    /**
     * 0:Pending, 1:Approved, 2:Rejected, 3:Paid
     */
    private Integer status;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private List<ReimbursementItem> items;

    @TableField(exist = false)
    private String applicantName; // For display
}
