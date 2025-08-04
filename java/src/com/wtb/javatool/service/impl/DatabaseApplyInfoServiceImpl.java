package com.wtb.javatool.service.impl;

import com.wtb.javatool.entity.DatabaseApplyInfo;
import com.wtb.javatool.entity.DbDatabase;
import com.wtb.javatool.entity.UserPassword;
import com.wtb.javatool.dao.DatabaseApplyInfoMapper;
import com.wtb.javatool.dao.DbDatabaseMapper;
import com.wtb.javatool.dao.UserPasswordMapper;
import com.wtb.javatool.service.DatabaseApplyInfoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Random;

/**
 * 数据库申请信息Service实现类
 */
@Service
public class DatabaseApplyInfoServiceImpl implements DatabaseApplyInfoService {

    @Resource
    private DatabaseApplyInfoMapper databaseApplyInfoMapper;

    @Resource
    private DbDatabaseMapper dbDatabaseMapper;

    @Resource
    private UserPasswordMapper userPasswordMapper;

    @Override
    public List<DatabaseApplyInfo> getAllApplyInfo() {
        return databaseApplyInfoMapper.getAllApplyInfo();
    }

    @Override
    @Transactional
    public boolean approve(Long id) {
        boolean result = databaseApplyInfoMapper.updateStatus(id,  "已通过") > 0;
        if (result) {
            DatabaseApplyInfo applyInfo = databaseApplyInfoMapper.getApplyInfoById(id);
            if (applyInfo != null) {
                DbDatabase dbDatabase = new DbDatabase();
                dbDatabase.setId(applyInfo.getId());
                dbDatabase.setDbName(applyInfo.getDbName());
                dbDatabase.setDbDesc(applyInfo.getDbDesc());
                dbDatabase.setDbType(applyInfo.getDbType());
                dbDatabase.setPermission(applyInfo.getPermission());
                dbDatabase.setStatus(applyInfo.getStatus());

                dbDatabase.setApplicantId(applyInfo.getApplicantId());
                dbDatabase.setApplicantType(applyInfo.getApplicantType());
                dbDatabase.setCreatedAt(applyInfo.getCreatedAt());
                dbDatabase.setCourse_id(applyInfo.getCourse_id()); // 新增字段赋值
                dbDatabaseMapper.insertDbDatabase(dbDatabase);

                // 创建数据库和用户
                createDatabaseAndUser(applyInfo.getDbName(), applyInfo.getApplicantId());
            }
        }
        return result;
    }

    @Override
    @Transactional
    public boolean reject(Long id) {
        return databaseApplyInfoMapper.updateStatus(id, "未通过") > 0;
    }

    @Override
    @Transactional
    public boolean revokeAuthorization(Long id) {
        DatabaseApplyInfo applyInfo = databaseApplyInfoMapper.getApplyInfoById(id);
        if (applyInfo != null) {
            // 删除数据库和用户信息
            deleteDatabaseAndUser(applyInfo.getDbName());
        }
        // 删除 db_database 表中对应 id 的数据
        dbDatabaseMapper.deleteDbDatabaseById(id);
        // 将 database_apply_info 表中对应 id 的数据的 status 字段改为未通过
        return databaseApplyInfoMapper.updateStatus(id, "未通过") > 0;
    }

    private void createDatabaseAndUser(String databaseName, String username) {
        try {
            // 随机生成六位数密码
            String password = generateRandomPassword();

            // 连接到数据库服务器
            String url = "jdbc:mysql://localhost:3306/?characterEncoding=UTF-8&serverTimezone=UTC";
            Connection connection = DriverManager.getConnection(url, "root", "4598765492");
            Statement statement = connection.createStatement();

            // 创建数据库
            statement.executeUpdate("CREATE DATABASE " + databaseName);

            // 创建用户
            statement.executeUpdate("CREATE USER '" + username + "'@'localhost' IDENTIFIED BY '" + password + "'");

            // 授予用户对数据库的所有权限
            statement.executeUpdate("GRANT ALL PRIVILEGES ON " + databaseName + ".* TO '" + username + "'@'localhost'");

            // 刷新权限
            statement.executeUpdate("FLUSH PRIVILEGES");

            // 插入账户名、密码和数据库名到 user_password 表
            UserPassword userPassword = new UserPassword();
            userPassword.setUsername(username);
            userPassword.setPassword(password);
            userPassword.setDatabaseName(databaseName);
            userPasswordMapper.insertUserPassword(userPassword);

            statement.close();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteDatabaseAndUser(String databaseName) {
        try {
            // 连接到数据库服务器
            String url = "jdbc:mysql://localhost:3306/?characterEncoding=UTF-8&serverTimezone=UTC";
            Connection connection = DriverManager.getConnection(url, "root", "4598765492");
            Statement statement = connection.createStatement();

            // 根据数据库名查询用户信息
            UserPassword userPassword = userPasswordMapper.getUserPasswordByDatabaseName(databaseName);
            String username = userPassword != null ? userPassword.getUsername() : null;

            // 删除数据库
            statement.executeUpdate("DROP DATABASE IF EXISTS " + databaseName);

            // 删除用户（如果存在）
            if (username != null) {
                try {
                    statement.executeUpdate("DROP USER IF EXISTS '" + username + "'@'localhost'");
                } catch (SQLException e) {
                    // 记录错误但继续执行
                    e.printStackTrace();
                }
            }

            // 删除 user_password 表中的数据
            userPasswordMapper.deleteUserPasswordByDatabaseName(databaseName);

            statement.close();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String generateRandomPassword() {
        Random random = new Random();
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            password.append(random.nextInt(10));
        }
        return password.toString();
    }
}