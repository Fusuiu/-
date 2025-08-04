<template>
  <div class="teacher-db-tool">
    <!-- 顶部导航 -->
    <div class="tabs">
      <button :class="{ active: currentTab === 'self-apply' }" @click="currentTab = 'self-apply'">
        自建数据库申请
      </button>
      <button :class="{ active: currentTab === 'public-apply' }" @click="currentTab = 'public-apply'">
        公共数据库申请
      </button>
      <button :class="{ active: currentTab === 'student-auth' }" @click="currentTab = 'student-auth'">
        学生授权
      </button>
      <button :class="{ active: currentTab === 'auth-history' }" @click="currentTab = 'auth-history'">
        授权历史
      </button>
    </div>

    <!-- 自建数据库申请 -->
    <div v-if="currentTab === 'self-apply'" class="tab-content">
      <h3>我的自建数据库申请</h3>
      <!-- 申请表单 -->
      <div class="apply-form">
        <div class="form-group">
          <label>数据库名称：</label>
          <input v-model="selfApply.dbName" type="text" />
        </div>
        <div class="form-group">
          <label>用途说明：</label>
          <textarea v-model="selfApply.purpose" rows="3"></textarea>
        </div>
        <div class="form-group">
          <label>数据类型：</label>
          <select v-model="selfApply.dataType">
            <option value="">请选择</option>
            <option value="MySQL">MySQL</option>
            <option value="PostgreSQL">PostgreSQL</option>
          </select>
        </div>
        <button @click="submitSelfApply">提交申请</button>
      </div>
      <!-- 申请历史 -->
      <h4>申请历史</h4>
      <div class="apply-item" v-for="(item, idx) in selfApplyHistory" :key="idx">
        <div class="apply-header">
          <span>{{ item.dbName }}</span>
          <span class="status-{{ item.status }}">{{ item.status }}</span>
        </div>
        <p>申请时间：{{ item.time }}</p>
        <p>用途：{{ item.purpose }}</p>
      </div>
    </div>

    <!-- 公共数据库申请 -->
    <div v-if="currentTab === 'public-apply'" class="tab-content">
      <h3>公共数据库申请</h3>
      <!-- 申请表单 -->
      <div class="apply-form">
        <div class="form-group">
          <label>选择数据库：</label>
          <select v-model="publicApply.dbId">
            <option value="">请选择</option>
            <option v-for="db in publicDbList" :value="db.id">{{ db.name }}</option>
          </select>
        </div>
        <div class="form-group">
          <label>申请理由：</label>
          <textarea v-model="publicApply.reason" rows="3"></textarea>
        </div>
        <div class="form-group">
          <label>权限等级：</label>
          <select v-model="publicApply.permission">
            <option value="read">只读</option>
            <option value="write">读写</option>
          </select>
        </div>
        <button @click="submitPublicApply">提交申请</button>
      </div>
      <!-- 申请历史 -->
      <h4>申请历史</h4>
      <div class="apply-item" v-for="(item, idx) in publicApplyHistory" :key="idx">
        <div class="apply-header">
          <span>{{ item.dbName }}</span>
          <span class="status-{{ item.status }}">{{ item.status }}</span>
        </div>
        <p>申请时间：{{ item.time }}</p>
        <p>权限：{{ item.permissionText }}</p>
      </div>
    </div>

    <!-- 学生授权 -->
    <div v-if="currentTab === 'student-auth'" class="tab-content">
      <h3>学生授权</h3>
      <!-- 筛选搜索 -->
      <div class="search-bar">
        <input v-model="searchKeyword" placeholder="搜索学生ID/姓名" @input="filterStudents" />
        <button @click="filterStudents">搜索</button>
      </div>
      <!-- 学生列表 -->
      <div class="student-item" v-for="(student, idx) in filteredStudents" :key="idx">
        <div class="student-info">
          <span>{{ student.name }} ({{ student.id }})</span>
          <span class="major">{{ student.major }}</span>
        </div>
        <button @click="openAuthModal(student)">授权</button>
      </div>
      <!-- 授权弹窗 -->
      <div v-if="authModalVisible" class="auth-modal">
        <div class="modal-content">
          <h4>授权给 {{ currentStudent.name }} ({{ currentStudent.id }})</h4>
          <div class="form-group">
            <label>选择数据库：</label>
            <select v-model="authForm.dbId">
              <option value="">请选择</option>
              <option v-for="db in myDbList" :value="db.id">{{ db.name }}</option>
            </select>
          </div>
          <div class="form-group">
            <label>权限等级：</label>
            <select v-model="authForm.permission">
              <option value="read">只读</option>
              <option value="write">读写</option>
            </select>
          </div>
          <div class="modal-actions">
            <button @click="confirmAuth">确认授权</button>
            <button @click="authModalVisible = false">取消</button>
          </div>
        </div>
      </div>
    </div>

    <!-- 授权历史 -->
    <div v-if="currentTab === 'auth-history'" class="tab-content">
      <h3>授权历史</h3>
      <!-- 筛选条件 -->
      <div class="filter-bar">
        <select v-model="historyFilter.dbId">
          <option value="">所有数据库</option>
          <option v-for="db in myDbList" :value="db.id">{{ db.name }}</option>
        </select>
        <select v-model="historyFilter.status">
          <option value="">所有状态</option>
          <option value="active">有效</option>
          <option value="revoked">已撤销</option>
        </select>
        <button @click="filterHistory">筛选</button>
      </div>
      <!-- 授权记录 -->
      <div class="auth-record" v-for="(record, idx) in filteredAuthRecords" :key="idx">
        <div class="record-header">
          <span>{{ record.studentName }} ({{ record.studentId }})</span>
          <span class="status-{{ record.status }}">{{ record.statusText }}</span>
        </div>
        <p>数据库：{{ record.dbName }}</p>
        <p>权限：{{ record.permissionText }}</p>
        <p>授权时间：{{ record.authTime }}</p>
        <p v-if="record.revokeTime">撤销时间：{{ record.revokeTime }}</p>
        <button v-if="record.status === 'active'" @click="revokeAuth(record)">撤销授权</button>
      </div>
    </div>
  </div>
