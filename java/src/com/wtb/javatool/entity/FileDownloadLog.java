package com.wtb.javatool.entity;

import java.util.Date;

/**
 * 文件下载日志实体类
 * 用于记录文件下载的相关信息
 */
public class FileDownloadLog {
    
    private Long id;
    private Long fileId;
    private String userId;
    private String userType;
    private String ipAddress;
    private String userAgent;
    private Date downloadTime;
    private String downloadStatus;
    private String errorMessage;

    // 构造函数
    public FileDownloadLog() {}

    public FileDownloadLog(Long fileId, String userId, String userType, String ipAddress, String userAgent) {
        this.fileId = fileId;
        this.userId = userId;
        this.userType = userType;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.downloadTime = new Date();
        this.downloadStatus = "success";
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

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public Date getDownloadTime() {
        return downloadTime;
    }

    public void setDownloadTime(Date downloadTime) {
        this.downloadTime = downloadTime;
    }

    public String getDownloadStatus() {
        return downloadStatus;
    }

    public void setDownloadStatus(String downloadStatus) {
        this.downloadStatus = downloadStatus;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String toString() {
        return "FileDownloadLog{" +
                "id=" + id +
                ", fileId=" + fileId +
                ", userId='" + userId + '\'' +
                ", userType='" + userType + '\'' +
                ", ipAddress='" + ipAddress + '\'' +
                ", downloadTime=" + downloadTime +
                ", downloadStatus='" + downloadStatus + '\'' +
                '}';
    }
} 