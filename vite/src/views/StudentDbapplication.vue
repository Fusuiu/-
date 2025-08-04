<template>
  <div class="student-db-application">
    <a-card>
      <template #title>
        <div class="card-header">
          <span>我的自建数据库申请</span>
          <div class="button-group">
            <a-button type="primary" @click="refreshData" style="margin-left: 8px;">刷新</a-button>
            <a-button type="primary" @click="openModal" style="margin-left: 8px;">申请</a-button>
          </div>
        </div>
      </template>
      <!-- 弹窗表单 -->
      <a-modal v-model:open="showModal" title="提交自建数据库申请" :footer="null" @cancel="resetForm" :width="700">
        <a-form :model="form" :label-col="{span: 6}" :wrapper-col="{span: 16}" @submit.prevent="onSubmit">
          <a-row :gutter="16" style="margin-bottom: 24px;">
            <a-col :span="24">
              <a-form-item label="数据库名称">
                <span style="display: inline-block; min-height: 32px; line-height: 32px; font-size: 16px; color: #222; background: #f5f5f5; border-radius: 4px; padding: 0 12px;">
                  {{ form.db_name || '请先选择课程和填写申请人ID' }}
                </span>
              </a-form-item>
            </a-col>
          </a-row>
          <a-row :gutter="16" style="margin-bottom: 24px;">
            <a-col :span="24">
              <a-form-item label="课程" required>
                <a-select v-model:value="form.course_id" placeholder="请选择课程">
                  <a-select-option value="概率论与数理统计">概率论与数理统计</a-select-option>
                  <a-select-option value="中国近现代史纲要">中国近现代史纲要</a-select-option>
                  <a-select-option value="形势与政策（二）">形势与政策（二）</a-select-option>
                  <a-select-option value="社会主义发展史">社会主义发展史</a-select-option>
                  <a-select-option value="国家安全教育">国家安全教育</a-select-option>
                  <a-select-option value="大学生心理健康教育">大学生心理健康教育</a-select-option>
                  <a-select-option value="插画艺术鉴析">插画艺术鉴析</a-select-option>
                  <a-select-option value="高等数学">高等数学</a-select-option>
                  <a-select-option value="军事理论">军事理论</a-select-option>
                  <a-select-option value="军事实践">军事实践</a-select-option>
                  <a-select-option value="高数英语（二）">高数英语（二）</a-select-option>
                  <a-select-option value="技术文档编辑与版本管理">技术文档编辑与版本管理</a-select-option>
                  <a-select-option value="Java面向对象程序设计">Java面向对象程序设计</a-select-option>
                  <a-select-option value="C++程序设计">C++程序设计</a-select-option>
                  <a-select-option value="编程技能强化">编程技能强化</a-select-option>
                  <a-select-option value="体育（二）">体育（二）</a-select-option>
                  <a-select-option value="（中国大学MOOC）大学生">（中国大学MOOC）大学生</a-select-option>
                  <a-select-option value="（中国大学MOOC）创业人生">（中国大学MOOC）创业人生</a-select-option>
                  <a-select-option value="（中国大学MOOC）职场">（中国大学MOOC）职场</a-select-option>
                  <a-select-option value="（中国大学MOOC）经典导读">（中国大学MOOC）经典导读</a-select-option>
                  <a-select-option value="大学英语（二）">大学英语（二）</a-select-option>
                  <a-select-option value="高等数学（二）">高等数学（二）</a-select-option>
                  <a-select-option value="数据结构编程基础">数据结构编程基础</a-select-option>
                </a-select>
              </a-form-item>
            </a-col>
          </a-row>
          <a-row :gutter="16" style="margin-bottom: 24px;">
            <a-col :span="24">
              <a-form-item label="数据库类型" required>
                <a-select v-model:value="form.db_type" placeholder="请选择数据库类型">
                  <a-select-option value="MySQL">MySQL</a-select-option>
                  <a-select-option value="PostgreSQL">PostgreSQL</a-select-option>
                  <a-select-option value="SQLServer">SQLServer</a-select-option>
                  <a-select-option value="Oracle">Oracle</a-select-option>
                </a-select>
              </a-form-item>
            </a-col>
          </a-row>
          <a-row :gutter="16" style="margin-bottom: 24px;">
            <a-col :span="24">
              <a-form-item label="申请人ID" required>
                <a-input v-model:value="form.applicant_id" placeholder="请输入申请人ID" />
              </a-form-item>
            </a-col>
          </a-row>
          <a-row :gutter="16" style="margin-bottom: 24px;">
            <a-col :span="24">
              <a-form-item label="数据库描述">
                <a-input v-model:value="form.db_desc" placeholder="请输入数据库描述" />
              </a-form-item>
            </a-col>
          </a-row>
          <a-row :gutter="16" style="margin-bottom: 24px;">
            <a-col :span="24">
              <a-form-item label="申请理由">
                <a-input v-model:value="form.permission_reason" placeholder="请输入申请理由" />
              </a-form-item>
            </a-col>
          </a-row>
          <a-row :gutter="16" style="margin-bottom: 24px;">
            <a-col :span="24" style="display: flex; align-items: center; justify-content: center;">
              <a-form-item>
                <a-button type="primary" html-type="submit" :loading="submitting">提交申请</a-button>
              </a-form-item>
            </a-col>
          </a-row>
        </a-form>
      </a-modal>
      <!-- 表格 -->
      <a-table
        :columns="columns"
        :data-source="applications"
        row-key="id"
        bordered
        :loading="loading"
        style="margin-top: 0"
        :pagination="{ pageSize: 10, showQuickJumper: true }"
      />
      <div v-if="applications.length === 0 && !loading" class="empty-data">
        <a-empty description="暂无自建数据库申请" />
      </div>
    </a-card>
    <a-modal v-model:open="showUserPasswordModal" title="数据库账号信息" :footer="null" @cancel="showUserPasswordModal = false">
      <div v-if="userPasswordInfo">
        <p><b>数据库名：</b>{{ userPasswordInfo.databaseName }}</p>
        <p><b>账号：</b>{{ userPasswordInfo.username }}</p>
        <p><b>密码：</b>{{ userPasswordInfo.password }}</p>
      </div>
      <div v-else>
        <a-empty description="暂无信息" />
      </div>
    </a-modal>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, h, watch } from 'vue'
