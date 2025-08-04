package com.wtb.javatool.dao;

import com.wtb.javatool.entity.PublicDbApply;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface PublicDbApplyMapper {


    // 新增：查询所有
    List<PublicDbApply> listAll();

    // 新增：插入申请
    int insertCheckApply(PublicDbApply apply);

    // 新增：查询所有申请记录
    List<PublicDbApply> listAllCheckApply();

    // 新增
    int deleteByApplyTablename(@Param("apply_tablename") String apply_tablename);

    List<Map<String, Object>> getColumnMetaByTable(@Param("tableName") String tableName);
}
