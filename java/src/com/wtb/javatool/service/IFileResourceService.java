package com.wtb.javatool.service;

import com.wtb.javatool.entity.FileResource;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Map;

/**
 * 文件资源服务接口
 */
public interface IFileResourceService {

    /**
     * 上传文件
     */
    FileResource uploadFile(MultipartFile file, String uploaderId, String uploaderName, String description);

    /**
     * 根据ID获取文件资源
     */
    FileResource getFileById(Long id);

    /**
     * 获取文件列表（分页）
     */
    List<FileResource> getFileList(int page, int size);

    /**
     * 根据分类获取文件列表
     */
    List<FileResource> getFilesByCategory(String category);

    /**
     * 根据上传者获取文件列表
     */
    List<FileResource> getFilesByUploader(String uploaderId);

    /**
     * 搜索文件
     */
    List<FileResource> searchFiles(String keyword);

    /**
     * 更新文件信息
     */
    boolean updateFile(FileResource fileResource);

    /**
     * 删除文件
     */
    boolean deleteFile(Long id);

    /**
     * 下载文件
     */
    byte[] downloadFile(Long id);

    /**
     * 获取文件统计信息
     */
    Map<String, Object> getFileStats();

    /**
     * 获取分类统计
     */
    List<Map<String, Object>> getCategoryStats();

    /**
     * 检查文件是否存在（通过MD5）
     */
    FileResource checkFileExists(String md5Hash);

    /**
     * 更新下载次数
     */
    void incrementDownloadCount(Long id);

    /**
     * 更新查看次数
     */
    void incrementViewCount(Long id);
} 