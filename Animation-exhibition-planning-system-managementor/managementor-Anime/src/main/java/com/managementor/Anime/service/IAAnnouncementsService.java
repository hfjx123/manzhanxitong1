package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.AAnnouncements;

/**
 * 宣传信息Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAAnnouncementsService 
{
    /**
     * 查询宣传信息
     * 
     * @param announcementId 宣传信息主键
     * @return 宣传信息
     */
    public AAnnouncements selectAAnnouncementsByAnnouncementId(Long announcementId);

    /**
     * 查询宣传信息列表
     * 
     * @param aAnnouncements 宣传信息
     * @return 宣传信息集合
     */
    public List<AAnnouncements> selectAAnnouncementsList(AAnnouncements aAnnouncements);

    /**
     * 新增宣传信息
     * 
     * @param aAnnouncements 宣传信息
     * @return 结果
     */
    public int insertAAnnouncements(AAnnouncements aAnnouncements);

    /**
     * 修改宣传信息
     * 
     * @param aAnnouncements 宣传信息
     * @return 结果
     */
    public int updateAAnnouncements(AAnnouncements aAnnouncements);

    /**
     * 批量删除宣传信息
     * 
     * @param announcementIds 需要删除的宣传信息主键集合
     * @return 结果
     */
    public int deleteAAnnouncementsByAnnouncementIds(Long[] announcementIds);

    /**
     * 删除宣传信息信息
     * 
     * @param announcementId 宣传信息主键
     * @return 结果
     */
    public int deleteAAnnouncementsByAnnouncementId(Long announcementId);
}
