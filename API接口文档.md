# 文件资源管理API接口文档

## 概述

本文档描述了文件资源管理系统的REST API接口，支持文件上传、下载、管理等功能。

## 基础信息

- **基础URL**: `/api/file`
- **请求格式**: JSON/FormData
- **响应格式**: JSON
- **字符编码**: UTF-8

## 通用响应格式

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {}
}
```

## 接口列表

### 1. 上传文件

**接口地址**: `POST /api/file/upload`

**请求参数**:
- `file` (MultipartFile): 要上传的文件
- `uploaderId` (String): 上传人ID
- `uploaderName` (String): 上传人姓名
- `description` (String, 可选): 文件描述

**请求示例**:
```bash
curl -X POST "http://localhost:8080/api/file/upload" \
  -H "Content-Type: multipart/form-data" \
  -F "file=@/path/to/file.jpg" \
  -F "uploaderId=admin001" \
  -F "uploaderName=管理员" \
  -F "description=示例图片"
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "文件上传成功",
  "data": {
    "id": 1,
    "fileName": "example.jpg",
    "filePath": "images/uuid_example.jpg",
    "fileType": "image/jpeg",
    "fileSize": 1024000,
    "uploaderId": "admin001",
    "uploaderName": "管理员",
    "description": "示例图片",
    "category": "图片文件",
    "uploadTime": "2024-01-01T10:00:00",
    "status": "active"
  }
}
```

### 2. 获取文件列表

**接口地址**: `GET /api/file/list`

**请求参数**:
- `page` (int, 可选): 页码，默认1
- `size` (int, 可选): 每页大小，默认10

**请求示例**:
```bash
curl -X GET "http://localhost:8080/api/file/list?page=1&size=10"
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "获取文件列表成功",
  "data": [
    {
      "id": 1,
      "fileName": "example.jpg",
      "filePath": "images/uuid_example.jpg",
      "fileType": "image/jpeg",
      "fileSize": 1024000,
      "uploaderId": "admin001",
      "uploaderName": "管理员",
      "description": "示例图片",
      "category": "图片文件",
      "downloadCount": 5,
      "viewCount": 10,
      "status": "active",
      "uploadTime": "2024-01-01T10:00:00"
    }
  ]
}
```

### 3. 根据分类获取文件

**接口地址**: `GET /api/file/category/{category}`

**路径参数**:
- `category` (String): 文件分类

**请求示例**:
```bash
curl -X GET "http://localhost:8080/api/file/category/图片文件"
```

### 4. 根据上传者获取文件

**接口地址**: `GET /api/file/uploader/{uploaderId}`

**路径参数**:
- `uploaderId` (String): 上传人ID

**请求示例**:
```bash
curl -X GET "http://localhost:8080/api/file/uploader/admin001"
```

### 5. 搜索文件

**接口地址**: `GET /api/file/search`

**请求参数**:
- `keyword` (String): 搜索关键词

**请求示例**:
```bash
curl -X GET "http://localhost:8080/api/file/search?keyword=示例"
```

### 6. 获取文件详情

**接口地址**: `GET /api/file/{id}`

**路径参数**:
- `id` (Long): 文件ID

**请求示例**:
```bash
curl -X GET "http://localhost:8080/api/file/1"
```

### 7. 下载文件

**接口地址**: `GET /api/file/download/{id}`

**路径参数**:
- `id` (Long): 文件ID

**请求示例**:
```bash
curl -X GET "http://localhost:8080/api/file/download/1" \
  -o "downloaded_file.jpg"
```

**响应**: 文件二进制数据

### 8. 更新文件信息

**接口地址**: `PUT /api/file/{id}`

**路径参数**:
- `id` (Long): 文件ID

**请求体**:
```json
{
  "description": "更新后的文件描述",
  "status": "active"
}
```

**请求示例**:
```bash
curl -X PUT "http://localhost:8080/api/file/1" \
  -H "Content-Type: application/json" \
  -d '{"description": "更新后的描述", "status": "active"}'
```

### 9. 删除文件

**接口地址**: `DELETE /api/file/{id}`

**路径参数**:
- `id` (Long): 文件ID

**请求示例**:
```bash
curl -X DELETE "http://localhost:8080/api/file/1"
```

### 10. 获取统计信息

**接口地址**: `GET /api/file/stats`

**请求示例**:
```bash
curl -X GET "http://localhost:8080/api/file/stats"
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "获取统计信息成功",
  "data": {
    "total_files": 100,
    "total_size": 1048576000,
    "avg_size": 10485760,
    "max_size": 52428800,
    "min_size": 1024
  },
  "categoryStats": [
    {
      "category": "图片文件",
      "count": 50,
      "total_size": 524288000
    },
    {
      "category": "文档文件",
      "count": 30,
      "total_size": 314572800
    }
  ]
}
```

## 错误码说明

| 错误码 | 说明 |
|--------|------|
| 200 | 操作成功 |
| 400 | 请求参数错误 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

## 文件类型支持

### 图片文件
- JPEG (.jpg, .jpeg)
- PNG (.png)
- GIF (.gif)
- BMP (.bmp)
- WebP (.webp)

### 视频文件
- MP4 (.mp4)
- AVI (.avi)
- MOV (.mov)
- WMV (.wmv)
- FLV (.flv)

### 音频文件
- MP3 (.mp3)
- WAV (.wav)
- AAC (.aac)
- OGG (.ogg)

### 文档文件
- PDF (.pdf)
- Word (.doc, .docx)
- Excel (.xls, .xlsx)
- PowerPoint (.ppt, .pptx)
- 文本文件 (.txt)

### 压缩文件
- ZIP (.zip)
- RAR (.rar)
- 7Z (.7z)

## 注意事项

1. **文件大小限制**: 单个文件最大100MB
2. **文件去重**: 系统会自动检测重复文件（基于MD5）
3. **权限控制**: 需要根据实际业务需求实现权限验证
4. **文件存储**: 文件存储在服务器磁盘，数据库只存储元数据
5. **安全考虑**: 建议对上传文件进行类型验证和病毒扫描 