import { message, Tooltip } from 'ant-design-vue'
import { listStudentApplications, submitStudentDatabaseApplication, getUserPasswordByDatabaseName } from '../daos/student_db_apply_dao'
import { deleteTeacherDatabaseApplication } from '../daos/teacher_dao'
import dayjs from 'dayjs'
import pinyin from 'js-pinyin'

interface DatabaseApplication {
  id: number
  db_name: string
  db_desc: string
  course_id: string
  db_type: string
  permission_reason: string
  status: string
  applicant_id: string
  applicant_type: string
  created_at: string
}

const applications = ref<DatabaseApplication[]>([])
const loading = ref(false)
const form = ref({
  db_name: '',
  db_desc: '',
  course_id: '',
  db_type: '',
  permission_reason: '',
  applicant_id: '',
  applicant_type: 'student'
})
const submitting = ref(false)
const showModal = ref(false)
const showUserPasswordModal = ref(false)
const userPasswordInfo = ref<{ username: string, password: string, databaseName: string } | null>(null)
const accessToken = ((window as any).g_accessToken || '').toString()

const columns = [
  { title: '数据库名称', dataIndex: 'db_name', key: 'db_name', width: 160 },
  { title: '课程', dataIndex: 'course_id', key: 'course_id', width: 120 },
  { title: '数据库类型', dataIndex: 'db_type', key: 'db_type', width: 120, customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text }) },
  { title: '申请人ID', dataIndex: 'applicant_id', key: 'applicant_id', width: 120, customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text }) },
  { title: '状态', dataIndex: 'status', key: 'status', width: 100, customRender: ({ text }) => {
    let color = ''
    if (text === '未审核') color = '#1890ff'
    else if (text === '已通过') color = '#52c41a'
    else if (text === '申请中') color = '#ff4d4f'
    return h('span', { style: { color: color || 'inherit', fontWeight: 600 } }, text)
  } },
  { title: '申请人类型', dataIndex: 'applicant_type', key: 'applicant_type', width: 120, customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text }) },
  { title: '数据库描述', dataIndex: 'db_desc', key: 'db_desc', width: 180, customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text }) },
  { title: '申请理由', dataIndex: 'permission_reason', key: 'permission_reason', width: 200, customRender: ({ text }) => h(Tooltip, { title: text }, { default: () => text }) },
  { title: '申请时间', dataIndex: 'created_at', key: 'created_at', width: 160, customRender: ({ text }) => text ? dayjs(text).format('YYYY-MM-DD HH:mm:ss') : '' },
  {
    title: '操作',
    key: 'action',
    width: 180,
    customRender: ({ record }) => {
      if (record.id) {
        const actions = []
        if (record.status === '已通过') {
          actions.push(
            h(
              'div',
              {},
              [
                h(
                  'a-button',
                  {
                    type: 'link',
                    style: { color: '#1890ff', padding: 0, display: 'block' },
                    onClick: () => handleViewUserPassword(record.db_name)
                  },
                  { default: () => '查看自建数据库信息' }
                )
              ]
            )
          )
        }
        actions.push(
          h(
            'div',
            {},
            [
              h(
                'a-button',
                {
                  type: 'link',
                  style: { color: '#ff4d4f', padding: 0, display: 'block' },
                  onClick: () => handleDelete(record.id)
                },
                { default: () => '取消申请' }
              )
            ]
          )
        )
        return actions
      } else {
        return null
      }
    }
  }
]

