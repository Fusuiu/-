<template>
  <div class="db-application-form">
    <h2>学生自建数据库申请</h2>
    <form @submit.prevent="handleSubmit">
      <!-- 数据库名称 -->
      <div class="form-item">
        <label for="dbName">数据库名称：</label>
        <input 
          type="text" 
          id="dbName" 
          v-model="form.dbName" 
          placeholder="请输入数据库名称" 
          required
        >
      </div>

      <!-- 用途 -->
      <div class="form-item">
        <label for="usage">用途：</label>
        <textarea 
          id="usage" 
          v-model="form.usage" 
          rows="3" 
          placeholder="请简要说明数据库用途" 
          required
        ></textarea>
      </div>

      <!-- 数据类型 -->
      <div class="form-item">
        <label for="dataType">数据类型：</label>
        <select id="dataType" v-model="form.dataType" required>
          <option value="">请选择</option>
          <option value="MySQL">MySQL</option>
          <option value="Oracle">Oracle</option>
          <option value="SQL Server">SQL Server</option>
          <option value="PostgreSQL">PostgreSQL</option>
          <option value="MongoDB">MongoDB</option>
          <option value="其他">其他</option>
        </select>
      </div>

      <!-- 提交按钮 -->
      <div class="form-item">
        <button type="submit">提交申请</button>
      </div>
    </form>
  </div>
</template>

<script>
export default {
  data() {
    return {
      form: {
        dbName: '',   // 数据库名称
        usage: '',    // 用途
        dataType: ''  // 数据类型
      }
    }
  },
  methods: {
    handleSubmit() {
      // 可在此补充：调用接口提交 form 数据到后端
      console.log('提交数据：', this.form)
      alert('申请提交成功！\n\n' + JSON.stringify(this.form, null, 2))
    }
  }
}
</script>

<style>
/* 基础重置与布局 */
.db-application-form {
  width: 400px;
  margin: 40px auto;
  padding: 20px;
  border: 1px solid #ccc;
  border-radius: 6px;
  background: #fff;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

/* 标题样式 */
.db-application-form h2 {
  margin: 0 0 20px;
  font-size: 18px;
  text-align: center;
  color: #333;
}

/* 表单项容器 */
.form-item {
  margin-bottom: 16px;
}

/* 标签样式 */
.form-item label {
  display: block;
  margin-bottom: 6px;
  font-size: 14px;
  color: #666;
}

/* 输入框通用样式 */
.form-item input,
.form-item textarea,
.form-item select {
  width: 100%;
  padding: 8px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: 4px;
  box-sizing: border-box;
}

/* 提交按钮 */
.form-item button {
  padding: 10px 20px;
  background: #4CAF50;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.form-item button:hover {
  background: #45a049;
}
</style>