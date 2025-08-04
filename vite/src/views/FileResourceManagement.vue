<template>
  <div class="file-resource-management">
    <a-card>
      <template #title>
        <div class="card-header">
          <span>文件资源管理</span>
          <div class="button-group">
            <a-button type="primary" @click="showUploadModal = true" style="margin-left: 8px;">
              <upload-outlined /> 上传文件
            </a-button>
            <a-button type="primary" @click="refreshData" style="margin-left: 8px;">
              <reload-outlined /> 刷新
            </a-button>
          </div>
        </div>
      </template>

      <!-- 搜索和筛选区域 -->
      <div class="search-section" style="margin-bottom: 16px;">
        <a-row :gutter="16">
          <a-col :span="6">
            <a-input-search
              v-model:value="searchKeyword"
              placeholder="搜索文件名、描述..."
              @search="handleSearch"
              allow-clear
            />
          </a-col>
          <a-col :span="4">
            <a-select
              v-model:value="selectedCategory"
              placeholder="选择分类"
              @change="handleCategoryChange"
              allow-clear
            >
              <a-select-option value="">全部分类</a-select-option>
              <a-select-option value="图片文件">图片文件</a-select-option>
              <a-select-option value="视频文件">视频文件</a-select-option>
              <a-select-option value="文档文件">文档文件</a-select-option>
              <a-select-option value="音频文件">音频文件</a-select-option>
              <a-select-option value="压缩文件">压缩文件</a-select-option>
              <a-select-option value="其他文件">其他文件</a-select-option>
            </a-select>
          </a-col>
          <a-col :span="4">
            <a-select
              v-model:value="selectedStatus"
              placeholder="选择状态"
              @change="handleStatusChange"
              allow-clear
            >
              <a-select-option value="">全部状态</a-select-option>
              <a-select-option value="active">正常</a-select-option>
              <a-select-option value="disabled">禁用</a-select-option>
            </a-select>
          </a-col>
        </a-row>
      </div>

      <!-- 统计信息 -->
      <div class="stats-section" style="margin-bottom: 16px;">
        <a-row :gutter="16">
          <a-col :span="6">
            <a-statistic title="总文件数" :value="stats.total_files || 0" />
          </a-col>
          <a-col :span="6">
            <a-statistic title="总大小" :value="formatFileSize(stats.total_size || 0)" />
          </a-col>
          <a-col :span="6">
            <a-statistic title="平均大小" :value="formatFileSize(stats.avg_size || 0)" />
          </a-col>
          <a-col :span="6">
            <a-statistic title="总下载次数" :value="stats.total_downloads || 0" />
          </a-col>
        </a-row>
      </div>

      <!-- 文件列表表格 -->
      <a-table
        :columns="columns"
        :data-source="fileList"
        :loading="loading"
        row-key="id"
        :pagination="pagination"
        @change="handleTableChange"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'fileName'">
            <div class="file-name-cell">
              <file-outlined v-if="isImage(record.fileType)" style="color: #1890ff; margin-right: 8px;" />
              <video-camera-outlined v-else-if="isVideo(record.fileType)" style="color: #52c41a; margin-right: 8px;" />
              <file-text-outlined v-else-if="isDocument(record.fileType)" style="color: #fa8c16; margin-right: 8px;" />
              <sound-outlined v-else-if="isAudio(record.fileType)" style="color: #722ed1; margin-right: 8px;" />
              <file-zip-outlined v-else-if="isArchive(record.fileType)" style="color: #eb2f96; margin-right: 8px;" />
              <file-outlined v-else style="color: #8c8c8c; margin-right: 8px;" />
              <span>{{ record.fileName }}</span>
            </div>
          </template>
          
          <template v-else-if="column.key === 'fileSize'">
            {{ formatFileSize(record.fileSize) }}
          </template>
          
          <template v-else-if="column.key === 'category'">
            <a-tag :color="getCategoryColor(record.category)">{{ record.category }}</a-tag>
          </template>
          
          <template v-else-if="column.key === 'status'">
            <a-tag :color="record.status === 'active' ? 'green' : 'red'">
              {{ record.status === 'active' ? '正常' : '禁用' }}
            </a-tag>
          </template>
          
          <template v-else-if="column.key === 'uploadTime'">
            {{ formatDateTime(record.uploadTime) }}
          </template>
          
          <template v-else-if="column.key === 'action'">
            <a-space>
              <a-button type="link" size="small" @click="viewFile(record)">
                <eye-outlined /> 查看
              </a-button>
              <a-button type="link" size="small" @click="downloadFile(record)">
                <download-outlined /> 下载
              </a-button>
              <a-button type="link" size="small" @click="editFile(record)">
                <edit-outlined /> 编辑
              </a-button>
              <a-popconfirm
                title="确定要删除这个文件吗？"
                @confirm="deleteFile(record)"
              >
                <a-button type="link" size="small" danger>
                  <delete-outlined /> 删除
                </a-button>
              </a-popconfirm>
            </a-space>
          </template>
        </template>
      </a-table>

      <!-- 上传文件弹窗 -->
      <a-modal
        v-model:open="showUploadModal"
        title="上传文件"
        :footer="null"
        @cancel="resetUploadForm"
        :width="600"
      >
        <a-form :model="uploadForm" :label-col="{span: 6}" :wrapper-col="{span: 16}">
          <a-form-item label="选择文件" required>
            <a-upload
              v-model:file-list="uploadForm.fileList"
              :before-upload="beforeUpload"
              :multiple="false"
              :show-upload-list="true"
            >
              <a-button>
                <upload-outlined /> 选择文件
              </a-button>
            </a-upload>
          </a-form-item>
          
          <a-form-item label="上传人ID" required>
            <a-input v-model:value="uploadForm.uploaderId" placeholder="请输入上传人ID" />
          </a-form-item>
          
          <a-form-item label="上传人姓名" required>
            <a-input v-model:value="uploadForm.uploaderName" placeholder="请输入上传人姓名" />
          </a-form-item>
          
          <a-form-item label="文件描述">
            <a-textarea
              v-model:value="uploadForm.description"
              placeholder="请输入文件描述"
              :rows="3"
            />
          </a-form-item>
          
          <a-form-item :wrapper-col="{span: 16, offset: 6}">
            <a-button type="primary" @click="handleUpload" :loading="uploading">
              上传文件
            </a-button>
            <a-button style="margin-left: 8px;" @click="resetUploadForm">
              取消
            </a-button>
          </a-form-item>
        </a-form>
      </a-modal>

      <!-- 编辑文件弹窗 -->
      <a-modal
        v-model:open="showEditModal"
        title="编辑文件信息"
        :footer="null"
        @cancel="resetEditForm"
        :width="600"
      >
        <a-form :model="editForm" :label-col="{span: 6}" :wrapper-col="{span: 16}">
          <a-form-item label="文件名">
            <a-input v-model:value="editForm.fileName" disabled />
          </a-form-item>
          
          <a-form-item label="文件描述">
            <a-textarea
              v-model:value="editForm.description"
              placeholder="请输入文件描述"
              :rows="3"
            />
          </a-form-item>
          
          <a-form-item label="文件状态">
            <a-select v-model:value="editForm.status">
              <a-select-option value="active">正常</a-select-option>
              <a-select-option value="disabled">禁用</a-select-option>
            </a-select>
          </a-form-item>
          
          <a-form-item :wrapper-col="{span: 16, offset: 6}">
            <a-button type="primary" @click="handleEdit" :loading="editing">
              保存
            </a-button>
            <a-button style="margin-left: 8px;" @click="resetEditForm">
              取消
            </a-button>
          </a-form-item>
        </a-form>
      </a-modal>
    </a-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, reactive } from 'vue'
