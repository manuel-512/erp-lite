package com.example.erplite.modules.system.vo;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class SysUserVO implements Serializable {

    private Long id;

    private String username;

    private String realName;

    private String avatar;

    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
