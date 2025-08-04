<template>
  <div>
    <div style="display: flex; gap: 16px; margin-bottom: 20px;">
      <button
        :class="['tab-btn', { active: currentTab === 'meta' }]"
        @click="currentTab = 'meta'"
      >公共数据库元数据</button>
      <button
        :class="['tab-btn', { active: currentTab === 'applyList' }]"
        @click="currentTab = 'applyList'"
      >查看申请列表</button>
    </div>
    <div v-if="currentTab === 'meta'">
      <h2>公共数据库元数据</h2>
      <div style="margin-bottom: 16px; display: flex; align-items: center; gap: 16px;">
        <a-select
          v-model:value="selectedSchema"
          allow-clear
          placeholder="请选择库名进行筛选"
          style="width: 300px"
        >
          <a-select-option v-for="schema in allSchemas" :key="schema" :value="schema">
            {{ schema }}
          </a-select-option>
        </a-select>
        <a-button
          type="primary"
          :disabled="!selectedRowKeys.length"
          @click="handleBatchApply"
        >批量申请查看</a-button>
      </div>
      <a-table
        :columns="columns"
        :data-source="pagedData"
        row-key="tableName"
        :pagination="{
          ...pagination,
          total: filteredData.length
        }"
        :row-selection="rowSelection"
      />
      <a-modal
        v-model:open="applyModalVisible"
        title="申请查看数据库表"
        :centered="true"
        @ok="handleApplyOk"
        @cancel="handleApplyCancel"
      >
        <a-form>
          <a-form-item label="表名">
            <a-input :value="applyTable?.tableName" disabled />
          </a-form-item>
          <a-form-item label="申请理由" required>
            <a-textarea v-model:value="applyReason" :auto-size="{ minRows: 3, maxRows: 5 }" placeholder="请输入申请理由" />
          </a-form-item>
          <a-form-item label="申请人ID" required>
            <a-input v-model:value="applyUserType" placeholder="请输入申请人ID" />
          </a-form-item>
        </a-form>
      </a-modal>
      <a-modal
        v-model:open="batchApplyModalVisible"
        title="批量申请查看数据库表"
        :centered="true"
        @ok="handleBatchApplyOk"
        @cancel="batchApplyModalVisible = false"
      >
        <div>已选表：{{ selectedRowKeys.join(', ') }}</div>
        <a-form>
          <a-form-item label="申请理由">
            <a-textarea v-model:value="batchApplyReason" :auto-size="{ minRows: 3, maxRows: 5 }" placeholder="请输入申请理由" />
          </a-form-item>
        </a-form>
      </a-modal>
    </div>
    <div v-if="currentTab === 'applyList'">
      <h2>公共数据库查看申请列表</h2>
      <!-- 这里写你的申请列表表格，示例： -->
      <a-table
        :columns="applyColumns"
        :data-source="applyList"
        row-key="id"
        :pagination="false"
      />
    </div>
    <a-modal
      v-model:open="viewTableModalVisible"
      :title="`查看表：${viewTableName}`"
      :centered="true"
      width="80vw"
      @cancel="viewTableModalVisible = false"
      :footer="null"
    >
      <a-table
        :columns="viewTableColumns"
        :data-source="viewTableData"
        row-key="columnName"
        :pagination="false"
        bordered
        size="small"
        v-if="viewTableColumns.length"
      />
      <div v-else>暂无数据</div>
    </a-modal>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted, computed, watch, h } from 'vue'
import { message, Modal } from 'ant-design-vue'
import TeacherDao from '@/daos/teacher_dao'
import dayjs from 'dayjs'
import { submitPublicDbCheckApply, listPublicDbCheckApply, getColumnMetaByTable, cancelPublicDbCheckApply } from '@/daos/teacher_dao'
import axios from 'axios'

const teacherDao = new TeacherDao()

const accessToken = ((window as any).g_accessToken || '').toString()

const columns = [
  { title: '库名', dataIndex: 'tableSchema', key: 'tableSchema' },
  { title: '表名', dataIndex: 'tableName', key: 'tableName' },
  { title: '类型', dataIndex: 'tableType', key: 'tableType' },
  { title: '注释', dataIndex: 'tableComment', key: 'tableComment' },
  {
    title: '创建时间',
    dataIndex: 'createTime',
    key: 'createTime',
    customRender: ({ text }) => text ? dayjs(Number(text)).format('YYYY-MM-DD HH:mm:ss') : ''
  },
  {
    title: '更新时间',
    dataIndex: 'updateTime',
    key: 'updateTime',
    customRender: ({ text }) => text ? dayjs(Number(text)).format('YYYY-MM-DD HH:mm:ss') : ''
  },
  {
    title: '操作',
    key: 'action',
    width: 200,
    customRender: ({ record }) => {
      const alreadyApplied = applyList.value.some(
        (item) => item.applyTablename === record.tableName
      )
      if (alreadyApplied) {
        return h(
          'a-button',
          {
            type: 'primary',
            size: 'small',
            style: {
              backgroundColor: '#ff4d4f',
              borderColor: '#ff4d4f',
              color: '#fff',
              borderRadius: '6px',
              minWidth: '90px',
              fontWeight: 600,
              display: 'flex',
              alignItems: 'center',
              justifyContent: 'center'
            },
            onClick: () => handleCancelApply(record)
          },
          { default: () => '取消申请' }
        )
      } else {
      return h(
        'a-button',
        {
          type: 'primary',
          size: 'small',
          style: {
              backgroundColor: '#52c41a',
              borderColor: '#52c41a',
            color: '#fff',
            borderRadius: '6px',
            minWidth: '90px',
            fontWeight: 600,
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center'
          },
          onClick: () => showApplyModal(record)
        },
          { default: () => '申请查看' }
      )
      }
    }
  }
]

