package com.wtb.javatool.service.impl;

import com.wtb.javatool.dao.DatabaseApplicationMapper;
import com.wtb.javatool.entity.DatabaseApplication;
import com.wtb.javatool.service.IDatabaseApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DatabaseApplicationService implements IDatabaseApplicationService {
    @Autowired
    private DatabaseApplicationMapper mapper;

    @Override
    public List<DatabaseApplication> listAll() {
        return mapper.listAll();
    }

    @Override
    public int authorize(Integer id, String status) {
        return mapper.updateStatus(id, status);
    }

    @Override
    public int insert(DatabaseApplication application) {
        return mapper.insert(application);
    }
}
