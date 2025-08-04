package com.wtb.javatool.entity;

public class PublicDbApply {
    
    private String tableSchema;
    private String tableName;
    private String tableType;
    private String tableComment;
    private Long tableRows;
    private Long dataLength;
    private java.sql.Timestamp createTime;
    private java.util.Date updateTime;

    // 新增字段
    private String reason;
    private String applyTablename;
    private String status;
    private String applicantType;
    private String createdAt;

    // getter/setter
    public String getTableSchema() { return tableSchema; }
    public void setTableSchema(String tableSchema) { this.tableSchema = tableSchema; }
    public String getTableName() { return tableName; }
    public void setTableName(String tableName) { this.tableName = tableName; }
    public String getTableType() { return tableType; }
    public void setTableType(String tableType) { this.tableType = tableType; }
    public String getTableComment() { return tableComment; }
    public void setTableComment(String tableComment) { this.tableComment = tableComment; }
    public Long getTableRows() { return tableRows; }
    public void setTableRows(Long tableRows) { this.tableRows = tableRows; }
    public Long getDataLength() { return dataLength; }
    public void setDataLength(Long dataLength) { this.dataLength = dataLength; }
    public java.sql.Timestamp getCreateTime() { return createTime; }
    public void setCreateTime(java.sql.Timestamp createTime) { this.createTime = createTime; }
    public java.util.Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(java.util.Date updateTime) { this.updateTime = updateTime; }

    // 新增getter/setter
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getApplyTablename() { return applyTablename; }
    public void setApplyTablename(String applyTablename) { this.applyTablename = applyTablename; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getApplicantType() { return applicantType; }
    public void setApplicantType(String applicantType) { this.applicantType = applicantType; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
