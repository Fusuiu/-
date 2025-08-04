package com.wtb.javatool.dao;

import com.wtb.javatool.entity.PublicDatabaseCheckApply;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PublicDatabaseCheckApplyMapper {
    /**
     * 获取所有公共数据库查看申请信息
     */
    List<PublicDatabaseCheckApply> getAllCheckApplyInfo();

    /**
     * 根据ID获取公共数据库查看申请信息
     */
    PublicDatabaseCheckApply getCheckApplyInfoById(@Param("id") Long id);

    /**
     * 更新公共数据库查看申请状态
     */
    int updateCheckApplyStatus(@Param("id") Long id, @Param("status") String status);
}