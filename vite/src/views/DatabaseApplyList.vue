<template>
  <div class="database-apply-container">
    <!-- 顶部切换按钮 -->
    <div class="tab-buttons">
      <a-button :class="{ active: currentTab === 'databaseApply' }" @click="currentTab = 'databaseApply'">
        创建数据库申请授权
      </a-button>
      <a-button :class="{ active: currentTab === 'publicDatabaseCheck' }" @click="currentTab = 'publicDatabaseCheck'">
        公共数据库查看申请授权
      </a-button>
      <a-button :class="{ active: currentTab === 'serverQueryManagement' }" @click="currentTab = 'serverQueryManagement'">
        服务器查询管理
      </a-button>
    </div>

    <!-- 创建数据库申请授权列表 -->
    <div v-if="currentTab === 'databaseApply'">
      <!-- 批量操作区域 -->
      <div class="batch-actions">
        <a-button type="primary" @click="batchApprove" :disabled="selectedRowKeys.length === 0">
          批量通过
        </a-button>
        <a-button danger @click="batchReject" :disabled="selectedRowKeys.length === 0" style="margin-left: 10px">
          批量拒绝
        </a-button>
      </div>

      <!-- 数据库申请列表 -->
      <a-table 
        :dataSource="data" 
        :columns="columns" 
        :rowKey="record => record.id"
        :row-selection="{
          selectedRowKeys,
          onChange: onSelectChange,
          getCheckboxProps: getCheckboxProps
        }"
      >
        <template #bodyCell="{ column, record }">
          <!-- 状态标签 -->
          <template v-if="column.key === 'status'">
            <a-tag :color="getStatusColor(record.status)">
              {{ record.status }}
            </a-tag>
          </template>
          
          <!-- 操作按钮 -->
          <template v-else-if="column.key === 'action'">
            <a-button type="link" @click="approve(record.id)" :disabled="record.status !== '未审核'">
              通过
            </a-button>
            <a-divider type="vertical" />
            <a-button type="link" danger @click="reject(record.id)" :disabled="record.status !== '未审核'">
              拒绝
            </a-button>
          </template>
        </template>
      </a-table>
    </div>

    <!-- 公共数据库查看申请授权列表 -->
    <div v-if="currentTab === 'publicDatabaseCheck'">
      <!-- 批量操作区域 -->
      <div class="batch-actions">
        <a-button type="primary" @click="batchApproveCheckApply" :disabled="selectedCheckApplyRowKeys.length === 0">
          批量通过
        </a-button>
        <a-button danger @click="batchRejectCheckApply" :disabled="selectedCheckApplyRowKeys.length === 0" style="margin-left: 10px">
          批量拒绝
        </a-button>
        <a-button @click="batchRevokeCheckApplyAuthorization" :disabled="selectedCheckApplyRowKeys.length === 0" style="margin-left: 10px">
          批量撤销授权
        </a-button>
      </div>

      <!-- 公共数据库查看申请列表 -->
      <a-table 
        :dataSource="checkApplyData" 
        :columns="checkApplyColumns" 
        :rowKey="record => record.id"
        :row-selection="{
          selectedRowKeys: selectedCheckApplyRowKeys,
          onChange: onSelectCheckApplyChange,
          getCheckboxProps: getCheckApplyCheckboxProps
        }"
      >
        <template #bodyCell="{ column, record }">
          <!-- 状态标签 -->
          <template v-if="column.key === 'status'">
            <a-tag :color="getCheckApplyStatusColor(record.status)">
              {{ record.status }}
            </a-tag>
          </template>
          
          <!-- 操作按钮 -->
          <template v-else-if="column.key === 'action'">
            <a-button type="link" @click="approveCheckApply(record.id)" :disabled="record.status !== '未审核'">
              通过
            </a-button>
            <a-divider type="vertical" />
            <a-button type="link" danger @click="rejectCheckApply(record.id)" :disabled="record.status !== '未审核'">
              拒绝
            </a-button>
            <a-divider type="vertical" />
            <a-button type="link" @click="revokeCheckApplyAuthorization(record.id)" :disabled="record.status === '权限撤销'">
              撤销授权
            </a-button>
          </template>
        </template>
      </a-table>
    </div>

    <!-- 服务器查询管理页面 -->
    <div v-if="currentTab === 'serverQueryManagement'">
      <!-- 批量操作区域 -->
      <div class="batch-actions">
        <a-button @click="batchRevokeServerAuthorization" :disabled="selectedServerRowKeys.length === 0" style="margin-left: 10px">
          批量撤销授权
        </a-button>
      </div>

      <!-- 服务器类型选择按钮 -->
      <div class="server-type-buttons">
        <a-button-group>
          <a-button 
            :class="{ active: currentServerType === 'teaching' }" 
            @click="changeServerType('teaching')"
          >
            教学数据库服务器
          </a-button>
          <a-button 
            :class="{ active: currentServerType === 'original' }" 
            @click="changeServerType('original')"
          >
            原始数据数据库服务器
          </a-button>
          <a-button 
            :class="{ active: currentServerType === 'production' }" 
            @click="changeServerType('production')"
          >
            生产数据库服务器
          </a-button>
          <a-button 
            :class="{ active: currentServerType === 'testing' }" 
            @click="changeServerType('testing')"
          >
            测试数据库服务器
          </a-button>
          <a-button 
            :class="{ active: currentServerType === 'development' }" 
            @click="changeServerType('development')"
          >
            开发数据库服务器
          </a-button>
          <a-button 
            :class="{ active: currentServerType === 'backup' }" 
            @click="changeServerType('backup')"
          >
            备份数据库服务器
          </a-button>
        </a-button-group>
      </div>

      <!-- 服务器数据列表 -->
      <a-table 
        :dataSource="currentServerData" 
        :columns="serverColumns" 
        :rowKey="record => record.id"
        :row-selection="{
          selectedRowKeys: selectedServerRowKeys,
          onChange: onSelectServerChange,
          getCheckboxProps: getServerCheckboxProps
        }"
      >
        <template #bodyCell="{ column, record }">
          <!-- 操作按钮 -->
          <template v-if="column.key === 'action'">
            <a-button type="link" @click="revokeServerAuthorization(record.id)" :disabled="record.status === '权限撤销'">
              撤销授权
            </a-button>
          </template>
        </template>
      </a-table>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent, ref, onMounted, watch } from 'vue';