</template>

<script>
import TeacherDao from '@/daos/teacher_dao'
const teacherDao = new TeacherDao()

export default {
  data() {
    return {
      // 当前页面
      currentTab: 'self-apply',
      
      // 自建数据库申请
      selfApply: {
        dbName: '',
        purpose: '',
        dataType: ''
      },
      selfApplyHistory: [
        { dbName: '课程设计库', purpose: '存储学生课程设计数据', status: '已通过', time: '2023-06-10' },
        { dbName: '科研数据库', purpose: '科研项目数据管理', status: '待审核', time: '2023-06-05' }
      ],
      
      // 公共数据库申请
      publicDbList: [
        { id: 1, name: '学校综合数据库' },
        { id: 2, name: '学术论文数据库' },
        { id: 3, name: '教学资源数据库' }
      ],
      publicApply: {
        dbId: '',
        reason: '',
        permission: 'read'
      },
      publicApplyHistory: [
        { dbId: 1, dbName: '学校综合数据库', reason: '用于教学分析', permission: 'read', permissionText: '只读', status: '已通过', time: '2023-06-08' },
        { dbId: 2, dbName: '学术论文数据库', reason: '科研参考', permission: 'read', permissionText: '只读', status: '待审核', time: '2023-06-01' }
      ],
      
      // 学生授权
      searchKeyword: '',
      allStudents: [
        { id: '2023001', name: '张三', major: '计算机科学与技术' },
        { id: '2023002', name: '李四', major: '软件工程' },
        { id: '2023003', name: '王五', major: '数据科学' }
      ],
      myDbList: [
        { id: 1, name: '课程设计库' },
        { id: 2, name: '科研数据库' }
      ],
      
      // 授权历史
      authRecords: [
        { 
          id: 1, 
          studentId: '2023001', 
          studentName: '张三', 
          dbId: 1, 
          dbName: '课程设计库', 
          permission: 'read', 
          permissionText: '只读',
          status: 'active',
          statusText: '有效',
          authTime: '2023-06-10',
          revokeTime: ''
        },
        { 
          id: 2, 
          studentId: '2023002', 
          studentName: '李四', 
          dbId: 1, 
          dbName: '课程设计库', 
          permission: 'write', 
          permissionText: '读写',
          status: 'active',
          statusText: '有效',
          authTime: '2023-06-05',
          revokeTime: ''
        },
        { 
          id: 3, 
          studentId: '2023003', 
          studentName: '王五', 
          dbId: 2, 
          dbName: '科研数据库', 
          permission: 'read', 
          permissionText: '只读',
          status: 'revoked',
          statusText: '已撤销',
          authTime: '2023-05-20',
          revokeTime: '2023-06-01'
        }
      ],
      historyFilter: {
        dbId: '',
        status: ''
      },
      
      // 授权弹窗
      authModalVisible: false,
      currentStudent: {},
      authForm: {
        dbId: '',
        permission: 'read'
      }
    }
  },
  computed: {
    // 筛选后的学生列表
    filteredStudents() {
      if (!this.searchKeyword) return this.allStudents;
      const keyword = this.searchKeyword.toLowerCase();
      return this.allStudents.filter(student => 
        student.id.toLowerCase().includes(keyword) || 
        student.name.toLowerCase().includes(keyword)
      );
    },
    // 筛选后的授权记录
    filteredAuthRecords() {
      return this.authRecords.filter(record => {
        const dbMatch = !this.historyFilter.dbId || record.dbId === parseInt(this.historyFilter.dbId);
        const statusMatch = !this.historyFilter.status || record.status === this.historyFilter.status;
        return dbMatch && statusMatch;
      });
    }
  },
  methods: {
    // 提交自建数据库申请
    async submitSelfApply() {
      if (!this.selfApply.dbName || !this.selfApply.purpose || !this.selfApply.dataType) {
        alert('请填写完整申请信息');
        return;
      }
      try {
        const res = await teacherDao.submitTeacherDbRequest({
          databaseName: this.selfApply.dbName,
          use: this.selfApply.purpose,
          type: this.selfApply.dataType
        });
        if (res && res.code === 200) {
          alert('申请已提交，等待审核');
          this.selfApplyHistory.unshift({
            ...this.selfApply,
            status: '待审核',
            time: new Date().toLocaleDateString()
          });
          this.selfApply = { dbName: '', purpose: '', dataType: '' };
        } else {
          alert(res.msg || '提交失败');
        }
      } catch (e) {
        alert('提交失败，网络或服务器异常');
      }
    },
    
    // 提交公共数据库申请
    submitPublicApply() {
      if (!this.publicApply.dbId || !this.publicApply.reason) {
        alert('请填写完整申请信息');
        return;
      }
      
      const db = this.publicDbList.find(db => db.id === parseInt(this.publicApply.dbId));
      const permissionText = this.publicApply.permission === 'read' ? '只读' : '读写';
      
      this.publicApplyHistory.unshift({
        ...this.publicApply,
        dbName: db.name,
        permissionText,
        status: '待审核',
        time: new Date().toLocaleDateString()
      });
      
      this.publicApply = {
        dbId: '',
        reason: '',
        permission: 'read'
      };
      
      alert('申请已提交，等待审核');
    },
    
    // 打开授权弹窗
    openAuthModal(student) {
      this.currentStudent = student;
      this.authForm = {
        dbId: '',
        permission: 'read'
      };
      this.authModalVisible = true;
    },
    
    // 确认授权
    confirmAuth() {
      if (!this.authForm.dbId) {
        alert('请选择数据库');
        return;
      }
      
      const db = this.myDbList.find(db => db.id === parseInt(this.authForm.dbId));
      const permissionText = this.authForm.permission === 'read' ? '只读' : '读写';
      
      // 添加授权记录
      const newRecord = {
        id: Date.now(),
        studentId: this.currentStudent.id,
        studentName: this.currentStudent.name,
        dbId: db.id,
        dbName: db.name,
        permission: this.authForm.permission,
        permissionText,
        status: 'active',
        statusText: '有效',
        authTime: new Date().toLocaleDateString(),
        revokeTime: ''
      };
      
      this.authRecords.unshift(newRecord);
      this.authModalVisible = false;
      alert(`已授权 ${this.currentStudent.name} 访问 ${db.name} (${permissionText})`);
    },
    
    // 撤销授权
    revokeAuth(record) {
      const confirm = window.confirm(`确认撤销 ${record.studentName} 对 ${record.dbName} 的授权？`);
      if (confirm) {
        const index = this.authRecords.findIndex(r => r.id === record.id);
        if (index !== -1) {
          this.authRecords[index].status = 'revoked';
          this.authRecords[index].statusText = '已撤销';
          this.authRecords[index].revokeTime = new Date().toLocaleDateString();
        }
        alert('授权已撤销');
      }
    },
    
    // 筛选授权历史
    filterHistory() {
      // 已通过计算属性实现
    }
  }
}
</script>

