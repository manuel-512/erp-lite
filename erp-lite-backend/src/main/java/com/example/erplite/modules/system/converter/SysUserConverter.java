package com.example.erplite.modules.system.converter;

import com.example.erplite.modules.system.dto.SysUserDTO;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.vo.SysUserVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface SysUserConverter {

    SysUserVO toVO(SysUser entity);

    List<SysUserVO> toVOList(List<SysUser> entities);

    SysUser toEntity(SysUserDTO dto);

    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    void updateEntity(SysUserDTO dto, @org.mapstruct.MappingTarget SysUser entity);
}
