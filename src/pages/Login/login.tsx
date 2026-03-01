import { userLogin } from '@/services/login/userLogin';
import { useNavigate } from '@umijs/max';
import { Button, Form, Input, Splitter } from 'antd';
const Login = () => {

  // 路由跳转---编程式跳转
  const goLogin = useNavigate();
  // 定义账号密码规则
  const useRules = [
    { required: true, message: '请输入账号！' },
    { max: 20, message: '账号长度不能大于20位！' },
  ];
  const pasRules = [
    { required: true, message: '请输入密码！' },
    { max: 20, message: '密码长度不能大于20位！' },
  ];
  const [form] = Form.useForm(); // 获取表单实例
  const handleLogin = async () => {
    const values = await form.validateFields(); // 获取表单数据
    const username = values.username;
    const password = values.password;
    console.log(username, password);
    const res = await userLogin({ username, password });
    const token = {
      username: res.data.user.username,
      token: res.data.token,
      lastTime: res.data.user.last_login_time,
    };
    localStorage.setItem('token', JSON.stringify(token));
    // 跳转到首页
    goLogin('/home');

  };
  return (
    <>
      <h2 style={{ textAlign: 'center' }}>欢迎您登录智慧养殖系统</h2>
      {/* 登录面板 */}
      <Splitter
        style={{
          height: 350,
          width: 500,
          borderRadius: '15px',
          boxShadow: '0 0 10px rgba(0, 0, 0, 0.1)',
          margin: '100px auto',
        }}
      >
        <Splitter.Panel>
          <h3 style={{ textAlign: 'center', marginTop: '20px' }}>登录</h3>
          {/* 登录表单 */}
          <Form
            form={form} // 绑定表单实例
            layout="horizontal"
            labelCol={{ span: 6 }} // 标签占用6份（总共24份）
            wrapperCol={{ span: 14 }} // 输入框区域占用16份
            style={{ marginTop: '40px', padding: '0 20px' }}
          >
            <Form.Item label="用户名" name="username" rules={useRules}>
              <Input placeholder="请输入用户名" />
            </Form.Item>
            <Form.Item label="密码" name="password" rules={pasRules}>
              <Input.Password placeholder="请输入密码" />
            </Form.Item>
            <Form.Item
              wrapperCol={{ offset: 6 }} // 左侧偏移量 6份
            >
              <Button
                type="primary"
                style={{ width: 270 }}
                onClick={handleLogin}
              >
                登录
              </Button>
            </Form.Item>
            {/* 注册跳转 */}
            <Form.Item wrapperCol={{ offset: 6 }}>
              {/* 还没有账号? */}
              <a href="#">还没有账号?</a>
            </Form.Item>
          </Form>
        </Splitter.Panel>
      </Splitter>
    </>
  );
};

export default Login;