<style>
/* 基础样式 */
.teacher-db-tool {
  max-width: 800px;
  margin: 20px auto;
  padding: 15px;
  font-family: Arial, sans-serif;
}

/* 顶部导航 */
.tabs {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
}
.tabs button {
  padding: 8px 16px;
  background-color: #f0f0f0;
  border: 1px solid #ccc;
  border-radius: 4px;
  cursor: pointer;
}
.tabs button.active {
  background-color: #4CAF50;
  color: white;
  border-color: #4CAF50;
}

/* 标签内容 */
.tab-content {
  border: 1px solid #eee;
  padding: 15px;
  border-radius: 4px;
}

/* 表单样式 */
.apply-form .form-group {
  margin-bottom: 15px;
}
.apply-form label {
  display: block;
  margin-bottom: 5px;
}
.apply-form input,
.apply-form textarea,
.apply-form select {
  width: 100%;
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
  box-sizing: border-box;
}
.apply-form button {
  padding: 8px 16px;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

/* 申请历史列表 */
.apply-item {
  border: 1px solid #ddd;
  padding: 10px;
  margin-bottom: 10px;
  border-radius: 4px;
}
.apply-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 5px;
}
.status-已通过 { color: green; }
.status-待审核 { color: orange; }
.status-已拒绝 { color: red; }

