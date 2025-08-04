import { createRouter, createWebHashHistory, RouteRecordRaw } from 'vue-router'
import Home from '../views/Home.vue'
import Dish from '../views/Dish.vue'
import Card from '../views/RouterCard.vue'
import Page from '../views/Page.vue'
import Teacher from '../views/Teacher.vue'
import TeacherDbApplicationList from '@/views/TeacherDbApplicationList.vue'
import PublicDbApply from '@/views/PublicDbApply.vue'
import TeacherApplyStudentDb  from '@/views/TeacherApplyStudentDb.vue'
import StudentDbapplication from '@/views/StudentDbapplication.vue'
import FileResourceManagement from '@/views/FileResourceManagement.vue'
import DatabaseApplyList from '@/views/DatabaseApplyList.vue'

const routes: Array<RouteRecordRaw> = [
    {
        path: '/',
        name: 'home',
        redirect: '/dish',
        component: Home,

        // 子路由
        children: [
            {
                path: '/dish',
                name: 'dish',
                component: Dish
            },
            
            {
                path: '/databaseapplylist',
                name: 'databaseapplylist',
                component: DatabaseApplyList
            },
            {
                path: '/teacherapplystudentdb',
                name: 'teacherapplystudentdb',
                component: TeacherApplyStudentDb
            },
            {
                path: '/teacherdbapplicationlist',
                name: 'teacherdbapplicationlist',
                component: TeacherDbApplicationList
            },
            {
                path: '/publicdbapply',
                name: 'publicdbapply',
                component: PublicDbApply
            },
            {
                path: '/studentdbapplication',
                name: 'studentdbapplication',
                component: StudentDbapplication
            },
            {
                path: '/filemanagement',
                name: 'filemanagement',
                component: FileResourceManagement
            },
            {
                path: '/page',
                name: 'page',
                component: Page
            },
            {
                path: '/teacher',
                name: 'teacher',
                component: Teacher
            },
            {
                path: '/card',
                name: 'card',
                component: Card
            },
           
        ]
    },
]

const router = createRouter({
    history: createWebHashHistory(), // 最好使用WebHashHistory方式；如果使用WebHistory会非常麻烦，不建议使用这种方式
    routes
})

export default router
