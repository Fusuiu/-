package com.wtb.javatool.service.impl;

import com.wtb.javatool.dao.PublicDbApplyMapper;
import com.wtb.javatool.entity.PublicDbApply;
import com.wtb.javatool.service.IPublicDbApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

@Service
public class PublicDbApplyService implements IPublicDbApplyService {
    @Autowired
    private PublicDbApplyMapper mapper;

    @Override
    public List<PublicDbApply> listAll() {
        return mapper.listAll();
    }

    @Override
    public int insertCheckApply(PublicDbApply apply) {
        return mapper.insertCheckApply(apply);
    }

    @Override
    public List<PublicDbApply> listAllCheckApply() {
        return mapper.listAllCheckApply();
    }

    @Override
    public int deleteByApplyTablename(String apply_tablename) {
        return mapper.deleteByApplyTablename(apply_tablename);
    }

    @Override
    public List<Map<String, Object>> getColumnMetaByTable(String tableName) {
        return mapper.getColumnMetaByTable(tableName);
    }
}
