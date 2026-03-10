package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.AAnnouncementsMapper;
import com.managementor.Anime.domain.AAnnouncements;
import com.managementor.Anime.service.IAAnnouncementsService;

/**
 * 宣传信息Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class AAnnouncementsServiceImpl implements IAAnnouncementsService 
{
    @Autowired
    private AAnnouncementsMapper aAnnouncementsMapper;

    /**
     * 查询宣传信息
     * 
     * @param announcementId 宣传信息主键
     * @return 宣传信息
     */
    @Override
    public AAnnouncements selectAAnnouncementsByAnnouncementId(Long announcementId)
    {
        return aAnnouncementsMapper.selectAAnnouncementsByAnnouncementId(announcementId);
    }

    /**
     * 查询宣传信息列表
     * 
     * @param aAnnouncements 宣传信息
     * @return 宣传信息
     */
    @Override
    public List<AAnnouncements> selectAAnnouncementsList(AAnnouncements aAnnouncements)
    {
        return aAnnouncementsMapper.selectAAnnouncementsList(aAnnouncements);
    }

    /**
     * 新增宣传信息
     * 
     * @param aAnnouncements 宣传信息
     * @return 结果
     */
    @Override
    public int insertAAnnouncements(AAnnouncements aAnnouncements)
    {
        aAnnouncements.setCreateTime(DateUtils.getNowDate());
        return aAnnouncementsMapper.insertAAnnouncements(aAnnouncements);
    }

    /**
     * 修改宣传信息
     * 
     * @param aAnnouncements 宣传信息
     * @return 结果
     */
    @Override
    public int updateAAnnouncements(AAnnouncements aAnnouncements)
    {
        aAnnouncements.setUpdateTime(DateUtils.getNowDate());
        return aAnnouncementsMapper.updateAAnnouncements(aAnnouncements);
    }

    /**
     * 批量删除宣传信息
     * 
     * @param announcementIds 需要删除的宣传信息主键
     * @return 结果
     */
    @Override
    public int deleteAAnnouncementsByAnnouncementIds(Long[] announcementIds)
    {
        return aAnnouncementsMapper.deleteAAnnouncementsByAnnouncementIds(announcementIds);
    }

    /**
     * 删除宣传信息信息
     * 
     * @param announcementId 宣传信息主键
     * @return 结果
     */
    @Override
    public int deleteAAnnouncementsByAnnouncementId(Long announcementId)
    {
        return aAnnouncementsMapper.deleteAAnnouncementsByAnnouncementId(announcementId);
    }
}
