package com.wtb.javatool.service;

import java.util.List;
import java.util.Map;

public interface ITeacherDatabaseApplicationService {
    List<Map<String, Object>> listTeacherDatabaseApplications();
    int insertTeacherDatabaseApplication(String dbName, String dbDesc, String courseId, String dbType, String permissionReason, String status, String applicantId, String applicantType);
    int deleteTeacherDatabaseApplicationById(int id);
}
