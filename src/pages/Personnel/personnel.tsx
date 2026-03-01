// 人员管理界面
import {
  addUser,
  getUserList,
  queryUser,
  updateUser,
  updateUserStatus,
} from '@/services/personnel/personnel';
import {
  Button,
  Form,
  Input,
  Modal,
  Radio,
  Select,
  Table,
  message,
} from 'antd';
import { useEffect, useState } from 'react';


interface UserData {
  username: string;
  realName: string;
  phone: string;
  status: number;
}
const personnel = () => {
  const [form] = Form.useForm(); // 获取表单实例

  const [dataSource, setDataSource] = useState<UserData[]>([]);
  // 设置页码初始数据
  const [currentPage, setCurrentPage] = useState(1);
  const [pageSize, setPageSize] = useState(5);
  // 计算当前页的数据
  const getCurrentPageData = () => {
    const startIndex = (currentPage - 1) * pageSize;
    const endIndex = startIndex + pageSize;
    return dataSource.slice(startIndex, endIndex);
  };
  // 获取数据源
  const getData = async () => {
    const res = await getUserList();
    setDataSource(res.data);
  };
  // 当页面挂载时，获取数据源
  useEffect(() => {
    getData();
  },[]);
  // 定义表格列字段配置
  const columns = [
    {
      title: '登录账号',
      dataIndex: 'username',
    },
    {
      title: '人员姓名',
      dataIndex: 'realName',
    },
    {
      title: '手机号',
      dataIndex: 'phone',
    },
    {
      title: '状态',
      dataIndex: 'status',
      render: (text: any) => {
        return text === 1 ? '启用' : '停用';
      },
    },
    {
      title: '操作',
      dataIndex: 'action',
      render: (text: any, record: any) => {
        return (
          <>
            <Button
              color="primary"
              variant="text"
              onClick={() => modify(record)}
            >
              编辑
            </Button>
            {record.status === 1 ? (
              <Button
                color="danger"
                variant="text"
                onClick={() => showDeleteConfirm(record)}
              >
                停用
              </Button>
            ) : (
              <Button
                color="primary"
                variant="text"
                onClick={() => showDeleteConfirm(record)}
              >
                启用
              </Button>
            )}
          </>
        );
      },
    },
  ];
  // 设置一个变量来控制弹出框的显示和隐藏,默认不显示
  const [visible, setVisible] = useState(false);
  const [title, setTitle] = useState('');
  // 定义单选按钮
  const options = [
    {
      label: '启用',
      value: 1,
    },
    {
      label: '停用',
      value: 0,
    },
  ];
  // 定义新增按钮事件
  const add = () => {
    setVisible(true);
    setTitle('新增人员');
  };

  // 定义修改按钮事件
  const modify = (record: any) => {
    setVisible(true);
    setTitle('修改人员');

    form.setFieldsValue({
      PrName: record.realName,
      PrPhone: record.phone,
      pStatus: record.status,
    });
    form.setFieldValue('recordId', record.id);
  };
  // 确定事件
  const addConfirm = async () => {
    const values = await form.validateFields();
    if (title === '新增人员') {
      const phoneEists = dataSource.some(
        (item) => item.phone === values.PrPhone,
      );
      if (phoneEists) {
        message.warning('手机号已存在！');
        return;
      }
      let serial = String(dataSource.length + 1).padStart(4, '0');
      const userData = {
        username: 'YZ' + serial,
        realName: values.PrName,
        phone: values.PrPhone,
        status: values.pStatus,
      };
      await addUser(userData);
      // await getData(); // 刷新数据
      
      const newData = [...dataSource];
      newData.push(userData);
      setDataSource(newData);
      // 添加成功后，清空表单数据
      form.resetFields();
      setVisible(false);
    } else {
      // 修改  
      const recordId = form.getFieldValue('recordId');
      const userData = {
        id: recordId,
        realName: values.PrName,
        phone: values.PrPhone,
        status: values.pStatus,
      };
      await updateUser(userData);
      query();
      setVisible(false);
    }
  };
  // 启用和禁用
  const showDeleteConfirm = (record: any) => {
    Modal.confirm({
      title: '提示',
      content: `确定要${record.status === 1 ? '停用' : '启用'}吗?`,
      okText: '确定',
      cancelText: '取消',
      onOk: async () => {
        // 删除
        // const res = await deleteUser(record.id);
        await updateUserStatus({
          id: record.id,
          status: record.status === 1 ? 0 : 1,
        });
        query();
      },
    });
  };
  // 条件查询
  const query = async () => {
    const values = await form.validateFields();
    const queryData = {
      realName: values.name,
      phone: values.phone,
      status: values.status,
    };
    const res = await queryUser(queryData);
    const newData = res.data.map((item: any) => ({
      id: item.id,
      username: item.username,
      realName: item.realName,
      phone: item.phone,
      status: item.status,
    }));
    setDataSource(newData);
  };
  // 重置
  const reset = () => {
    form.resetFields();
    // getData();
  };
  // 定义弹出框校验规则
  const nameRules = [
    { required: true, message: '请输入人员姓名' },
    { max: 10, message: '姓名长度不能大于10位' },
  ];
  const phoneRules = [
    { required: true, message: '请输入手机号' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的11位手机号' },
  ];
  const handelCancel = () => {
    setVisible(false);
    form.resetFields();
  };
  return (
    <>
      {/* 表单范围 */}
      <Form form={form} layout="inline" style={{ padding: '20px' }}>
        <Form.Item label="人员姓名" name="name">
          <Input placeholder="请输入人员姓名" />
        </Form.Item>
        <Form.Item label="手机号" name="phone">
          <Input placeholder="请输入人员手机号" />
        </Form.Item>
        {/* 状态 */}
        <Form.Item label="状态" name="status">
          <Select placeholder="全部">
            <Select.Option value="">全部</Select.Option>
            <Select.Option value="1">启用</Select.Option>
            <Select.Option value="0">停用</Select.Option>
          </Select>
        </Form.Item>
        <Form.Item>
          <Button type="primary" onClick={query}>
            查询
          </Button>
          <Button style={{ marginLeft: '10px' }} onClick={reset}>
            重置
          </Button>
        </Form.Item>
      </Form>
      <Form>
        <Form.Item style={{ marginTop: '10px', paddingLeft: '20px' }}>
          <Button type="primary" onClick={add}>
            新增
          </Button>
        </Form.Item>
      </Form>
      <Table
        dataSource={getCurrentPageData()}
        columns={columns}
        style={{ padding: '10px' }}
        pagination={{
          current: currentPage,
          pageSize: pageSize,
          total: dataSource.length,
          pageSizeOptions: ['5', '10', '15'],
          showSizeChanger: true,
          showQuickJumper: true,
          onChange: (current, pageSize) => {
            setCurrentPage(current);
            setPageSize(pageSize);
          },
        }}
      />
      {/* 弹出框 */}
      <Modal
        title={title}
        open={visible}
        onOk={() => addConfirm()}
        onCancel={() => handelCancel()}
      >
        <Form
          form={form}
          layout="horizontal"
          labelCol={{ span: 4 }}
          wrapperCol={{ span: 14 }}
        >
          <Form.Item
            label="人员姓名"
            name="PrName"
            style={{ marginTop: '20px' }}
            rules={nameRules}
          >
            <Input placeholder="请输入" />
          </Form.Item>
          <Form.Item label="手机号" name="PrPhone" rules={phoneRules}>
            <Input placeholder="请输入" />
          </Form.Item>
          <Form.Item
            label="人员状态"
            name="pStatus"
            rules={[{ required: true, message: '请选择人员状态' }]}
          >
            <Radio.Group block options={options} defaultValue="启用" />
          </Form.Item>
        </Form>
      </Modal>
    </>
  );
};
export default personnel;
