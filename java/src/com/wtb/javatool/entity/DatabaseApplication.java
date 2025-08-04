package com.wtb.javatool.entity;

import java.util.Date;

public class DatabaseApplication {

    private Integer id;
    private String db_name;
    private String db_desc;
    private String course_id;
    private String db_type;
    private String permission_reason;
    private String status;
    private String applicant_id;
    private String applicant_type;
    private Date created_at;
    private Date updated_at;
    private Integer deleted;

    // getter/setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDb_name() { return db_name; }
    public void setDb_name(String db_name) { this.db_name = db_name; }

    public String getDb_desc() { return db_desc; }
    public void setDb_desc(String db_desc) { this.db_desc = db_desc; }

    public String getCourse_id() { return course_id; }
    public void setCourse_id(String course_id) { this.course_id = course_id; }

    public String getDb_type() { return db_type; }
    public void setDb_type(String db_type) { this.db_type = db_type; }

    public String getPermission_reason() { return permission_reason; }
    public void setPermission_reason(String permission_reason) { this.permission_reason = permission_reason; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getApplicant_id() { return applicant_id; }
    public void setApplicant_id(String applicant_id) { this.applicant_id = applicant_id; }

    public String getApplicant_type() { return applicant_type; }
    public void setApplicant_type(String applicant_type) { this.applicant_type = applicant_type; }

    public Date getCreated_at() { return created_at; }
    public void setCreated_at(Date created_at) { this.created_at = created_at; }

    public Date getUpdated_at() { return updated_at; }
    public void setUpdated_at(Date updated_at) { this.updated_at = updated_at; }

    public Integer getDeleted() { return deleted; }
    public void setDeleted(Integer deleted) { this.deleted = deleted; }
}
