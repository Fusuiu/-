package com.wtb.javatool.entity;

import lombok.Data;

/**
 * 数据库申请信息实体类
 */
@Data
public class DatabaseApplyInfo {
    private Long id;
    private String dbName;
    private String dbDesc;
    private String dbType;
    private String permission;
    private String status;
   
    private String applicantId;
    private String applicantType; // 新增字段
    private java.sql.Timestamp createdAt; // 新增字段
    private String course_id;
}    