const data = ref<any[]>([])
const selectedSchema = ref<string | null>(null)
const applyModalVisible = ref(false)
const applyReason = ref('')
const applyTable = ref<any>(null) // 当前申请的表
const currentTab = ref('meta') // 'meta'：元数据，'applyList'：申请列表
const applyList = ref<any[]>([]) // 这里存放申请记录
const applyColumns = [
  { title: '表名', dataIndex: 'applyTablename', key: 'applyTablename' },
  { title: '理由', dataIndex: 'reason', key: 'reason' },
  { title: '申请人ID', dataIndex: 'applicantType', key: 'applicantType' },
  { title: '申请时间', dataIndex: 'createdAt', key: 'createdAt' },
  {
    title: '状态',
    dataIndex: 'status',
    key: 'status',
    customRender: ({ text }) => {
      let color = ''
      if (text === '已通过') color = '#52c41a'   // 绿色
      else if (text === '未审核') color = '#ff4d4f' // 红色
      return h('span', { style: { color: color || 'inherit', fontWeight: 600 } }, text)
    }
  },
  {
    title: '操作',
    key: 'action',
    width: 100,
    customRender: ({ record }) => {
      if (record.status === '已通过') {
        return h(
          'a-button',
          {
            type: 'link',
            style: {
              color: '#1677ff',
              fontWeight: 600,
              padding: 0,
              minWidth: '40px',
              background: 'none',
              border: 'none',
              boxShadow: 'none',
            },
            onClick: () => handleViewTable(record),
          },
          { default: () => '查看' }
        )
      } else {
      return null
      }
    }
  }
]

const viewTableModalVisible = ref(false)
const viewTableData = ref<any[]>([])
const viewTableColumns = ref<any[]>([])
const viewTableName = ref('')

const allSchemas = computed(() => {
  return Array.from(new Set(data.value.map(item => item.tableSchema)))
})

const filteredData = computed(() => {
  if (!selectedSchema.value) return data.value
  return data.value.filter(item => item.tableSchema === selectedSchema.value)
})

const pagedData = computed(() => {
  const start = (pagination.value.current - 1) * pagination.value.pageSize
  const end = start + pagination.value.pageSize
  return filteredData.value.slice(start, end)
})

const pagination = ref({
  pageSize: 10,
  current: 1,
  showSizeChanger: true,
  pageSizeOptions: ['5', '10', '20', '50'],
  showTotal: (total: number) => `共 ${total} 条`,
  showQuickJumper: true,
  onChange: (page: number, pageSize: number) => {
    pagination.value.current = page
    pagination.value.pageSize = pageSize
  },
  onShowSizeChange: (current: number, size: number) => {
    pagination.value.current = 1
    pagination.value.pageSize = size
  }
})

const fetchData = async () => {
  try {
    const result = await teacherDao.listPublicDbApplies()
    if (result.data && result.data.data) {
      data.value = result.data.data
    }
  } catch (e) {
    message.error('获取公共数据库元数据失败')
  }
}

const applyUserType = ref('')

const showApplyModal = (record: any) => {
  // 判断是否已申请
  const alreadyApplied = applyList.value.some(
    (item) => item.applyTablename === record.tableName
  )
  if (alreadyApplied) {
    message.warning('该表已申请过，不能重复申请')
    return
  }
  applyTable.value = record
  applyReason.value = ''
  applyUserType.value = accessToken
  applyModalVisible.value = true
}

const handleApplyOk = async () => {
  if (!applyReason.value.trim()) {
    message.error('申请理由不能为空')
    return
  }
  if (!applyUserType.value.trim()) {
    message.error('申请人不能为空')
    return
  }
  try {
    const res = await submitPublicDbCheckApply({
      reason: applyReason.value,
      apply_tablename: applyTable.value.tableName,
      status: '未审核',
      applicant_type: applyUserType.value,
      created_at: dayjs().format('YYYY-MM-DD HH:mm:ss')
    })
    if (res.data && res.data.code === 200) {
      message.success('申请已提交')
      applyModalVisible.value = false
      fetchApplyList()
    } else {
      message.error(res.data?.msg || '申请失败')
    }
  } catch (e) {
    message.error('网络错误，申请失败')
  }
}

