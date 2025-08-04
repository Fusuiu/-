package com.wtb.javatool.entity;

import java.util.Date;

/**
 * 文件权限实体类
 * 用于管理用户对文件的访问权限
 */
public class FilePermission {
    
    private Long id;
    private Long fileId;
    private String userId;
    private String userType;
    private String permissionType;
    private String grantedBy;
    private Date grantedAt;
    private Date expiresAt;
    private Boolean isActive;
    private Date createdAt;
    private Date updatedAt;

    // 构造函数
    public FilePermission() {}

    public FilePermission(Long fileId, String userId, String userType, String permissionType, String grantedBy) {
        this.fileId = fileId;
        this.userId = userId;
        this.userType = userType;
        this.permissionType = permissionType;
        this.grantedBy = grantedBy;
        this.grantedAt = new Date();
        this.createdAt = new Date();
        this.updatedAt = new Date();
        this.isActive = true;
    }

    // Getter和Setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getPermissionType() {
        return permissionType;
    }

    public void setPermissionType(String permissionType) {
        this.permissionType = permissionType;
    }

    public String getGrantedBy() {
        return grantedBy;
    }

    public void setGrantedBy(String grantedBy) {
        this.grantedBy = grantedBy;
    }

    public Date getGrantedAt() {
        return grantedAt;
    }

    public void setGrantedAt(Date grantedAt) {
        this.grantedAt = grantedAt;
    }

    public Date getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Date expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "FilePermission{" +
                "id=" + id +
                ", fileId=" + fileId +
                ", userId='" + userId + '\'' +
                ", userType='" + userType + '\'' +
                ", permissionType='" + permissionType + '\'' +
                ", grantedBy='" + grantedBy + '\'' +
                ", isActive=" + isActive +
                '}';
    }
} 