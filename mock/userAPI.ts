const users = [
  { id: 0, name: 'Umi', nickName: 'U', gender: 'MALE' },
  { id: 1, name: 'Fish', nickName: 'B', gender: 'FEMALE' },
];

export default {
  'GET /api/v1/queryUserList': (req: any, res: any) => {
    res.json({
      success: true,
      data: { list: users },
      errorCode: 0,
    });
  },
  'PUT /api/v1/user/': (req: any, res: any) => {
    res.json({
      success: true,
      errorCode: 0,
    });
  },
  // 登录
  'POST /api/v1/user/login': (req: any, res: any) => {
    res.json({
      code: 100200,
      message: '登录成功',
      data: {
        token: 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...',
        lastLoginTime: '2025-01-01 00:00:00',
        userName: 'admin',
      },
    });
  },
  // 登录失败
  'POST /api/v1/user/loginError': (req: any, res: any) => {
    res.json({
      code: 100400,
      message: '用户名或密码错误',
    });
  },
  // 用户列表查询
  'GET /api/v1/user/list': (req:any, res:any) => {
    res.json({
      code: 100200,
      message: '',
      data: [
        {
          id: 1,
          username: '_aop:&88=D',
          name: '世浩轩',
          phone: '18956813923',
          status: 1,
        },
        {
          id: 2,
          username: "%,<z8'R|6",
          name: '鄞鑫',
          phone: '16804377005',
          status: 1,
        },
      ],
    });
  },
  // 新增用户
  'POST /api/v1/user/add': (req:any, res:any) => {
    res.json({
      code: 100200,
      message: '添加成功',
    });
  },
  // 修改用户
  'PUT /api/v1/user/update': (req:any, res:any) => {
    res.json({
      code: 100200,
      message: '修改成功',
    });
  },
  // 修改用户状态
  'PUT /api/v1/user/updateStatus': (req:any, res:any) => {
    res.json({
      code: 100200,
      message: '修改成功',
    });
  },
  // 条件查询
  'POST /api/v1/user/query': (req:any, res:any) => {
    res.json({
      code: 100200,
      message: '',
      data: [
        {
          id: 1,
          username: '_aop:&0238=D',
          name: '中山',
          phone: '18956813923',
          status: 1,
        },
        {
          id: 2,
          username: "%,<z813'R|6",
          name: '张灿',
          phone: '16804377005',
          status: 0,
        }
      ]
    })
  },
  // 字典分类查询
  'GET /api/v1/dict-type/list': (req:any, res:any) => {
    res.json({
      code: 100200,
      message: '',
      data: [
        {
          id: 1,
          name: '用户管理',
          code: 'user',
          status: 1,
        },
        {
          id: 2,
          name: '权限管理',
        }
      ]
    })
  }
};
