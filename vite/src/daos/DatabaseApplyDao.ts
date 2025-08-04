import ToolRequest from '@/base/newToolAxios';
import RequestOption from '@/base/RequestOption';
import { getActToolUrl } from '@/base/constant';

const tr = new ToolRequest();

export default class DatabaseApplyDao {
    /**
     * 获取所有数据库申请信息
     * @returns
     */
    async listAll() {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'list'
        }, ro);
    }

    /**
     * 授权通过
     * @param id 申请信息的ID
     * @returns
     */
    async approve(id: number) {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'approve',
            id: id
        }, ro);
    }

    /**
     * 授权拒绝
     * @param id 申请信息的ID
     * @returns
     */
    async reject(id: number) {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'reject',
            id: id
        }, ro);
    }

    /**
     * 撤销授权
     * @param id 申请信息的ID
     * @returns
     */
    async revokeAuthorization(id: number) {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'revokeAuthorization',
            id: id
        }, ro);
    }

    /**
        * 获取所有 db_database 表中的数据
        * @returns
        */
    async getAllDbDatabaseInfo() {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'getAllDbDatabaseInfo'
        }, ro);
    }

}