import { request } from '@umijs/max';

// 登录请求

export const userLogin = (data: any) => {
    return request('/user/login', {
        method: 'POST',
        data
    })
}

// 登出