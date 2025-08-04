package com.wtb.javatool.dao;

import com.wtb.javatool.entity.DbDatabase;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
@Mapper
public interface DbDatabaseMapper {
    /**
     * 插入数据库申请信息到 db_database 表
     */
    int insertDbDatabase(@Param("dbDatabase") DbDatabase dbDatabase);

    /**
     * 根据ID删除 db_database 表中的数据
     */
    int deleteDbDatabaseById(@Param("id") Long id);

    /**
     * 获取所有 db_database 表中的数据
     */
    List<DbDatabase> getAllDbDatabaseInfo();
}