package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Feedback;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FeedbackMapper {

    List<Feedback> findByUserId(Long uId);

    Feedback findById(Long id);

    int insert(Feedback feedback);

    int update(Feedback feedback);
}