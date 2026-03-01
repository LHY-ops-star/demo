import { defineConfig } from '@umijs/max';

export default defineConfig({
  antd: {},
  access: {},
  model: {},
  initialState: {},
  request: {},
  mock:false,
  layout: {
    title: '@umijs/max',
  },
  routes: [
    // 登录界面
    {
      name:'登录-平台运营',
      path:'/',
      component:'./Login/login.tsx',
      layout: false
    },
    // 首页界面
    {
      name:'首页',
      path:'/home',
      component:'./Home/home.tsx'
    },
    // 字典界面
    {
      name:'基础配置',
      path:'/dictionary',
      // redirect:'/dictionary/list',
      routes: [
        {
          name:'字典管理',
          path:'/dictionary/list',
          component:'./Dictionary/dictionary.tsx'
        }
      ]  
    },
    // 人员管理
    {
      name:'员工管理',
      path:'/personnel',
      // redirect:'/personnel/list',
      routes:[
        {
          name:'人员管理',
          path:'/personnel/manage',
          component:'./Personnel/personnel.tsx'
        }
      ]
    }
  ],
    proxy: {
      '/api': {
        // target: 'http://10.62.117.160:8080',
        target:'http://localhost:8080',
        changeOrigin: true,
        pathRewrite: { '^/api': '/api/v1' }, 
      },
    },
  npmClient: 'pnpm',
});