import { message } from 'ant-design-vue'
import {
  UploadOutlined,
  ReloadOutlined,
  FileOutlined,
  VideoCameraOutlined,
  FileTextOutlined,
  SoundOutlined,
  FileZipOutlined,
  EyeOutlined,
  DownloadOutlined,
  EditOutlined,
  DeleteOutlined
} from '@ant-design/icons-vue'
import dayjs from 'dayjs'
import axios from 'axios'

// 接口定义
interface FileResource {
  id: number
  fileName: string
  filePath: string
  fileType: string
  fileExtension: string
  fileSize: number
  uploaderId: string
  uploaderName: string
  uploadTime: string
  description: string
  category: string
  downloadCount: number
  viewCount: number
  status: string
}

// 响应式数据
const fileList = ref<FileResource[]>([])
const loading = ref(false)
const uploading = ref(false)
const editing = ref(false)
const showUploadModal = ref(false)
const showEditModal = ref(false)
const searchKeyword = ref('')
const selectedCategory = ref('')
const selectedStatus = ref('')
const stats = ref<any>({})

// 分页配置
const pagination = reactive({
  current: 1,
  pageSize: 10,
  total: 0,
  showSizeChanger: true,
  showQuickJumper: true,
  showTotal: (total: number) => `共 ${total} 条记录`
})