const fetchApplications = async () => {
  loading.value = true
  try {
    const res = await listStudentApplications()
    if (res && res.data && res.data.code === 200) {
      applications.value = (res.data.data || []).filter(item => String(item.applicant_id) === String(accessToken))
    } else {
      message.error(res?.data?.msg || '获取申请列表失败')
    }
  } catch (error) {
    message.error('获取申请列表失败')
  } finally {
    loading.value = false
  }
}

const refreshData = () => {
  fetchApplications()
}

const resetForm = () => {
  Object.keys(form.value).forEach(k => form.value[k] = '')
  showModal.value = false
}

function getPinyinInitials(str) {
  return pinyin.getCamelChars(str).toLowerCase();
}

const onSubmit = async () => {
  const course = form.value.course_id || ''
  const applicantId = form.value.applicant_id || ''
  if (!course) {
    message.error('请选择课程')
    return
  }
  form.value.db_name = getPinyinInitials(course) + '_' + applicantId + '_stu'
  submitting.value = true
  try {
    const res = await submitStudentDatabaseApplication(form.value)
    if (res && res.data && res.data.code === 200) {
      message.success('申请已提交')
      resetForm()
      await fetchApplications()
    } else {
      message.error(res?.data?.msg || '提交申请失败')
    }
  } catch (e) {
    message.error('提交申请失败')
  } finally {
    submitting.value = false
  }
}

const handleDelete = async (id) => {
  if (!id) return
  try {
    await deleteTeacherDatabaseApplication(id)
    message.success('已取消申请')
    fetchApplications()
  } catch (e) {
    message.error('取消失败')
  }
}

const handleViewUserPassword = async (dbName: string) => {
  if (!dbName) return
  try {
    const res = await getUserPasswordByDatabaseName(dbName)
    if (res && res.data && res.data.code === 200) {
      userPasswordInfo.value = res.data.data
      showUserPasswordModal.value = true
    } else {
      message.error(res?.data?.msg || '查询失败')
    }
  } catch (e) {
    message.error('查询失败')
  }
}

// 自动生成数据库名称并实时显示
watch([() => form.value.course_id, () => form.value.applicant_id], ([course, applicantId]) => {
  form.value.db_name = course && applicantId ? getPinyinInitials(course) + '_' + applicantId + '_stu' : ''
})

const openModal = () => {
  // 自动填充申请人ID
  form.value.applicant_id = accessToken
  showModal.value = true
}

onMounted(() => {
  fetchApplications()
})
</script>

<style scoped>
.student-db-application {
  padding: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.card-header .button-group {
  display: flex;
  align-items: center;
  margin-left: auto;
}
.empty-data {
  text-align: center;
  padding: 40px 0;
}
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
</style>
