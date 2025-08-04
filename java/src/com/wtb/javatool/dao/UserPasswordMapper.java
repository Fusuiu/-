package com.wtb.javatool.dao;

import com.wtb.javatool.entity.UserPassword;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface UserPasswordMapper {
    /**
     * 插入账户名、密码和数据库名到 user_password 表
     */
    int insertUserPassword(@Param("userPassword") UserPassword userPassword);

    /**
     * 根据数据库名删除 user_password 表中的数据
     */
    int deleteUserPasswordByDatabaseName(@Param("databaseName") String databaseName);

    /**
     * 根据数据库名查询用户密码信息
     */
    UserPassword getUserPasswordByDatabaseName(@Param("databaseName") String databaseName);

    
}