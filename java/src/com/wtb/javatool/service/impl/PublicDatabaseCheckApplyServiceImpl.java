package com.wtb.javatool.service.impl;

import com.wtb.javatool.entity.PublicDatabaseCheckApply;
import com.wtb.javatool.dao.PublicDatabaseCheckApplyMapper;
import com.wtb.javatool.service.PublicDatabaseCheckApplyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List; //标记

import javax.annotation.Resource;

@Service
public class PublicDatabaseCheckApplyServiceImpl implements PublicDatabaseCheckApplyService {

    @Resource
    private PublicDatabaseCheckApplyMapper publicDatabaseCheckApplyMapper;

    @Override
    public List<PublicDatabaseCheckApply> getAllCheckApplyInfo() {
        return publicDatabaseCheckApplyMapper.getAllCheckApplyInfo();
    }

    @Override
    @Transactional
    public boolean approveCheckApply(Long id) {
        return publicDatabaseCheckApplyMapper.updateCheckApplyStatus(id, "已通过") > 0;
    }

    @Override
    @Transactional
    public boolean rejectCheckApply(Long id) {
        return publicDatabaseCheckApplyMapper.updateCheckApplyStatus(id, "未通过") > 0;
    }

    @Override
    @Transactional
    public boolean revokeCheckApplyAuthorization(Long id) {
        return publicDatabaseCheckApplyMapper.updateCheckApplyStatus(id, "权限撤销") > 0;
    }
}