package com.wtb.javatool.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import javax.persistence.Column;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 自建数据库申请表实体类
 * @author yourname（可替换为实际作者）
 */
@Data
@ToString
@ApiModel(value = "Teacher_request", description = "自建数据库申请信息")
public class Teacher_request implements Serializable {

    /**
     * 序列化版本号
     */
    private static final long serialVersionUID = 1234567890123456789L;

    @ApiModelProperty(value = "主键ID")
    private Long id;

    @ApiModelProperty(value = "数据库名称")
    private String databaseName;

    @ApiModelProperty(value = "用途说明")
    private String use;

    @ApiModelProperty(value = "数据类型")
    private String type;


    /**
     * 全参构造方法（按需调整字段，与 Dish 类构造方法风格一致，仅包含业务相关核心字段）
     * @param databaseName 数据库名称
     * @param use 用途说明
     * @param type 数据类型
     */
    public Teacher_request(String databaseName, String use, String type) {
        super();
        this.databaseName = databaseName;
        this.use = use;
        this.type = type;
    }

    /**
     * 无参构造方法，与 Dish 类风格一致，提供基础的对象创建能力
     */
    public Teacher_request() {
    }
}