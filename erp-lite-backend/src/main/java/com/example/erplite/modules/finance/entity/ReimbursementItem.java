package com.example.erplite.modules.finance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@TableName("fin_reimbursement_item")
public class ReimbursementItem {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long reimbursementId;

    /**
     * 0:Travel, 1:Meal, 2:Accommodation, 3:Other
     */
    private Integer type;

    private BigDecimal amount;

    private String description;

    private LocalDate invoiceDate;
}