import { message } from 'ant-design-vue';
import DatabaseApplyDao from '@/daos/DatabaseApplyDao';
import PublicDatabaseCheckApplyDao from '@/daos/PublicDatabaseCheckApplyDao';

// 修改后的列定义，添加申请人ID字段
const columns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 80,
  },
  {
    title: '数据库名称',
    dataIndex: 'dbName',
    key: 'dbName',
  },
  {
    title: '描述',
    dataIndex: 'dbDesc',
    key: 'dbDesc',
  },
  {
    title: '类型',
    dataIndex: 'dbType',
    key: 'dbType',
  },
  {
    title: '权限',
    dataIndex: 'permission',
    key: 'permission',
  },
  {
    title: '状态',
    key: 'status',
  },
  {
    title: '申请人类型',
    dataIndex: 'applicantType',
    key: 'applicantType',
  },
  {
    title: '申请人ID',
    dataIndex: 'applicantId',
    key: 'applicantId',
  },
  {
    title: '申请时间',
    dataIndex: 'createdAt',
    key: 'createdAt',
    customRender: ({ text }) => {
      if (!text) return '';
      
      const timestamp = Number(text);
      
      if (!isNaN(timestamp)) {
        return new Date(timestamp).toLocaleString();
      }
      
      const date = new Date(text);
      return isNaN(date.getTime()) ? '无效日期' : date.toLocaleString();
    }
  },
  {
    title: '课程ID',
    dataIndex: 'course_id',
    key: 'course_id',
  },
  {
    title: '操作',
    key: 'action',
    width: 150,
  },
];

// 公共数据库查看申请列定义
const checkApplyColumns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 80,
  },
  {
    title: '申请理由',
    dataIndex: 'reason',
    key: 'reason',
  },
  {
    title: '申请表名',
    dataIndex: 'applyTablename',
    key: 'applyTablename',
  },
  {
    title: '状态',
    key: 'status',
  },
  {
    title: '申请人类型',
    dataIndex: 'applicantType',
    key: 'applicantType',
  },
  {
    title: '申请时间',
    dataIndex: 'createdAt',
    key: 'createdAt',
    customRender: ({ text }) => {
      if (!text) return '';
      
      const timestamp = Number(text);
      
      if (!isNaN(timestamp)) {
        return new Date(timestamp).toLocaleString();
      }
      
      const date = new Date(text);
      return isNaN(date.getTime()) ? '无效日期' : date.toLocaleString();
    }
  },
  {
    title: '操作',
    key: 'action',
    width: 200,
  },
];

