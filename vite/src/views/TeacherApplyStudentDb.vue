<template>
  <div class="teacher-apply-student-db">
    <a-card>
      <template #title>
        <div class="card-header">
          <span>学生数据库申请管理</span>
          <div>
            <a-button type="primary" @click="refreshData">刷新</a-button>
            <a-button
              type="primary"
              :disabled="selectedRowKeys.length === 0"
              @click="batchAuthorize"
              style="margin-left: 8px;"
            >
              批量授权
            </a-button>
          </div>
        </div>
      </template>
      
      <a-table 
        :columns="columns" 
        :data-source="applications" 
        :loading="loading"
        row-key="id"
        :pagination="false"
        :row-selection="rowSelection"
        style="width: 100%;"
      />
      
      <div v-if="applications.length === 0 && !loading" class="empty-data">
        <a-empty description="暂无学生数据库申请" />
      </div>
    </a-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, h, computed } from 'vue'
import { message, Modal, Tooltip } from 'ant-design-vue'
import { listStudentApplications, authorizeStudentApplication } from '../daos/student_db_apply_dao'
import { CheckOutlined, CloseOutlined } from '@ant-design/icons-vue'
import dayjs from 'dayjs'

interface DatabaseApplication {
  id: number
  studentName: string
  databaseName: string
  reason: string
  applyTime: string
  status: string
}

const applications = ref<DatabaseApplication[]>([])
const loading = ref(false)
const authorizingId = ref<number | null>(null)
const selectedRowKeys = ref<number[]>([])
const selectedRows = ref<DatabaseApplication[]>([])

const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 60,
    customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text })
  },
  {
    title: '数据库名称',
    dataIndex: 'db_name',
    key: 'db_name',
    width: 160,
    customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text })
  },
  {
    title: '数据库描述',
    dataIndex: 'db_desc',
    key: 'db_desc',
    width: 180,
    customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text })
  },
  {
    title: '课程ID',
    dataIndex: 'course_id',
    key: 'course_id',
    width: 120,
    customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text })
  },
  {
    title: '数据库类型',
    dataIndex: 'db_type',
    key: 'db_type',
    width: 120,
    customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text })
  },
  {
    title: '申请理由',
    dataIndex: 'permission_reason',
    key: 'permission_reason',
    width: 200,
    customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text })
  },
  {
    title: '状态',
    dataIndex: 'status',
    key: 'status',
    width: 100,
    customRender: ({ text }) => {
      let color = ''
      if (text === '申请中') color = '#ff4d4f'      // 红色
      else if (text === '未审核') color = '#1890ff' // 蓝色
      else if (text === '已通过') color = '#52c41a' // 绿色
      return h('span', { style: { color: color || 'inherit', fontWeight: 600 } }, text)
    }
  },
  {
    title: '申请人ID',
    dataIndex: 'applicant_id',
    key: 'applicant_id',
    width: 120,
    customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text })
  },
  {
    title: '申请人类型',
    dataIndex: 'applicant_type',
    key: 'applicant_type',
    width: 120,
    customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text })
  },
  {
    title: '申请时间',
    dataIndex: 'created_at',
    key: 'created_at',
    width: 160,
    customRender: ({ text }) => text ? dayjs(Number(text)).format('YYYY-MM-DD HH:mm:ss') : ''
  },
  { 
    title: '操作',
    key: 'action',
    width: 180,
    customRender: ({ record }) => {
      const authorizeBtn = h(
        'a-button',
        {
          type: 'primary',
          size: 'small',
          style: {
            marginBottom: '12px',
            backgroundColor: '#52c41a',
            borderColor: '#52c41a',
            color: '#fff',
            borderRadius: '6px',
            minWidth: '90px',
            boxShadow: '0 2px 8px #e6f7e6',
            fontWeight: 600,
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center'
          },
          loading: authorizingId.value === record.id,
          onClick: () => authorize(record.id)
        },
        {
          default: () => [
            h(CheckOutlined, { style: { marginRight: '4px', fontSize: '15px' } }),
            '授权'
          ]
        }
      )
      if (record.status === '申请中') {
        return h('div', { style: { display: 'flex', flexDirection: 'column', gap: '12px', alignItems: 'flex-start' } }, [authorizeBtn])
      } else {
        return null
      }
    }
  }
]

const rowSelection = computed(() => ({
  selectedRowKeys: selectedRowKeys.value,
  onChange: (keys: number[], rows: DatabaseApplication[]) => {
    selectedRowKeys.value = keys
    selectedRows.value = rows
  },
  getCheckboxProps: (record: DatabaseApplication) => ({
    disabled: record.status !== '未通过', // 只允许未通过的可选
  }),
}))

const fetchApplications = async () => {
  loading.value = true
  try {
    const res = await listStudentApplications()
    console.log('后端返回数据:', res)
    if (res && res.data && res.data.code === 200) {
      applications.value = res.data.data || []
    } else {
      message.error(res?.data?.msg || '获取申请列表失败')
    }
  } catch (error) {
    console.error('获取申请列表失败:', error)
    message.error('获取申请列表失败')
  } finally {
    loading.value = false
  }
}

const authorize = (id: number) => {
  Modal.confirm({
    title: '确认授权',
    content: '确定要授权这个学生的数据库申请吗？',
    onOk: async () => {
      try {
        authorizingId.value = id
        const res = await authorizeStudentApplication(id, '未审核')
        if (res && res.data && res.data.code === 200) {
          message.success('授权成功')
          await fetchApplications()
        } else {
          message.error(res?.data?.msg || '授权失败')
        }
      } catch (error) {
        message.error('授权失败')
      } finally {
        authorizingId.value = null
      }
    }
  })
}

const refreshData = () => {
  fetchApplications()
}

const batchAuthorize = () => {
  Modal.confirm({
    title: '批量授权',
    content: `确定要授权选中的 ${selectedRowKeys.value.length} 个申请吗？`,
    onOk: async () => {
      try {
        loading.value = true
        for (const id of selectedRowKeys.value) {
          await authorizeStudentApplication(id, '未审核')
        }
        message.success('批量授权成功')
        await fetchApplications()
        selectedRowKeys.value = []
      } catch (e) {
        message.error('批量授权失败')
      } finally {
        loading.value = false
      }
    }
  })
}

const batchReject = () => {
  Modal.confirm({
    title: '批量拒绝',
    content: `确定要拒绝选中的 ${selectedRowKeys.value.length} 个申请吗？`,
    onOk: async () => {
      try {
        loading.value = true
        for (const id of selectedRowKeys.value) {
          await authorizeStudentApplication(id, '未通过')
        }
        message.success('批量拒绝成功')
        await fetchApplications()
        selectedRowKeys.value = []
      } catch (e) {
        message.error('批量拒绝失败')
      } finally {
        loading.value = false
      }
    }
  })
}

onMounted(() => {
  fetchApplications()
})
</script>

<style scoped>
.teacher-apply-student-db {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-header > div {
  display: flex;
  align-items: center;
}

.empty-data {
  text-align: center;
  padding: 40px 0;
}

/* 表格单元格内容垂直居中、同行显示、超出省略 */
:deep(.ant-table-thead .ant-table-cell) {
  white-space: nowrap !important;
}

:deep(.ant-table-tbody .ant-table-cell) {
  white-space: normal !important;
  word-break: break-all;
  vertical-align: middle !important;
  font-size: 15px;
  padding-top: 10px;
  padding-bottom: 10px;
}

:deep(.ant-btn) {
  transition: box-shadow 0.2s;
}
:deep(.ant-btn:hover) {
  box-shadow: 0 4px 16px #e6f7e6;
}
</style> 