const handleApplyCancel = () => {
  applyModalVisible.value = false
}

watch(selectedSchema, () => {
  pagination.value.current = 1
})

const fetchApplyList = async () => {
  try {
    const res = await listPublicDbCheckApply()
    if (res.data && res.data.data) {
      console.log('accessToken:', accessToken)
      console.log('applyList原始数据:', res.data.data)
      applyList.value = res.data.data.filter(item => String(item.applicantType) === String(accessToken))
    }
  } catch (e) {
    message.error('获取申请列表失败')
  }
}

watch(currentTab, (val) => {
  if (val === 'applyList') {
    fetchApplyList()
  }
})

// 查看按钮事件处理函数
const handleViewTable = async (record: any) => {
  viewTableName.value = record.applyTablename // 表名
  viewTableModalVisible.value = true
  viewTableColumns.value = []
  viewTableData.value = []

  try {
    const res = await getColumnMetaByTable(record.applyTablename)
    // 假设后端返回 { code: 200, data: [...] }
    if (res.data && res.data.data) {
      // 1. 生成表头
      viewTableColumns.value = [
        { title: '数据库名', dataIndex: 'TABLE_SCHEMA', key: 'TABLE_SCHEMA' },
        { title: '字段名', dataIndex: 'COLUMN_NAME', key: 'COLUMN_NAME' },
        { title: '类型', dataIndex: 'COLUMN_TYPE', key: 'COLUMN_TYPE' },
        { title: '是否可空', dataIndex: 'IS_NULLABLE', key: 'IS_NULLABLE' },
        { title: '默认值', dataIndex: 'COLUMN_DEFAULT', key: 'COLUMN_DEFAULT' },
        { title: '注释', dataIndex: 'COLUMN_COMMENT', key: 'COLUMN_COMMENT' }
      ]
      // 2. 赋值数据
      viewTableData.value = res.data.data
    } else {
      viewTableColumns.value = []
      viewTableData.value = []
      message.info('该表暂无字段元数据')
    }
  } catch (e) {
    viewTableColumns.value = []
    viewTableData.value = []
    message.error('获取表字段信息失败')
  }
}

const handleCancelApply = async (record: any) => {
  const tableName = record.tableName
  try {
    const res = await cancelPublicDbCheckApply(tableName)
    if (res.data && res.data.code === 200) {
      message.success('已取消申请')
      // 1. 移除 applyList 中对应项
      applyList.value = applyList.value.filter(item => item.applyTablename !== tableName)
      // 2. 如果当前在"查看申请列表"tab，刷新主表按钮状态
      if (currentTab.value === 'applyList') {
        // 触发 meta 页的按钮刷新（响应式已自动）
      }
    } else {
      message.error(res.data?.msg || '取消失败')
    }
  } catch (e) {
    message.error('网络错误，取消失败')
  }
}

const selectedRowKeys = ref<string[]>([])
const batchApplyModalVisible = ref(false)
const batchApplyReason = ref('')

const rowSelection = computed(() => ({
  selectedRowKeys: selectedRowKeys.value,
  onChange: (keys: string[]) => {
    selectedRowKeys.value = keys
  },
  getCheckboxProps: (record: any) => ({
    disabled: applyList.value.some(item => item.applyTablename === record.tableName)
  })
}))

const handleBatchApply = () => {
  batchApplyReason.value = ''
  batchApplyModalVisible.value = true
}

const handleBatchApplyOk = async () => {
  if (!batchApplyReason.value.trim()) {
    message.error('申请理由不能为空')
    return
  }
  const tables = selectedRowKeys.value
  let successCount = 0
  const userType = 'student' // 或 'teacher'，实际可从登录信息获取
  for (const tableName of tables) {
    try {
      const res = await submitPublicDbCheckApply({
        reason: batchApplyReason.value,
        apply_tablename: tableName,
        status: '未审核',
        applicant_type: userType,
        created_at: dayjs().format('YYYY-MM-DD HH:mm:ss')
      })
      if (res.data && res.data.code === 200) {
        successCount++
      }
    } catch (e) {}
  }
  if (successCount > 0) {
    message.success(`成功申请 ${successCount} 个表`)
    batchApplyModalVisible.value = false
    selectedRowKeys.value = []
    fetchApplyList()
  } else {
    message.error('批量申请失败')
  }
}

onMounted(() => {
  fetchData()
  fetchApplyList()
})
</script>

<style scoped>
.tab-btn {
  padding: 8px 20px;
  border: none;
  background: #f0f0f0;
  border-radius: 4px;
  cursor: pointer;
  font-size: 16px;
}
.tab-btn.active {
  background: #4384df;
  color: #fff;
  font-weight: bold;
}
</style>