/* 学生列表 */
.search-bar {
  display: flex;
  gap: 10px;
  margin-bottom: 15px;
}
.search-bar input {
  flex: 1;
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
}
.search-bar button {
  padding: 8px 16px;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.student-item {
  border: 1px solid #ddd;
  padding: 10px;
  margin-bottom: 15px;
  border-radius: 4px;
}
.student-info {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
}
.major {
  color: #666;
  font-size: 14px;
}
.student-item button {
  padding: 6px 12px;
  background-color: #2196F3;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

/* 授权弹窗 */
.auth-modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
}
.modal-content {
  background-color: white;
  padding: 20px;
  border-radius: 4px;
  width: 300px;
}
.modal-content .form-group {
  margin-bottom: 15px;
}
.modal-content label {
  display: block;
  margin-bottom: 5px;
}
.modal-content input,
.modal-content select {
  width: 100%;
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
  box-sizing: border-box;
}
.modal-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 20px;
}
.modal-actions button {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.modal-actions button:first-child {
  background-color: #4CAF50;
  color: white;
}
.modal-actions button:last-child {
  background-color: #f44336;
  color: white;
}

/* 授权历史 */
.filter-bar {
  display: flex;
  gap: 10px;
  margin-bottom: 15px;
}
.filter-bar select {
  flex: 1;
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
}
.filter-bar button {
  padding: 8px 16px;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.auth-record {
  border: 1px solid #ddd;
  padding: 10px;
  margin-bottom: 10px;
  border-radius: 4px;
}
.record-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 5px;
}
.status-active { color: green; }
.status-revoked { color: red; }
.auth-record button {
  padding: 6px 12px;
  background-color: #f44336;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
</style>