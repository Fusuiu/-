package com.wtb.javatool.service;

import com.wtb.javatool.entity.PublicDatabaseCheckApply;

import java.util.List;

public interface PublicDatabaseCheckApplyService {
    /**
     * 获取所有公共数据库查看申请信息
     */
    List<PublicDatabaseCheckApply> getAllCheckApplyInfo();

    /**
     * 授权通过
     */
    boolean approveCheckApply(Long id);

    /**
     * 授权拒绝
     */
    boolean rejectCheckApply(Long id);

    /**
     * 撤销授权
     */
    boolean revokeCheckApplyAuthorization(Long id);
}