// 服务器数据列定义，移除申请人字段，添加申请人ID字段
const serverColumns = [
  {
    title: 'ID',
    dataIndex: 'id',
    key: 'id',
    width: 80,
  },
  {
    title: '数据库名称',
    dataIndex: 'dbName',
    key: 'dbName',
  },
  {
    title: '描述',
    dataIndex: 'dbDesc',
    key: 'dbDesc',
  },
  {
    title: '类型',
    dataIndex: 'dbType',
    key: 'dbType',
  },
  {
    title: '权限',
    dataIndex: 'permission',
    key: 'permission',
  },
  {
    title: '申请人ID',
    dataIndex: 'applicantId',
    key: 'applicantId',
  },
  {
    title: '申请人类型',
    dataIndex: 'applicantType',
    key: 'applicantType',
  },
  {
    title: '申请时间',
    dataIndex: 'createdAt',
    key: 'createdAt',
    customRender: ({ text }) => {
      if (!text) return '';
      
      const timestamp = Number(text);
      
      if (!isNaN(timestamp)) {
        return new Date(timestamp).toLocaleString();
      }
      
      const date = new Date(text);
      return isNaN(date.getTime()) ? '无效日期' : date.toLocaleString();
    }
  },
  {
    title: '课程ID',
    dataIndex: 'course_id',
    key: 'course_id',
  },
  {
    title: '操作',
    key: 'action',
    width: 150,
  },
];

