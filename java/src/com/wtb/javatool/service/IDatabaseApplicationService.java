package com.wtb.javatool.service;

import com.wtb.javatool.entity.DatabaseApplication;
import java.util.List;

public interface IDatabaseApplicationService {
    List<DatabaseApplication> listAll();
    int authorize(Integer id, String status);
    int insert(DatabaseApplication application);
}
