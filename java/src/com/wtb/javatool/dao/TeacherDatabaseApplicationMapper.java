package com.wtb.javatool.dao;

import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface TeacherDatabaseApplicationMapper {
    List<Map<String, Object>> listTeacherDatabaseApplications();
    int insertTeacherDatabaseApplication(Map<String, Object> params);
    int deleteTeacherDatabaseApplicationById(int id);
}