// 上传表单
const uploadForm = reactive({
  fileList: [],
  uploaderId: '',
  uploaderName: '',
  description: ''
})

// 编辑表单
const editForm = reactive({
  id: 0,
  fileName: '',
  description: '',
  status: 'active'
})

// 表格列定义
const columns = [
  {
    title: '文件名',
    dataIndex: 'fileName',
    key: 'fileName',
    width: 200
  },
  {
    title: '文件大小',
    dataIndex: 'fileSize',
    key: 'fileSize',
    width: 100
  },
  {
    title: '分类',
    dataIndex: 'category',
    key: 'category',
    width: 100
  },
  {
    title: '上传人',
    dataIndex: 'uploaderName',
    key: 'uploaderName',
    width: 100
  },
  {
    title: '下载次数',
    dataIndex: 'downloadCount',
    key: 'downloadCount',
    width: 100
  },
  {
    title: '查看次数',
    dataIndex: 'viewCount',
    key: 'viewCount',
    width: 100
  },
  {
    title: '状态',
    dataIndex: 'status',
    key: 'status',
    width: 80
  },
  {
    title: '上传时间',
    dataIndex: 'uploadTime',
    key: 'uploadTime',
    width: 160
  },
  {
    title: '操作',
    key: 'action',
    width: 200,
    fixed: 'right' as const
  }
]

// 方法定义
const fetchFileList = async () => {
  loading.value = true
  try {
    const params: any = {
      page: pagination.current,
      size: pagination.pageSize
    }
    
    if (searchKeyword.value) {
      params.keyword = searchKeyword.value
    }
    
    const response = await axios.get('/api/file/list', { params })
    if (response.data.code === 200) {
      fileList.value = response.data.data
      pagination.total = response.data.total || fileList.value.length
    } else {
      message.error(response.data.msg || '获取文件列表失败')
    }
  } catch (error) {
    message.error('获取文件列表失败')
  } finally {
    loading.value = false
  }
}

const fetchStats = async () => {
  try {
    const response = await axios.get('/api/file/stats')
    if (response.data.code === 200) {
      stats.value = response.data.data
    }
  } catch (error) {
    console.error('获取统计信息失败:', error)
  }
}

const refreshData = () => {
  fetchFileList()
  fetchStats()
}

const handleSearch = () => {
  pagination.current = 1
  fetchFileList()
}

const handleCategoryChange = () => {
  pagination.current = 1
  fetchFileList()
}

const handleStatusChange = () => {
  pagination.current = 1
  fetchFileList()
}

const handleTableChange = (pag: any) => {
  pagination.current = pag.current
  pagination.pageSize = pag.pageSize
  fetchFileList()
}

const beforeUpload = (file: File) => {
  const isLt100M = file.size / 1024 / 1024 < 100
  if (!isLt100M) {
    message.error('文件大小不能超过100MB!')
    return false
  }
  return false // 阻止自动上传
}

