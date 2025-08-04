package com.wtb.javatool.service.impl;

import com.wtb.javatool.dao.TeacherDatabaseApplicationMapper;
import com.wtb.javatool.service.ITeacherDatabaseApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class TeacherDatabaseApplicationService implements ITeacherDatabaseApplicationService {

    @Autowired
    private TeacherDatabaseApplicationMapper mapper;

    @Override
    public List<Map<String, Object>> listTeacherDatabaseApplications() {
        return mapper.listTeacherDatabaseApplications();
    }

    @Override
    public int insertTeacherDatabaseApplication(String dbName, String dbDesc, String courseId, String dbType, String permissionReason, String status, String applicantId, String applicantType) {
        Map<String, Object> params = new HashMap<>();
        params.put("db_name", dbName);
        params.put("db_desc", dbDesc);
        params.put("course_id", courseId);
        params.put("db_type", dbType);
        params.put("permission_reason", permissionReason);
        params.put("status", status);
        params.put("applicant_id", applicantId);
        params.put("applicant_type", applicantType);
        return mapper.insertTeacherDatabaseApplication(params);
    }

    @Override
    public int deleteTeacherDatabaseApplicationById(int id) {
        return mapper.deleteTeacherDatabaseApplicationById(id);
    }
}
