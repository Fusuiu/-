package com.wtb.javatool.service;

import com.wtb.javatool.entity.DatabaseApplyInfo;

import java.util.List;

/**
 * 数据库申请信息Service接口
 */
public interface DatabaseApplyInfoService {
    /**
     * 获取所有数据库申请信息
     */
    List<DatabaseApplyInfo> getAllApplyInfo();

    /**
     * 授权通过
     */
    boolean approve(Long id);

    /**
     * 授权拒绝
     */
    boolean reject(Long id);

    /**
     * 撤销授权
     */
    boolean revokeAuthorization(Long id);


}    