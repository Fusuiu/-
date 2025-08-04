// vite/src/daos/teacher_dao.ts
import ToolRequest from '@/base/newToolAxios'
import RequestOption from '@/base/RequestOption'
import { getActToolUrl } from '@/base/constant'
import axios from 'axios'
const tr = new ToolRequest()

export default class TeacherDao {
    /**
     * 获取公共数据库元数据
     */
    async listPublicDbApplies() {
        const ro = new RequestOption()
        return await tr.get(getActToolUrl(), {
            action: 'listPublicDbApplies'
        }, ro)
    }
}

export function submitPublicDbCheckApply(params: { 
  reason: string, 
  apply_tablename: string, 
  status?: string, 
  applicant_type?: string, 
  created_at?: string 
}) {
    const ro = new RequestOption()
    return tr.post(getActToolUrl(), {
        action: 'submitPublicDbCheckApply',
        ...params
    }, ro)
}

export function listPublicDbCheckApply() {
    const ro = new RequestOption()
    return tr.get(getActToolUrl(), {
        action: 'listPublicDbCheckApply'
    }, ro)
}

// 获取某个表的字段元数据
export function getColumnMetaByTable(tableName: string) {
    // 这里假设你的后端接口是 /runTool?action=listColumnMetaByTable&tableName=xxx
    // 如果是 /api/publicdb/listColumnMetaByTable?tableName=xxx，请自行调整
    const ro = new RequestOption()
    return tr.get(getActToolUrl(), {
        action: 'listColumnMetaByTable',
        tableName
    }, ro)
}

export function cancelPublicDbCheckApply(apply_tablename: string) {
    const ro = new RequestOption()
    return tr.post(getActToolUrl(), {
        action: 'deleteByApplyTablename',
        apply_tablename
    }, ro)
}

export function listTeacherDatabaseApplications() {
    const ro = new RequestOption()
    return tr.get(getActToolUrl(), {
        action: 'listTeacherDatabaseApplications'
    }, ro)
}

export function submitTeacherDatabaseApplication(params: { db_name: string, db_desc?: string, db_type: string }) {
    const ro = new RequestOption()
    return tr.post(getActToolUrl(), {
        action: 'submitTeacherDatabaseApplication',
        ...params
    }, ro)
}

export function deleteTeacherDatabaseApplication(id: number) {
    const ro = new RequestOption()
    return tr.post(getActToolUrl(), {
        action: 'deleteTeacherDatabaseApplication',
        id
    }, ro)
}





