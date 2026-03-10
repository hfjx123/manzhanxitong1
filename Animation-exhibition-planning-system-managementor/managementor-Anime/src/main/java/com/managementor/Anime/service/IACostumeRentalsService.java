package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.ACostumeRentals;

/**
 * 租赁记录Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IACostumeRentalsService 
{
    /**
     * 查询租赁记录
     * 
     * @param rentalId 租赁记录主键
     * @return 租赁记录
     */
    public ACostumeRentals selectACostumeRentalsByRentalId(Long rentalId);

    /**
     * 查询租赁记录列表
     * 
     * @param aCostumeRentals 租赁记录
     * @return 租赁记录集合
     */
    public List<ACostumeRentals> selectACostumeRentalsList(ACostumeRentals aCostumeRentals);

    /**
     * 新增租赁记录
     * 
     * @param aCostumeRentals 租赁记录
     * @return 结果
     */
    public int insertACostumeRentals(ACostumeRentals aCostumeRentals);

    /**
     * 修改租赁记录
     * 
     * @param aCostumeRentals 租赁记录
     * @return 结果
     */
    public int updateACostumeRentals(ACostumeRentals aCostumeRentals);

    /**
     * 批量删除租赁记录
     * 
     * @param rentalIds 需要删除的租赁记录主键集合
     * @return 结果
     */
    public int deleteACostumeRentalsByRentalIds(Long[] rentalIds);

    /**
     * 删除租赁记录信息
     * 
     * @param rentalId 租赁记录主键
     * @return 结果
     */
    public int deleteACostumeRentalsByRentalId(Long rentalId);
}
