// 字典分类接口
import { request } from '@umijs/max';

// 字典分类查询
export const queryDictTypeList = () =>{
    return request(
        '/dict-type/list',
        {method:'GET'}
    )
};
// 根据id查询字典类型详细内容
export const queryContent = (id:any) => {
    return request(
        '/dict-data/listByTypeId',
        {method:'GET',params:{
            dictId:id
        }}
    )
}
// 字典分类下数据添加
export const addDictData = (data:any) => {
    return request(
        '/dict-data/add',
        {method:'POST',data}
    )
}
// 字典分类下模糊查询
export const queryDictData = (params:any) => {
    return request(
        '/dict-data/listByCondition',
        {method:'GET',params}
    )
}
// 改变状态
export const changeStatus = (data:any) => {
    return request(
        '/dict-data/updateStatus',
        {method:'PUT',data}
    )
}