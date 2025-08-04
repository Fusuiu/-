package com.wtb.javatool.service.impl;

import com.wtb.javatool.entity.DbDatabase;
import com.wtb.javatool.dao.DbDatabaseMapper;
import com.wtb.javatool.service.DbDatabaseService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DbDatabaseServiceImpl implements DbDatabaseService {

    @Resource
    private DbDatabaseMapper dbDatabaseMapper;

    @Override
    public List<DbDatabase> getAllDbDatabaseInfo() {
        return dbDatabaseMapper.getAllDbDatabaseInfo();
    }
}