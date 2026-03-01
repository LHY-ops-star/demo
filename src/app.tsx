// 运行时配置
import avatar from '@/assets/img/avatar.jpg';
import { BlockOutlined, LogoutOutlined } from '@ant-design/icons';
import { history } from '@umijs/max';
import { Avatar, Dropdown, message } from 'antd';
// 全局初始化数据配置，用于 Layout 用户信息和权限初始化
// 更多信息见文档：https://umijs.org/docs/api/runtime-config#getinitialstate
// 引入图片
export async function getInitialState(): Promise<{
  name: string;
}> {
  return { name: '张三' };
}


export const layout = () => {
  return {
    logo: 'https://img.alicdn.com/tfs/TB1YHEpwUT1gK0jSZFhXXaAtVXa-28-27.svg',
    menu: {
      locale: false,
    },
    title: '农牧惠',
    layout: 'mix', // side,top,mix
    // logout: () => {
    //   console.log('退出登录');
    //   history.push('/');
    // },
    // 头像配置
    avatarProps: {
      render: () => {
        const tokenData = JSON.parse(localStorage.getItem('token') || '{}');
        return (
          <>
            <span>{tokenData.lastTime || ''}</span>
            <Dropdown
              menu={{
                items: [
                  {
                    key: 'logout', // 菜单唯一标识
                    icon: <LogoutOutlined />,
                    label: '退出登录',
                  },
                  {
                    key: 'settings',
                    icon: <BlockOutlined />,
                    label: '设置',
                  },
                ],
                // 菜单项点击事件处理
                onClick: async (item) => {
                  if (item.key === 'logout') {
                    // 退出登录逻辑
                    // 1. 清除本地 token
                    localStorage.removeItem('token');
                    // 2. 显示退出成功提示
                    message.success('退出登录成功');
                    // 3. 跳转到登录页
                    history.push('/');
                  }
                },
              }}
            >
              <div
                style={{
                  display: 'flex',
                  alignItems: 'center',
                  cursor: 'pointer',
                }}
              >
                {/* 用户头像 */}
                <Avatar size={24} src={avatar}></Avatar>
                {/* 用户名称 */}
                <span style={{ marginLeft: 2 }}>{tokenData.username || '用户'}</span>
              </div>
            </Dropdown>
          </>
        );
      },
    },
    // 颜色主题
    token: {
      // 侧边栏样式配置
      sider: {
        colorMenuBackground: '#fff', // 菜单背景色
        colorTextMenuTitle: '#333', // 菜单标题文字颜色
        colorTextMenu: '#333', // 菜单项文字颜色
        colorTextMenuSelected: '#1890FF', // 选中菜单项文字颜色
        colorTextMenuItemHover: '#1890FF', // 鼠标悬停菜单项文字颜色
        colorBgMenuItemHover: 'rgba(24, 144, 255, 0.1)', // 鼠标悬停菜单项背景色
        colorBgMenuItemSelected: 'rgba(24, 144, 255, 0.1)', // 选中菜单项背景色
      },
      // 头部样式配置
      header: {
        colorBgHeader: '#001529', // 头部背景色（深蓝色）
        colorHeaderTitle: '#FFFFFF', // 头部标题文字颜色
        heightLayoutHeader: 48, // 头部高度（单位：px）
        colorTextRightActionsItem: '#FFFFFF',
      },
      // 页面容器样式配置
      pageContainer: {
        paddingBlockPageContainerContent: 0, // 页面内容垂直内边距
        paddingInlinePageContainerContent: 0, // 页面内容水平内边距
      },
    },
  };
};

//request 配置项，用于管理从项目中发起的所有请求一些统一的配置
export const request = {
  baseURL: '/api', //统一的接口前缀，用于proxy代理的时候方便统一管理
  timeout: 30000, //请求超时时间
  /**
   * 请求头配置
   */
  // headers: {
  //   'Content-Type': 'application/json',
  // },
  /**
   * 请求拦截器，所有的请求最后发送出去之前，都要从这里过
   */
  requestInterceptors: [
    //请求拦截器是一个数组，数组中每一个函数 ，代表一个拦截器，
    // 拦截器的参数  url  表示页面请求地址；options表示请求的其他配置项
    (url: string, options: any) => {
      //将登录返回的用户凭证--token 在这里统一的添加到请求中
      // 1.从本地储存中获取用户凭据-token
      
      //把token添加到请求中 ，在请求的配置参数中把token添加进去
      const tokenData = JSON.parse(localStorage.getItem('token') || '{}');
      if ( tokenData.token) {
        //判断本地时候存在token ，是否登录
        //只有登录后，才给请求添加token
        console.log(tokenData.token)
        const headers = {
          ...options.headers,
          Authorization:'Bearer '+ tokenData.token, //Authorization 不是绝对固定的，这个是后端来定义和决定
        };
        return {
          url,
          options: { ...options, headers },
        };
      }

      return {
        url,
        options: { ...options, interceptors: true },
      };
    },
  ],
  /**
   * 响应拦截器 所有的请求数据返回的时候，都要从这过
   */
  responseInterceptors: [
    (response: any) => {
      // 统一的错误提示处理
      const { data } = response;
      if(data.code !== 100200){
        message.error(data.message);
        throw data.message;
      }
      // message.success(data.message);
      if(data.message){
        message.success(data.message);
      }
      return response;
    },
  ],
  /**
   * 错误处理
   */
  errorConfig: {
    // 错误处理
    errorHandler: (error: any) => {
      // 错误处理
      // message.error('请求失败');
    },
  },
};
