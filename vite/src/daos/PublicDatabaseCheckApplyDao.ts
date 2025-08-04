import ToolRequest from '@/base/newToolAxios';
import RequestOption from '@/base/RequestOption';
import { getActToolUrl } from '@/base/constant';

const tr = new ToolRequest();

export default class PublicDatabaseCheckApplyDao {
    /**
     * 获取所有公共数据库查看申请信息
     * @returns
     */
    async listCheckApply() {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'listCheckApply'
        }, ro);
    }

    /**
     * 公共数据库查看申请授权通过
     * @param id 申请的 ID
     * @returns
     */
    async approveCheckApply(id: number) {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'approveCheckApply',
            id: id
        }, ro);
    }

    /**
     * 公共数据库查看申请授权拒绝
     * @param id 申请的 ID
     * @returns
     */
    async rejectCheckApply(id: number) {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'rejectCheckApply',
            id: id
        }, ro);
    }

    /**
     * 公共数据库查看申请撤销授权
     * @param id 申请的 ID
     * @returns
     */
    async revokeCheckApplyAuthorization(id: number) {
        const ro = new RequestOption();
        return await tr.get(getActToolUrl(), {
            action: 'revokeCheckApplyAuthorization',
            id: id
        }, ro);
    }
}