package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Merchandise;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MerchandiseMapper {
    List<Merchandise> selectAvailableMerchandise();
}