export default defineComponent({
  name: 'DatabaseApplyManagement',
  setup() {
    const dao = new DatabaseApplyDao();
    const checkApplyDao = new PublicDatabaseCheckApplyDao();
    const data = ref<any[]>([]);
    const checkApplyData = ref<any[]>([]);
    const serverData = ref<any[]>([]);
    const originalServerData = ref([
      {
        id: 1,
        dbName: '原始数据主库',
        dbDesc: '存储系统原始数据',
        dbType: 'MySQL',
        permission: '读写',
        status: '已授权',
        applicant: '系统管理员',
        applicantId: '12345', // 示例申请人ID
        applicantType: '管理员',
        createdAt: new Date().getTime(),
        course_id: '123' // 示例课程ID
      }
    ]);
    const productionServerData = ref([
      {
        id: 1,
        dbName: '生产业务库',
        dbDesc: '支撑生产环境业务运行',
        dbType: 'Oracle',
        permission: '读写',
        status: '已授权',
        applicant: '生产部',
        applicantId: '67890', // 示例申请人ID
        applicantType: '部门',
        createdAt: new Date().getTime(),
        course_id: '456' // 示例课程ID
      }
    ]);
    const testingServerData = ref([
      {
        id: 1,
        dbName: '测试数据库',
        dbDesc: '用于系统测试',
        dbType: 'PostgreSQL',
        permission: '读写',
        status: '已授权',
        applicant: '测试组',
        applicantId: '11111', // 示例申请人ID
        applicantType: '团队',
        createdAt: new Date().getTime(),
        course_id: '789' // 示例课程ID
      }
    ]);
    const developmentServerData = ref([
      {
        id: 1,
        dbName: '开发数据库',
        dbDesc: '用于开发环境',
        dbType: 'SQL Server',
        permission: '读写',
        status: '已授权',
        applicant: '开发组',
        applicantId: '22222', // 示例申请人ID
        applicantType: '团队',
        createdAt: new Date().getTime(),
        course_id: '101' // 示例课程ID
      }
    ]);
    const backupServerData = ref([
      {
        id: 1,
        dbName: '备份数据库',
        dbDesc: '存储系统备份数据',
        dbType: 'MongoDB',
        permission: '只读',
        status: '已授权',
        applicant: '运维组',
        applicantId: '33333', // 示例申请人ID
        applicantType: '团队',
        createdAt: new Date().getTime(),
        course_id: '112' // 示例课程ID
      }
    ]);
    const currentServerData = ref<any[]>([]);
    const selectedRowKeys = ref<number[]>([]);
    const selectedCheckApplyRowKeys = ref<number[]>([]);
    const selectedServerRowKeys = ref<number[]>([]);
    const currentTab = ref('databaseApply');
    const currentServerType = ref('teaching');

    // 加载创建数据库申请数据
    const fetchData = async () => {
      try {
        const response = await dao.listAll();
        data.value = response.data?.data || response.data || [];
      } catch (error) {
        message.error('加载数据失败');
        console.error('加载数据失败:', error);
      }
    };

    // 加载公共数据库查看申请数据
    const fetchCheckApplyData = async () => {
      try {
        const response = await checkApplyDao.listCheckApply();
        checkApplyData.value = response.data?.data || response.data || [];
      } catch (error) {
        message.error('加载公共数据库查看申请数据失败');
        console.error('加载公共数据库查看申请数据失败:', error);
      }
    };

    // 加载服务器数据
    const fetchServerData = async () => {
      try {
        const response = await dao.getAllDbDatabaseInfo();
        serverData.value = response.data?.data || response.data || [];
        currentServerData.value = serverData.value;
      } catch (error) {
        message.error('加载教学数据库服务器数据失败');
        console.error('加载教学数据库服务器数据失败:', error);
      }
    };

    // 切换服务器类型
    const changeServerType = (type: string) => {
      currentServerType.value = type;
      
      if (type === 'teaching') {
        currentServerData.value = serverData.value;
      } else if (type === 'original') {
        currentServerData.value = originalServerData.value;
      } else if (type === 'production') {
        currentServerData.value = productionServerData.value;
      } else if (type === 'testing') {
        currentServerData.value = testingServerData.value;
      } else if (type === 'development') {
        currentServerData.value = developmentServerData.value;
      } else if (type === 'backup') {
        currentServerData.value = backupServerData.value;
      }
    };

    // 单条通过（创建数据库申请）
    const approve = async (id: number) => {
      try {
        await dao.approve(id);
        message.success('授权通过成功');
        fetchData();
      } catch (error) {
        message.error('操作失败');
      }
    };

    // 单条拒绝（创建数据库申请）
    const reject = async (id: number) => {
      try {
        await dao.reject(id);
        message.success('授权拒绝成功');
        fetchData();
      } catch (error) {
        message.error('操作失败');
      }
    };

    // 批量通过（创建数据库申请）
    const batchApprove = () => {
      if (selectedRowKeys.value.length === 0) return;
      
      selectedRowKeys.value.forEach(id => {
        approve(id);
      });
      selectedRowKeys.value = [];
    };

    // 批量拒绝（创建数据库申请）
    const batchReject = () => {
      if (selectedRowKeys.value.length === 0) return;
      
      selectedRowKeys.value.forEach(id => {
        reject(id);
      });
      selectedRowKeys.value = [];
    };

    // 选择行变化（创建数据库申请）
    const onSelectChange = (selectedKeys: number[]) => {
      selectedRowKeys.value = selectedKeys;
    };

    // 获取状态标签颜色（创建数据库申请）
    const getStatusColor = (status: string) => {
      switch (status) {
        case '已通过': return 'green';
        case '未通过': return 'red';
        case '待审核': return 'blue';
        default: return 'default';
      }
    };
    
    // 新增：获取复选框属性（禁用已通过的记录）（创建数据库申请）
    const getCheckboxProps = (record: any) => ({
      disabled: record.status === '已通过'
    });

    // 单条通过（公共数据库查看申请）
    const approveCheckApply = async (id: number) => {
      try {
        await checkApplyDao.approveCheckApply(id);
        message.success('公共数据库查看申请授权通过成功');
        fetchCheckApplyData();
      } catch (error) {
        message.error('操作失败');
      }
    };

    // 单条拒绝（公共数据库查看申请）
    const rejectCheckApply = async (id: number) => {
      try {
        await checkApplyDao.rejectCheckApply(id);
        message.success('公共数据库查看申请授权拒绝成功');
        fetchCheckApplyData();
      } catch (error) {
        message.error('操作失败');
      }
    };

    // 单条撤销授权（公共数据库查看申请）
    const revokeCheckApplyAuthorization = async (id: number) => {
      try {
        await checkApplyDao.revokeCheckApplyAuthorization(id);
        message.success('公共数据库查看申请撤销授权成功');
        fetchCheckApplyData();
      } catch (error) {
        message.error('操作失败');
      }
    };

    // 批量通过（公共数据库查看申请）
    const batchApproveCheckApply = () => {
      if (selectedCheckApplyRowKeys.value.length === 0) return;
      
      selectedCheckApplyRowKeys.value.forEach(id => {
        approveCheckApply(id);
      });
      selectedCheckApplyRowKeys.value = [];
    };

    // 批量拒绝（公共数据库查看申请）
    const batchRejectCheckApply = () => {
      if (selectedCheckApplyRowKeys.value.length === 0) return;
      
      selectedCheckApplyRowKeys.value.forEach(id => {
        rejectCheckApply(id);
      });
      selectedCheckApplyRowKeys.value = [];
    };

    // 批量撤销授权（公共数据库查看申请）
    const batchRevokeCheckApplyAuthorization = () => {
      if (selectedCheckApplyRowKeys.value.length === 0) return;
      
      selectedCheckApplyRowKeys.value.forEach(id => {
        revokeCheckApplyAuthorization(id);
      });
      selectedCheckApplyRowKeys.value = [];
    };

    // 选择行变化（公共数据库查看申请）
    const onSelectCheckApplyChange = (selectedKeys: number[]) => {
      selectedCheckApplyRowKeys.value = selectedKeys;
    };

    // 获取状态标签颜色（公共数据库查看申请）
    const getCheckApplyStatusColor = (status: string) => {
      switch (status) {
        case '已通过': return 'green';
        case '未通过': return 'red';
        case '待审核': return 'blue';
        case '权限撤销': return 'orange';
        default: return 'default';
      }
    };
    
    // 获取复选框属性（禁用已通过和权限撤销的记录）（公共数据库查看申请）
    const getCheckApplyCheckboxProps = (record: any) => ({
      disabled: record.status === '已通过' || record.status === '权限撤销'
    });

    // 单条撤销授权（服务器数据）
    const revokeServerAuthorization = async (id: number) => {
      try {
        await dao.revokeAuthorization(id);
        message.success('服务器数据撤销授权成功');
        
        // 如果是教学数据库服务器，重新加载数据
        if (currentServerType.value === 'teaching') {
          fetchServerData();
        } else {
          // 更新本地模拟数据状态
          const serverTypeData = ref<any[]>([]);
          if (currentServerType.value === 'original') {
            serverTypeData.value = originalServerData.value;
          } else if (currentServerType.value === 'production') {
            serverTypeData.value = productionServerData.value;
          } else if (currentServerType.value === 'testing') {
            serverTypeData.value = testingServerData.value;
          } else if (currentServerType.value === 'development') {
            serverTypeData.value = developmentServerData.value;
          } else if (currentServerType.value === 'backup') {
            serverTypeData.value = backupServerData.value;
          }
          
          const recordIndex = serverTypeData.value.findIndex(item => item.id === id);
          if (recordIndex !== -1) {
            serverTypeData.value[recordIndex].status = '权限撤销';
            currentServerData.value = [...serverTypeData.value];
          }
        }
      } catch (error) {
        message.error('操作失败');
      }
    };

    // 批量撤销授权（服务器数据）
    const batchRevokeServerAuthorization = () => {
      if (selectedServerRowKeys.value.length === 0) return;
      
      selectedServerRowKeys.value.forEach(id => {
        revokeServerAuthorization(id);
      });
      selectedServerRowKeys.value = [];
    };

    // 选择行变化（服务器数据）
    const onSelectServerChange = (selectedKeys: number[]) => {
      selectedServerRowKeys.value = selectedKeys;
    };

    // 获取复选框属性（禁用权限撤销的记录）（服务器数据）
    const getServerCheckboxProps = (record: any) => ({
      disabled: record.status === '权限撤销'
    });

    // 初始化加载数据
    onMounted(() => {
      if (currentTab.value === 'databaseApply') {
        fetchData();
      } else if (currentTab.value === 'publicDatabaseCheck') {
        fetchCheckApplyData();
      } else if (currentTab.value === 'serverQueryManagement') {
        fetchServerData();
      }
    });

    // 监听 currentTab 变化，切换标签时重新加载数据
    watch(currentTab, (newTab) => {
      if (newTab === 'databaseApply') {
        fetchData();
      } else if (newTab === 'publicDatabaseCheck') {
        fetchCheckApplyData();
      } else if (newTab === 'serverQueryManagement') {
        fetchServerData();
      }
    });

    return {
      data,
      columns,
      selectedRowKeys,
      approve,
      reject,
      batchApprove,
      batchReject,
      onSelectChange,
      getStatusColor,
      getCheckboxProps,
      checkApplyData,
      checkApplyColumns,
      selectedCheckApplyRowKeys,
      approveCheckApply,
      rejectCheckApply,
      revokeCheckApplyAuthorization,
      batchApproveCheckApply,
      batchRejectCheckApply,
      batchRevokeCheckApplyAuthorization,
      onSelectCheckApplyChange,
      getCheckApplyStatusColor,
      getCheckApplyCheckboxProps,
      serverData,
      originalServerData,
      productionServerData,
      testingServerData,
      developmentServerData,
      backupServerData,
      currentServerData,
      serverColumns,
      selectedServerRowKeys,
      revokeServerAuthorization,
      batchRevokeServerAuthorization,
      onSelectServerChange,
      getServerCheckboxProps,
      currentTab,
      currentServerType,
      changeServerType
    };
  }
});
</script>

<style scoped>
.database-apply-container {
  padding: 20px;
  background: #fff;
  border-radius: 4px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.batch-actions {
  margin-bottom: 16px;
}

.tab-buttons {
  margin-bottom: 16px;
}

.tab-buttons .active {
  font-weight: bold;
}

.server-type-buttons {
  margin-bottom: 16px;
}
</style>