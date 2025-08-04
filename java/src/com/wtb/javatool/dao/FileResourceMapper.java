package com.wtb.javatool.dao;

import com.wtb.javatool.entity.FileResource;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 文件资源Mapper接口
 */
@Mapper
public interface FileResourceMapper {

    /**
     * 插入文件资源记录
     */
    int insert(FileResource fileResource);

    /**
     * 根据ID查询文件资源
     */
    FileResource selectById(@Param("id") Long id);

    /**
     * 根据文件路径查询文件资源
     */
    FileResource selectByFilePath(@Param("filePath") String filePath);

    /**
     * 根据MD5哈希值查询文件资源
     */
    FileResource selectByMd5Hash(@Param("md5Hash") String md5Hash);

    /**
     * 查询所有文件资源（分页）
     */
    List<FileResource> selectAll(@Param("offset") int offset, @Param("limit") int limit);

    /**
     * 根据上传者ID查询文件资源
     */
    List<FileResource> selectByUploaderId(@Param("uploaderId") String uploaderId);

    /**
     * 根据文件类型查询文件资源
     */
    List<FileResource> selectByFileType(@Param("fileType") String fileType);

    /**
     * 根据分类查询文件资源
     */
    List<FileResource> selectByCategory(@Param("category") String category);

    /**
     * 根据状态查询文件资源
     */
    List<FileResource> selectByStatus(@Param("status") String status);

    /**
     * 搜索文件资源（按文件名、描述等）
     */
    List<FileResource> searchFiles(@Param("keyword") String keyword);

    /**
     * 更新文件资源
     */
    int update(FileResource fileResource);

    /**
     * 更新下载次数
     */
    int updateDownloadCount(@Param("id") Long id);

    /**
     * 更新查看次数
     */
    int updateViewCount(@Param("id") Long id);

    /**
     * 逻辑删除文件资源
     */
    int deleteById(@Param("id") Long id);

    /**
     * 物理删除文件资源
     */
    int deleteByIdPhysical(@Param("id") Long id);

    /**
     * 统计文件总数
     */
    int countAll();

    /**
     * 统计分类文件数量
     */
    List<Map<String, Object>> countByCategory();

    /**
     * 统计上传者文件数量
     */
    List<Map<String, Object>> countByUploader();

    /**
     * 获取文件大小统计
     */
    Map<String, Object> getFileSizeStats();
} 