package com.example.erplite.modules.system.converter;

import com.example.erplite.modules.system.dto.SysUserDTO;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.vo.SysUserVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-08T21:03:48+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Oracle Corporation)"
)
@Component
public class SysUserConverterImpl implements SysUserConverter {

    @Override
    public SysUserVO toVO(SysUser entity) {
        if ( entity == null ) {
            return null;
        }

        SysUserVO sysUserVO = new SysUserVO();

        sysUserVO.setId( entity.getId() );
        sysUserVO.setUsername( entity.getUsername() );
        sysUserVO.setRealName( entity.getRealName() );
        sysUserVO.setAvatar( entity.getAvatar() );
        sysUserVO.setStatus( entity.getStatus() );
        sysUserVO.setCreateTime( entity.getCreateTime() );
        sysUserVO.setUpdateTime( entity.getUpdateTime() );

        return sysUserVO;
    }

    @Override
    public List<SysUserVO> toVOList(List<SysUser> entities) {
        if ( entities == null ) {
            return null;
        }

        List<SysUserVO> list = new ArrayList<SysUserVO>( entities.size() );
        for ( SysUser sysUser : entities ) {
            list.add( toVO( sysUser ) );
        }

        return list;
    }

    @Override
    public SysUser toEntity(SysUserDTO dto) {
        if ( dto == null ) {
            return null;
        }

        SysUser sysUser = new SysUser();

        sysUser.setId( dto.getId() );
        sysUser.setUsername( dto.getUsername() );
        sysUser.setPassword( dto.getPassword() );
        sysUser.setRealName( dto.getRealName() );
        sysUser.setAvatar( dto.getAvatar() );
        sysUser.setStatus( dto.getStatus() );

        return sysUser;
    }

    @Override
    public void updateEntity(SysUserDTO dto, SysUser entity) {
        if ( dto == null ) {
            return;
        }

        entity.setUsername( dto.getUsername() );
        entity.setRealName( dto.getRealName() );
        entity.setAvatar( dto.getAvatar() );
        entity.setStatus( dto.getStatus() );
    }
}
