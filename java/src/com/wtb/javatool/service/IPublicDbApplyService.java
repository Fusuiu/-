package com.wtb.javatool.service;

import com.wtb.javatool.entity.PublicDbApply;
import java.util.List;
import java.util.Map;

public interface IPublicDbApplyService {
    List<PublicDbApply> listAll();

    int insertCheckApply(PublicDbApply apply);

    List<PublicDbApply> listAllCheckApply();

    int deleteByApplyTablename(String apply_tablename);

    List<Map<String, Object>> getColumnMetaByTable(String tableName);
}
