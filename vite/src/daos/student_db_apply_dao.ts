import ToolRequest from '@/base/newToolAxios'
import RequestOption from '@/base/RequestOption'
import { getActToolUrl } from '@/base/constant'

const tr = new ToolRequest()

export default class StudentDbApplyDao {
    /**
     * 获取所有学生数据库申请
     */
    async listStudentApplications() {
        const ro = new RequestOption()
        return await tr.get(getActToolUrl(), {
            action: 'listStudentApplications'
        }, ro)
    }

    /**
     * 授权学生数据库申请
     */
    async authorizeStudentApplication(id: number, status: string) {
        const ro = new RequestOption()
        return await tr.get(getActToolUrl(), {
            action: 'authorizeStudentApplication',
            id: id,
            status: status
        }, ro)
    }

    /**
     * 提交学生自建数据库申请
     */
    async submitStudentDatabaseApplication(data: any) {
        const ro = new RequestOption()
        return await tr.post(getActToolUrl(), {
            action: 'submitStudentDatabaseApplication',
            ...data
        }, ro)
    }

    /**
     * 查询数据库账号密码
     */
    async getUserPasswordByDatabaseName(databaseName: string) {
        const ro = new RequestOption()
        return await tr.get(getActToolUrl(), {
            action: 'getUserPasswordByDatabaseName',
            databaseName
        }, ro)
    }
}

// 导出实例方法
const studentDbApplyDao = new StudentDbApplyDao()

export function listStudentApplications() {
    return studentDbApplyDao.listStudentApplications()
}

export function authorizeStudentApplication(id: number, status: string) {
    return studentDbApplyDao.authorizeStudentApplication(id, status)
}

export function submitStudentDatabaseApplication(data: any) {
    return studentDbApplyDao.submitStudentDatabaseApplication(data)
}

export function getUserPasswordByDatabaseName(databaseName: string) {
    return studentDbApplyDao.getUserPasswordByDatabaseName(databaseName)
}
