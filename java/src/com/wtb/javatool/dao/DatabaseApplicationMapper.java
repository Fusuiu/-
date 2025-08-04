package com.wtb.javatool.dao;

import com.wtb.javatool.entity.DatabaseApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DatabaseApplicationMapper {
    // 查询所有学生申请
    List<DatabaseApplication> listAll();

    // 根据id授权（示例：更新status字段为"已授权"）
    int authorize(Integer id, String status);

    int updateStatus(@Param("id") Integer id, @Param("status") String status);

    int insert(DatabaseApplication application);
}
