package com.wtb.javatool.service;

import com.wtb.javatool.entity.DbDatabase;

import java.util.List;

public interface DbDatabaseService {
    /**
     * 获取所有 db_database 表中的数据
     */
    List<DbDatabase> getAllDbDatabaseInfo();
}