const handleUpload = async () => {
  if (!uploadForm.fileList.length) {
    message.error('请选择要上传的文件')
    return
  }
  
  if (!uploadForm.uploaderId || !uploadForm.uploaderName) {
    message.error('请填写上传人信息')
    return
  }
  
  uploading.value = true
  try {
    const formData = new FormData()
    formData.append('file', uploadForm.fileList[0].originFileObj)
    formData.append('uploaderId', uploadForm.uploaderId)
    formData.append('uploaderName', uploadForm.uploaderName)
    formData.append('description', uploadForm.description)
    
    const response = await axios.post('/api/file/upload', formData, {
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
    
    if (response.data.code === 200) {
      message.success('文件上传成功')
      resetUploadForm()
      refreshData()
    } else {
      message.error(response.data.msg || '文件上传失败')
    }
  } catch (error) {
    message.error('文件上传失败')
  } finally {
    uploading.value = false
  }
}

const resetUploadForm = () => {
  uploadForm.fileList = []
  uploadForm.uploaderId = ''
  uploadForm.uploaderName = ''
  uploadForm.description = ''
  showUploadModal.value = false
}

const viewFile = (record: any) => {
  // 实现文件预览逻辑
  message.info('文件预览功能待实现')
}

const downloadFile = async (record: any) => {
  try {
    const response = await axios.get(`/api/file/download/${record.id}`, {
      responseType: 'blob'
    })
    
    const url = window.URL.createObjectURL(new Blob([response.data]))
    const link = document.createElement('a')
    link.href = url
    link.setAttribute('download', record.fileName)
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
    window.URL.revokeObjectURL(url)
    
    message.success('文件下载成功')
  } catch (error) {
    message.error('文件下载失败')
  }
}

const editFile = (record: any) => {
  editForm.id = record.id
  editForm.fileName = record.fileName
  editForm.description = record.description || ''
  editForm.status = record.status
  showEditModal.value = true
}

const handleEdit = async () => {
  editing.value = true
  try {
    const response = await axios.put(`/api/file/${editForm.id}`, {
      description: editForm.description,
      status: editForm.status
    })
    
    if (response.data.code === 200) {
      message.success('文件信息更新成功')
      resetEditForm()
      refreshData()
    } else {
      message.error(response.data.msg || '文件信息更新失败')
    }
  } catch (error) {
    message.error('文件信息更新失败')
  } finally {
    editing.value = false
  }
}

const resetEditForm = () => {
  editForm.id = 0
  editForm.fileName = ''
  editForm.description = ''
  editForm.status = 'active'
  showEditModal.value = false
}

const deleteFile = async (record: any) => {
  try {
    const response = await axios.delete(`/api/file/${record.id}`)
    if (response.data.code === 200) {
      message.success('文件删除成功')
      refreshData()
    } else {
      message.error(response.data.msg || '文件删除失败')
    }
  } catch (error) {
    message.error('文件删除失败')
  }
}

// 工具方法
const formatFileSize = (bytes: number) => {
  if (bytes === 0) return '0 B'
  const k = 1024
  const sizes = ['B', 'KB', 'MB', 'GB']
  const i = Math.floor(Math.log(bytes) / Math.log(k))
  return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
}

const formatDateTime = (dateTime: string) => {
  return dayjs(dateTime).format('YYYY-MM-DD HH:mm:ss')
}

const getCategoryColor = (category: string) => {
  const colors: { [key: string]: string } = {
    '图片文件': 'blue',
    '视频文件': 'green',
    '文档文件': 'orange',
    '音频文件': 'purple',
    '压缩文件': 'pink',
    '其他文件': 'default'
  }
  return colors[category] || 'default'
}

const isImage = (fileType: string) => fileType.startsWith('image/')
const isVideo = (fileType: string) => fileType.startsWith('video/')
const isDocument = (fileType: string) => fileType.includes('pdf') || fileType.includes('word') || fileType.includes('text')
const isAudio = (fileType: string) => fileType.startsWith('audio/')
const isArchive = (fileType: string) => fileType.includes('zip') || fileType.includes('rar')

// 生命周期
onMounted(() => {
  fetchFileList()
  fetchStats()
})
</script>

<style scoped>
.file-resource-management {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.button-group {
  display: flex;
  align-items: center;
}

.search-section {
  background: #fafafa;
  padding: 16px;
  border-radius: 6px;
}

.stats-section {
  background: #f0f8ff;
  padding: 16px;
  border-radius: 6px;
}

.file-name-cell {
  display: flex;
  align-items: center;
}

:deep(.ant-table-thead .ant-table-cell) {
  white-space: nowrap !important;
}

:deep(.ant-table-tbody .ant-table-cell) {
  white-space: normal !important;
  word-break: break-all;
  vertical-align: middle !important;
}
</style> 