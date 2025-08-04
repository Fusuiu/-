package com.wtb.javatool.controller;

import com.wtb.javatool.entity.FileResource;
import com.wtb.javatool.service.IFileResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 文件资源管理控制器
 */
@RestController
@RequestMapping("/api/file")
@CrossOrigin(origins = "*")
public class FileResourceController {

    @Autowired
    private IFileResourceService fileResourceService;

    /**
     * 上传文件
     */
    @PostMapping("/upload")
    public ResponseEntity<Map<String, Object>> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("uploaderId") String uploaderId,
            @RequestParam("uploaderName") String uploaderName,
            @RequestParam(value = "description", required = false) String description) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            FileResource fileResource = fileResourceService.uploadFile(file, uploaderId, uploaderName, description);
            
            response.put("code", 200);
            response.put("msg", "文件上传成功");
            response.put("data", fileResource);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "文件上传失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 获取文件列表
     */
    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getFileList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<FileResource> files = fileResourceService.getFileList(page, size);
            
            response.put("code", 200);
            response.put("msg", "获取文件列表成功");
            response.put("data", files);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "获取文件列表失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 根据分类获取文件列表
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<Map<String, Object>> getFilesByCategory(@PathVariable String category) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<FileResource> files = fileResourceService.getFilesByCategory(category);
            
            response.put("code", 200);
            response.put("msg", "获取分类文件列表成功");
            response.put("data", files);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "获取分类文件列表失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 根据上传者获取文件列表
     */
    @GetMapping("/uploader/{uploaderId}")
    public ResponseEntity<Map<String, Object>> getFilesByUploader(@PathVariable String uploaderId) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<FileResource> files = fileResourceService.getFilesByUploader(uploaderId);
            
            response.put("code", 200);
            response.put("msg", "获取上传者文件列表成功");
            response.put("data", files);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "获取上传者文件列表失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 搜索文件
     */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchFiles(@RequestParam String keyword) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<FileResource> files = fileResourceService.searchFiles(keyword);
            
            response.put("code", 200);
            response.put("msg", "搜索文件成功");
            response.put("data", files);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "搜索文件失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 获取文件详情
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getFileById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            FileResource fileResource = fileResourceService.getFileById(id);
            if (fileResource != null) {
                // 增加查看次数
                fileResourceService.incrementViewCount(id);
                
                response.put("code", 200);
                response.put("msg", "获取文件详情成功");
                response.put("data", fileResource);
                
                return ResponseEntity.ok(response);
            } else {
                response.put("code", 404);
                response.put("msg", "文件不存在");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "获取文件详情失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 下载文件
     */
    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long id, HttpServletRequest request) {
        try {
            FileResource fileResource = fileResourceService.getFileById(id);
            if (fileResource == null) {
                return ResponseEntity.notFound().build();
            }

            // 增加下载次数
            fileResourceService.incrementDownloadCount(id);

            byte[] fileContent = fileResourceService.downloadFile(id);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(fileResource.getFileType()));
            headers.setContentDispositionFormData("attachment", fileResource.getFileName());
            
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(fileContent);
                    
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 更新文件信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateFile(
            @PathVariable Long id,
            @RequestBody FileResource fileResource) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            fileResource.setId(id);
            boolean success = fileResourceService.updateFile(fileResource);
            
            if (success) {
                response.put("code", 200);
                response.put("msg", "更新文件信息成功");
                return ResponseEntity.ok(response);
            } else {
                response.put("code", 404);
                response.put("msg", "文件不存在");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "更新文件信息失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 删除文件
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteFile(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            boolean success = fileResourceService.deleteFile(id);
            
            if (success) {
                response.put("code", 200);
                response.put("msg", "删除文件成功");
                return ResponseEntity.ok(response);
            } else {
                response.put("code", 404);
                response.put("msg", "文件不存在");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "删除文件失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 获取文件统计信息
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getFileStats() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Map<String, Object> stats = fileResourceService.getFileStats();
            List<Map<String, Object>> categoryStats = fileResourceService.getCategoryStats();
            
            response.put("code", 200);
            response.put("msg", "获取统计信息成功");
            response.put("data", stats);
            response.put("categoryStats", categoryStats);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("code", 500);
            response.put("msg", "获取统计信息失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
} 