package com.wtb.javatool.dao;

import com.wtb.javatool.entity.DatabaseApplyInfo;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据库申请信息Mapper接口
 */
@Mapper
public interface DatabaseApplyInfoMapper {
    /**
     * 获取所有数据库申请信息
     */
    List<DatabaseApplyInfo> getAllApplyInfo();

    /**
     * 根据ID获取数据库申请信息
     */
    DatabaseApplyInfo getApplyInfoById(@Param("id") Long id);

    /**
     * 更新数据库申请状态
     */
    int updateStatus(@Param("id") Long id,  @Param("status") String status);
}