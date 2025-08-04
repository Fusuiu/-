package com.wtb.javatool.dao;

import com.wtb.javatool.entity.FileCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 文件分类Mapper接口
 */
@Mapper
public interface FileCategoryMapper {

    /**
     * 插入文件分类
     */
    int insert(FileCategory fileCategory);

    /**
     * 根据ID查询文件分类
     */
    FileCategory selectById(@Param("id") Integer id);

    /**
     * 根据分类代码查询
     */
    FileCategory selectByCategoryCode(@Param("categoryCode") String categoryCode);

    /**
     * 查询所有文件分类
     */
    List<FileCategory> selectAll();

    /**
     * 查询启用的文件分类
     */
    List<FileCategory> selectActive();

    /**
     * 根据父分类ID查询子分类
     */
    List<FileCategory> selectByParentId(@Param("parentId") Integer parentId);

    /**
     * 更新文件分类
     */
    int update(FileCategory fileCategory);

    /**
     * 删除文件分类
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 启用/禁用分类
     */
    int updateStatus(@Param("id") Integer id, @Param("isActive") Boolean isActive);
} 