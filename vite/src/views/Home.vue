<template>
  <!-- 整体页面 -->
  <a-layout style="min-height: 100vh">
    <template v-if="isTeacher">
      <a-layout>
        <!-- 侧边栏 -->
        <a-layout-sider v-model:collapsed="collapsed" collapsible>
          <div class="logo" style="padding: 20px;">
            <img src="@/assets/feiyuan.jpg" style="width: 100%;" />
          </div>
          <a-menu v-model:selectedKeys="selectedKeys" theme="dark" mode="inline">
            <a-menu-item key="teacherapplystudentdb">
              <smile-outlined />
              <span @click="currentPage = 'teacherapplystudentdb'">教师授权学生自建数据库申请</span>
            </a-menu-item>
            <a-menu-item key="teacherdbapplicationlist">
              <smile-outlined />
              <span @click="currentPage = 'teacherdbapplicationlist'">教师自建数据库申请记录</span>
            </a-menu-item>
            <a-menu-item key="publicdbapply">
              <smile-outlined />
              <span @click="currentPage = 'publicdbapply'">教师端申请查看</span>
            </a-menu-item>
          </a-menu>
        </a-layout-sider>
        <!-- 右侧内容 -->
        <a-layout>
          <a-layout-header class="header" />
          <a-layout-content style="margin: 0 16px">
            <TeacherApplyStudentDb v-if="currentPage === 'teacherapplystudentdb'" />
            <TeacherDbApplicationList v-else-if="currentPage === 'teacherdbapplicationlist'" />
            <PublicDbApply v-else-if="currentPage === 'publicdbapply'" />
          </a-layout-content>
          <a-layout-footer style="text-align: center">
            copyright © 2008-2023 粤ICP备10066694号 版权所有：广州市飞元信息科技有限公司
          </a-layout-footer>
        </a-layout>
      </a-layout>
    </template>
    <template v-else-if="isStudent">
      <a-layout>
        <!-- 侧边栏 -->
        <a-layout-sider v-model:collapsed="collapsed" collapsible>
          <div class="logo" style="padding: 20px;">
            <img src="@/assets/feiyuan.jpg" style="width: 100%;" />
          </div>
          <a-menu v-model:selectedKeys="selectedKeys" theme="dark" mode="inline">
            <a-menu-item key="studentdbapplication">
              <smile-outlined />
              <span @click="currentPage = 'studentdbapplication'">学生端自建数据库</span>
            </a-menu-item>
          </a-menu>
        </a-layout-sider>
        <!-- 右侧内容 -->
        <a-layout>
          <a-layout-header class="header" />
          <a-layout-content style="margin: 0 16px">
            <StudentDbapplication v-if="currentPage === 'studentdbapplication'" />
          </a-layout-content>
          <a-layout-footer style="text-align: center">
            copyright © 2008-2023 粤ICP备10066694号 版权所有：广州市飞元信息科技有限公司
          </a-layout-footer>
        </a-layout>
      </a-layout>
    </template>
    <template v-else-if="isAdmin">
      <a-layout>
        <!-- 侧边栏 -->
        <a-layout-sider v-model:collapsed="collapsed" collapsible>
          <div class="logo" style="padding: 20px;">
            <img src="@/assets/feiyuan.jpg" style="width: 100%;" />
          </div>
          <a-menu v-model:selectedKeys="selectedKeys" theme="dark" mode="inline">
            <a-menu-item key="databaseapplylist">
              <smile-outlined />
              <span @click="currentPage = 'databaseapplylist'">管理员数据库申请列表</span>
            </a-menu-item>
          </a-menu>
        </a-layout-sider>
        <!-- 右侧内容 -->
        <a-layout>
          <a-layout-header class="header" />
          <a-layout-content style="margin: 0 16px">
            <DatabaseApplyList v-if="currentPage === 'databaseapplylist'" />
          </a-layout-content>
          <a-layout-footer style="text-align: center">
            copyright © 2008-2023 粤ICP备10066694号 版权所有：广州市飞元信息科技有限公司
          </a-layout-footer>
        </a-layout>
      </a-layout>
    </template>
    <template v-else>
      <!-- 左侧侧栏 -->
      <a-layout-sider v-model:collapsed="collapsed" collapsible>
        <div class="logo" style="padding: 20px;">
          <img src="@/assets/feiyuan.jpg" style="width: 100%;" />
        </div>
        <a-menu v-model:selectedKeys="selectedKeys" theme="dark" mode="inline">
         <!-- <a-menu-item key="1">
            <pie-chart-outlined />
            <span @click=" router.push('/dish');">菜品管理</span>
          </a-menu-item>-->

          <!-- <a-menu-item key="2">
            <smile-outlined />
            <span @click="showRouter = false"> 父子组件切换页面</span>
          </a-menu-item> -->

          <!--<a-menu-item key="2">
            <smile-outlined />
            <span @click=" router.push('/card');"> 路由切换页面</span>
          </a-menu-item>-->

          <!--<a-menu-item key="3">
            <smile-outlined />
            <span @click=" router.push('/page');"> 申请页面 </span>
          </a-menu-item>-->

          <a-menu-item key="8">
            <smile-outlined />
            <span @click=" router.push('/studentdbapplication');"> 学生端自建数据库 </span>
          </a-menu-item>
          

          <a-menu-item key="5">
            <smile-outlined />
            <span @click=" router.push('/teacherdbapplicationlist');"> 教师端自建数据库 </span>
          </a-menu-item>

          <a-menu-item key="6">
            <smile-outlined />
            <span @click=" router.push('/publicdbapply');"> 教师端申请查看 </span>
          </a-menu-item>

          <a-menu-item key="7">
            <smile-outlined />
            <span @click=" router.push('/teacherapplystudentdb');"> 教师端授权学生申请 </span>
          </a-menu-item>
          
          <!--<a-menu-item key="9">
            <smile-outlined />
            <span @click=" router.push('/filemanagement');"> 上传文件 </span>
          </a-menu-item>-->
        
          <a-menu-item key="10">
            <smile-outlined />
            <span @click=" router.push('/databaseapplylist');">  管理员数据库申请列表 </span>
          </a-menu-item>

          
      </a-menu>
      </a-layout-sider>

      <!-- 右侧页面 -->
      <a-layout>
        <!-- 右侧头部 -->
        <a-layout-header class="header">
          <div class="user-info" v-if="getUserName()">
            <span style="font-size: 23px;"> 当前用户：{{ getUserName() }} </span>
          </div>
        </a-layout-header>

        <!-- 右侧主要内容 -->
        <a-layout-content style="margin: 0 16px">
          <!-- 显示子路由 -->
          <router-view :key="$route.fullPath"></router-view>
          <!-- <PCCard v-else></PCCard> -->
        </a-layout-content>

        <!-- 右侧底部 -->
        <a-layout-footer style="text-align: center">
          copyright © 2008-2023 粤ICP备10066694号 版权所有：广州市飞元信息科技有限公司
        </a-layout-footer>
      </a-layout>
    </template>
  </a-layout>
