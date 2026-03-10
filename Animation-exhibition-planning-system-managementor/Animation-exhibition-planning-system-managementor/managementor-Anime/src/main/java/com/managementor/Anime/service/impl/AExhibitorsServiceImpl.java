package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.AExhibitorsMapper;
import com.managementor.Anime.domain.AExhibitors;
import com.managementor.Anime.service.IAExhibitorsService;

/**
 * 参展商信息Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class AExhibitorsServiceImpl implements IAExhibitorsService 
{
    @Autowired
    private AExhibitorsMapper aExhibitorsMapper;

    /**
     * 查询参展商信息
     * 
     * @param exhibitorId 参展商信息主键
     * @return 参展商信息
     */
    @Override
    public AExhibitors selectAExhibitorsByExhibitorId(Long exhibitorId)
    {
        return aExhibitorsMapper.selectAExhibitorsByExhibitorId(exhibitorId);
    }

    /**
     * 查询参展商信息列表
     * 
     * @param aExhibitors 参展商信息
     * @return 参展商信息
     */
    @Override
    public List<AExhibitors> selectAExhibitorsList(AExhibitors aExhibitors)
    {
        return aExhibitorsMapper.selectAExhibitorsList(aExhibitors);
    }

    /**
     * 新增参展商信息
     * 
     * @param aExhibitors 参展商信息
     * @return 结果
     */
    @Override
    public int insertAExhibitors(AExhibitors aExhibitors)
    {
        aExhibitors.setCreateTime(DateUtils.getNowDate());
        return aExhibitorsMapper.insertAExhibitors(aExhibitors);
    }

    /**
     * 修改参展商信息
     * 
     * @param aExhibitors 参展商信息
     * @return 结果
     */
    @Override
    public int updateAExhibitors(AExhibitors aExhibitors)
    {
        aExhibitors.setUpdateTime(DateUtils.getNowDate());
        return aExhibitorsMapper.updateAExhibitors(aExhibitors);
    }

    /**
     * 批量删除参展商信息
     * 
     * @param exhibitorIds 需要删除的参展商信息主键
     * @return 结果
     */
    @Override
    public int deleteAExhibitorsByExhibitorIds(Long[] exhibitorIds)
    {
        return aExhibitorsMapper.deleteAExhibitorsByExhibitorIds(exhibitorIds);
    }

    /**
     * 删除参展商信息信息
     * 
     * @param exhibitorId 参展商信息主键
     * @return 结果
     */
    @Override
    public int deleteAExhibitorsByExhibitorId(Long exhibitorId)
    {
        return aExhibitorsMapper.deleteAExhibitorsByExhibitorId(exhibitorId);
    }
}
