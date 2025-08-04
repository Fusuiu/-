<template>
  <div>
    <div style="display: flex; align-items: center; justify-content: space-between; margin-bottom: 20px;">
      <h2 style="margin: 0;">教师自建数据库申请记录</h2>
      <a-button type="primary" @click="openModal">提交新建数据库申请</a-button>
    </div>
    <a-table
      :columns="columns"
      :data-source="teacherData"
      row-key="id"
      bordered
      :loading="loading"
      style="margin-top: 0"
    />
    <a-modal
      v-model:open="showModal"
      title="提交自建数据库申请"
      :footer="null"
      @cancel="resetForm"
      :width="700"
    >
      <a-form
        :model="form"
        :label-col="{span: 6}"
        :wrapper-col="{span: 16}"
        @submit.prevent="handleSubmit"
      >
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
              <a-button type="primary" html-type="submit" :loading="submitLoading" style="width: 160px;">提交申请</a-button>
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </a-modal>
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
import { ref, onMounted, h, watch, computed } from 'vue'
import { listTeacherDatabaseApplications, submitTeacherDatabaseApplication, deleteTeacherDatabaseApplication } from '@/daos/teacher_dao'
import { getUserPasswordByDatabaseName } from '@/daos/student_db_apply_dao'
import { message } from 'ant-design-vue'
import pinyin from 'js-pinyin'
import dayjs from 'dayjs'

const accessToken = ((window as any).g_accessToken || '').toString()

const data = ref<any[]>([])
const loading = ref(false)
const submitLoading = ref(false)
const showModal = ref(false)
const showUserPasswordModal = ref(false)
const userPasswordInfo = ref<{ username: string, password: string, databaseName: string } | null>(null)
const form = ref({
  db_name: '',
  db_desc: '',
  course_id: '',
  db_type: '',
  permission_reason: '',
  applicant_id: '',
  applicant_type: 'teacher'
})

const openModal = () => {
  form.value.applicant_id = accessToken
  showModal.value = true
}

const columns = [
  { title: '数据库名称', dataIndex: 'db_name', key: 'db_name' },
  { title: '课程', dataIndex: 'course_id', key: 'course_id' },
  { title: '数据库类型', dataIndex: 'db_type', key: 'db_type' },
  { title: '申请人ID', dataIndex: 'applicant_id', key: 'applicant_id' },
  { title: '申请人类型', dataIndex: 'applicant_type', key: 'applicant_type' },
  {
    title: '状态',
    dataIndex: 'status',
    key: 'status',
    customRender: ({ text }) => {
      let color = ''
      if (text === '未审核') color = '#1890ff' // 蓝色
      else if (text === '已通过') color = '#52c41a' // 绿色
      // 其它状态可自定义
      return h('span', { style: { color: color || 'inherit', fontWeight: 600 } }, text)
    }
  },
  { title: '用途/描述', dataIndex: 'db_desc', key: 'db_desc' },
  { title: '申请理由', dataIndex: 'permission_reason', key: 'permission_reason' },
  {
    title: '申请时间',
    dataIndex: 'created_at',
    key: 'created_at',
    customRender: ({ text }) => {
      if (!text) return ''
      const ts = typeof text === 'string' ? Number(text) : text
      if (String(ts).length === 13) {
        return dayjs(ts).format('YYYY-MM-DD HH:mm:ss')
      }
      if (String(ts).length === 10) {
        return dayjs(ts * 1000).format('YYYY-MM-DD HH:mm:ss')
      }
      return text
    }
  },
  {
    title: '操作',
    key: 'action',
    width: 120,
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

const teacherData = ref<any[]>([])

const fetchData = async () => {
  loading.value = true
  try {
    const res = await listTeacherDatabaseApplications()
    if (res.data && res.data.code === 200) {
      data.value = res.data.data || []
      teacherData.value = data.value.filter(item => String(item.applicant_id) === String(accessToken))
    } else {
      message.error(res.data?.msg || '获取数据失败')
    }
  } catch (e) {
    message.error('网络错误')
  } finally {
    loading.value = false
  }
}

const handleSubmit = async () => {
  if (!form.value.course_id) {
    message.error('请选择课程')
    return
  }
  if (!form.value.db_type) {
    message.error('请选择数据库类型')
    return
  }
  if (!form.value.applicant_id) {
    message.error('请输入申请人ID')
    return
  }
  form.value.db_name = form.value.course_id && form.value.applicant_id
    ? `${getPinyinInitials(form.value.course_id)}_${form.value.applicant_id}_teacher`
    : ''
  submitLoading.value = true
  try {
    const res = await submitTeacherDatabaseApplication(form.value)
    if (res.data && res.data.code === 200) {
      message.success('申请已提交')
      resetForm()
      fetchData()
    } else {
      message.error(res.data?.msg || '提交失败')
    }
  } catch (e) {
    message.error('网络错误')
  } finally {
    submitLoading.value = false
  }
}

const handleDelete = async (id: number) => {
  if (!id) return
  try {
    const res = await deleteTeacherDatabaseApplication(id)
    if (res.data && res.data.code === 200) {
      message.success('已取消申请')
      fetchData()
    } else {
      message.error(res.data?.msg || '取消失败')
    }
  } catch (e) {
    message.error('网络错误')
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

const resetForm = () => {
  showModal.value = false
  form.value.db_name = ''
  form.value.db_desc = ''
  form.value.db_type = ''
  form.value.course_id = ''
  form.value.applicant_id = ''
  form.value.permission_reason = ''
}

onMounted(fetchData)

// 自动生成数据库名称并实时显示
watch([
  () => form.value.course_id,
  () => form.value.applicant_id
], ([course, applicantId]) => {
  form.value.db_name = course && applicantId ? `${getPinyinInitials(course)}_${applicantId}_teacher` : ''
})

function getPinyinInitials(str) {
  return pinyin.getCamelChars(str).toLowerCase();
}
</script>
