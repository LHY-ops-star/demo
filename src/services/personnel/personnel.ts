// 人员管理接口请求
import { request } from '@umijs/max';

// 获取人员列表
export const getUserList = () => {
  return request(
    '/user/list',
    { method: 'GET' },
  );
};
// 新增人员
export const addUser = (data: any) => {
    return request(
        '/user/add',
        { method: 'POST', data }
    )
}
// 修改人员
export const updateUser = (data:any)=>{
    return request(
        '/user/update',
        {method:'PUT',data}
    )
}
// 修改人员状态
export const updateUserStatus = (data:any)=>{
    return request(
        '/user/updateStatus',
        {method:'PUT',data}
    )
}
// 条件查询人员
export const queryUser = (params:any)=>{
    return request(
        '/user/query',
        {method:'GET',params}
    )
}
 