package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Exhibitor;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ExhibitorMapper {

    List<Exhibitor> findByUId(String uId);

    Exhibitor findById(Long exhibitorId);

    int insert(Exhibitor exhibitor);

    int update(Exhibitor exhibitor);
}