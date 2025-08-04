package com.wtb.javatool.entity;

import lombok.Data;
import java.sql.Timestamp;

@Data
public class PublicDatabaseCheckApply {
    private Long id;
    private String reason;
    private String applyTablename;
    private String status;
    private String applicantType;
    private Timestamp createdAt;
}