</template>
<script lang="ts" setup>
import { getUserName } from '@/base/constant';
import { SmileOutlined, PieChartOutlined,UserOutlined } from '@ant-design/icons-vue';
import { ref, watch } from 'vue';
import { useRouter } from 'vue-router';
import TeacherApplyStudentDb from './TeacherApplyStudentDb.vue'
import TeacherDbApplicationList from './TeacherDbApplicationList.vue'
import PublicDbApply from './PublicDbApply.vue'
import StudentDbapplication from './StudentDbapplication.vue'
import DatabaseApplyList from './DatabaseApplyList.vue'

const router = useRouter();

const accessToken = ((window as any).g_accessToken || '').toString()
const isTeacher = /^\d{7}$/.test(accessToken)
const isStudent = /^\d{12}$/.test(accessToken)
const isAdmin = typeof accessToken === 'string' && accessToken.toLowerCase() === 'root'

const collapsed = ref<boolean>(false);
const selectedKeys = ref<string[]>(['databaseapplylist'])
const currentPage = ref('databaseapplylist')

// 初始化 currentPage 和 selectedKeys
if (isTeacher) {
  currentPage.value = 'teacherapplystudentdb'
  selectedKeys.value = ['teacherapplystudentdb']
} else if (isStudent) {
  currentPage.value = 'studentdbapplication'
  selectedKeys.value = ['studentdbapplication']
} else if (isAdmin) {
  currentPage.value = 'databaseapplylist'
  selectedKeys.value = ['databaseapplylist']
}

// 保持侧边栏选中状态与页面同步
watch(currentPage, (val) => {
  selectedKeys.value = [val]
})
</script>


<style scoped>
.header {
  background: linear-gradient(to right, white, rgb(117, 128, 205), #4384df);
  padding: 0 !important;
  display: flex;
  margin-bottom: 5px;
  height: 75px;

  span {
    font-size: 30px;
    font-weight: 700;
    font-family: 楷体;
    margin-top: 5px;
  }

}

.user-info {
  display: flex;
  flex-direction: column;
  margin-left: auto;
  padding-right: 20px;
}
</style>