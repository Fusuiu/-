package com.wtb.javatool.service.impl;

import com.wtb.javatool.dao.FileResourceMapper;
import com.wtb.javatool.entity.FileResource;
import com.wtb.javatool.service.IFileResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 文件资源服务实现类
 */
@Service
public class FileResourceService implements IFileResourceService {

    @Autowired
    private FileResourceMapper fileResourceMapper;

    @Value("${file.upload.path:/uploads}")
    private String uploadPath;

    @Value("${file.max.size:104857600}") // 100MB
    private long maxFileSize;

    @Override
    public FileResource uploadFile(MultipartFile file, String uploaderId, String uploaderName, String description) {
        try {
            // 1. 验证文件
            if (file.isEmpty()) {
                throw new RuntimeException("文件为空");
            }
            if (file.getSize() > maxFileSize) {
                throw new RuntimeException("文件大小超过限制");
            }

            // 2. 生成MD5哈希值
            String md5Hash = calculateMD5(file.getBytes());

            // 3. 检查文件是否已存在
            FileResource existingFile = checkFileExists(md5Hash);
            if (existingFile != null) {
                // 文件已存在，返回现有文件信息
                return existingFile;
            }

            // 4. 生成文件路径
            String originalFilename = file.getOriginalFilename();
            String fileExtension = getFileExtension(originalFilename);
            String fileName = UUID.randomUUID().toString() + "_" + originalFilename;
            String relativePath = generateFilePath(fileExtension);
            String fullPath = uploadPath + "/" + relativePath;

            // 5. 创建目录
            File uploadDir = new File(uploadPath + "/" + getDirectoryByExtension(fileExtension));
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // 6. 保存文件
            Path filePath = Paths.get(fullPath);
            Files.write(filePath, file.getBytes());

            // 7. 获取文件类型
            String contentType = file.getContentType();
            if (contentType == null) {
                contentType = getContentTypeByExtension(fileExtension);
            }

            // 8. 创建文件资源记录
            FileResource fileResource = new FileResource();
            fileResource.setFileName(originalFilename);
            fileResource.setFilePath(relativePath);
            fileResource.setFileType(contentType);
            fileResource.setFileExtension(fileExtension);
            fileResource.setFileSize(file.getSize());
            fileResource.setUploaderId(uploaderId);
            fileResource.setUploaderName(uploaderName);
            fileResource.setDescription(description);
            fileResource.setMd5Hash(md5Hash);
            fileResource.setCategory(getCategoryByContentType(contentType));

            // 9. 保存到数据库
            fileResourceMapper.insert(fileResource);

            return fileResource;
        } catch (IOException e) {
            throw new RuntimeException("文件上传失败: " + e.getMessage());
        }
    }

    @Override
    public FileResource getFileById(Long id) {
        return fileResourceMapper.selectById(id);
    }

    @Override
    public List<FileResource> getFileList(int page, int size) {
        int offset = (page - 1) * size;
        return fileResourceMapper.selectAll(offset, size);
    }

    @Override
    public List<FileResource> getFilesByCategory(String category) {
        return fileResourceMapper.selectByCategory(category);
    }

    @Override
    public List<FileResource> getFilesByUploader(String uploaderId) {
        return fileResourceMapper.selectByUploaderId(uploaderId);
    }

    @Override
    public List<FileResource> searchFiles(String keyword) {
        return fileResourceMapper.searchFiles(keyword);
    }

    @Override
    public boolean updateFile(FileResource fileResource) {
        return fileResourceMapper.update(fileResource) > 0;
    }

    @Override
    public boolean deleteFile(Long id) {
        return fileResourceMapper.deleteById(id) > 0;
    }

    @Override
    public byte[] downloadFile(Long id) {
        FileResource fileResource = getFileById(id);
        if (fileResource == null) {
            throw new RuntimeException("文件不存在");
        }

        try {
            Path filePath = Paths.get(uploadPath, fileResource.getFilePath());
            return Files.readAllBytes(filePath);
        } catch (IOException e) {
            throw new RuntimeException("文件下载失败: " + e.getMessage());
        }
    }

    @Override
    public Map<String, Object> getFileStats() {
        return fileResourceMapper.getFileSizeStats();
    }

    @Override
    public List<Map<String, Object>> getCategoryStats() {
        return fileResourceMapper.countByCategory();
    }

    @Override
    public FileResource checkFileExists(String md5Hash) {
        return fileResourceMapper.selectByMd5Hash(md5Hash);
    }

    @Override
    public void incrementDownloadCount(Long id) {
        fileResourceMapper.updateDownloadCount(id);
    }

    @Override
    public void incrementViewCount(Long id) {
        fileResourceMapper.updateViewCount(id);
    }

    // 私有辅助方法
    private String calculateMD5(byte[] bytes) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(bytes);
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5计算失败", e);
        }
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
    }

    private String generateFilePath(String extension) {
        String directory = getDirectoryByExtension(extension);
        String fileName = UUID.randomUUID().toString() + "." + extension;
        return directory + "/" + fileName;
    }

    private String getDirectoryByExtension(String extension) {
        switch (extension.toLowerCase()) {
            case "jpg":
            case "jpeg":
            case "png":
            case "gif":
            case "bmp":
            case "webp":
                return "images";
            case "mp4":
            case "avi":
            case "mov":
            case "wmv":
            case "flv":
                return "videos";
            case "mp3":
            case "wav":
            case "aac":
            case "ogg":
                return "audios";
            case "pdf":
            case "doc":
            case "docx":
            case "xls":
            case "xlsx":
            case "ppt":
            case "pptx":
            case "txt":
                return "documents";
            case "zip":
            case "rar":
            case "7z":
                return "archives";
            default:
                return "others";
        }
    }

    private String getContentTypeByExtension(String extension) {
        switch (extension.toLowerCase()) {
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "pdf":
                return "application/pdf";
            case "doc":
                return "application/msword";
            case "docx":
                return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "mp4":
                return "video/mp4";
            case "mp3":
                return "audio/mpeg";
            default:
                return "application/octet-stream";
        }
    }

    private String getCategoryByContentType(String contentType) {
        if (contentType == null) {
            return "其他文件";
        }
        
        if (contentType.startsWith("image/")) {
            return "图片文件";
        } else if (contentType.startsWith("video/")) {
            return "视频文件";
        } else if (contentType.startsWith("audio/")) {
            return "音频文件";
        } else if (contentType.equals("application/pdf") || 
                   contentType.equals("application/msword") ||
                   contentType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document") ||
                   contentType.equals("text/plain")) {
            return "文档文件";
        } else if (contentType.equals("application/zip") ||
                   contentType.equals("application/x-rar-compressed")) {
            return "压缩文件";
        } else {
            return "其他文件";
        }
    }
} 