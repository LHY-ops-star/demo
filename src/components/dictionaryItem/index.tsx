import {
  addDictData,
  queryContent,
  queryDictData,
  changeStatus
} from '@/services/Dictionary/dictionary';
import { Button, Form, Input, Modal, Select, Table } from 'antd';
import { useEffect, useState } from 'react';

interface props {
  id: number;
  label: string;
}
interface dataSourceType {
  id: number;
  name: string;
  status: number;
}
const typeManage = (props: props) => {
  // 定义title
  const [title, setTitle] = useState<string>(props.label);
  // 初始化数据
  const [dataSource, setDataSource] = useState<dataSourceType[]>([]);
  const res = async () => {
    console.log(props.id);
    const data = await queryContent(props.id);
    const Source = data.data.map((item: any) => ({
      id: item.id,
      name: item.dictValue,
      status: item.status,
    }));
    setDataSource(Source === null ? [] : Source);
  };
  useEffect(() => {
    setTitle(props.label);
    res();
  }, [props.label]);
  // 获取表单实例
  const [form] = Form.useForm();
  // 定义columns
  const columns = [
    {
      title: `${title}`,
      dataIndex: 'name',
    },
    {
      title: '状态',
      dataIndex: 'status',
      render: (text: any) => {
        return text === 1 ? '启用' : '禁用';
      },
    },
    {
      title: '操作',
      dataIndex: 'action',
      render: (text: any, record: any) => {
        return record.status === 1 ? (
          <Button color="danger" variant="text" onClick={() => stop(record)}>
            停用
          </Button>
        ) : (
          <Button color="primary" variant="text" onClick={() => start(record)}>
            启用
          </Button>
        );
      },
    },
  ];

  // 弹出框显示隐藏
  const [visible, setVisible] = useState(false);
  // 新增按钮事件
  const add = () => {
    setVisible(true);
  };
  // 查询按钮事件
  const search = async () => {
    const values = await form.validateFields();
    const data = {
      dictId: props.id,
      dictValue: values.name,
      status: values.status,
    };
    const res = await queryDictData(data);
    const newData = res.data.map((item: any) => ({
      id: item.id,
      name: item.dictValue,
      status: item.status,
    }));
    // 替换整个数据源，而非追加
    setDataSource(newData);
  };
  // 新增确认
  const addOk = async () => {
    console.log('我是测试代码');
    const values = await form.validateFields();
    const data = {
      dictId: props.id,
      dictValue: values.DictName,
    };
    await addDictData(data);
    res();
    setVisible(false);
  };
  // 停用
  const stop = (record: any) => {
    Modal.confirm({
      title: '提示',
      content: '确定要停用吗？',
      okText: '确定',
      cancelText: '取消',
      onOk: async() => {
        await changeStatus({
          id: record.id,
          status: 0,
        });
        search()
      },
    });
  };
  // 启用
  const start = (record: any) => {
    Modal.confirm({
      title: '提示',
      content: '确定要启用吗？',
      okText: '确定',
      cancelText: '取消',
      onOk: async() => {
        // 启用
        await changeStatus({
          id: record.id,
          status: 1,
        });
        search()
      },
    });
  };
  // 重置
  const reset = () => {
    form.resetFields();
  };
  // 分页
  const [pageSize, setPageSize] = useState(5);
  const [current, setCurrent] = useState(1);

  const getDataSource = () => {
    const startIndex = (current - 1) * pageSize;
    const endIndex = startIndex + pageSize;
    return dataSource.slice(startIndex, endIndex);
  }
  return (
    <>
      <Form form={form} layout="inline" style={{ padding: '20px' }}>
        <Form.Item label="名称:" name="name">
          <Input placeholder="请输入"></Input>
        </Form.Item>
        <Form.Item label="状态" name="status">
          <Select placeholder="全部">
            <Select.Option value="1">启用</Select.Option>
            <Select.Option value="0">禁用</Select.Option>
          </Select>
        </Form.Item>
        <Form.Item>
          <Button type="primary" onClick={search}>
            查询
          </Button>
          <Button style={{ marginLeft: '10px' }} onClick={reset}>重置</Button>
        </Form.Item>
      </Form>
      <Form>
        <Form.Item style={{ paddingLeft: '20px' }}>
          <Button type="primary" onClick={add}>
            新增字典值
          </Button>
        </Form.Item>
      </Form>
      <Table
        dataSource={getDataSource()}
        columns={columns}
        style={{ padding: '10px' }}
        pagination={{
          current: current,
          pageSize: pageSize,
          total: dataSource.length,
          pageSizeOptions: ['5', '10', '15'],
          showSizeChanger: true,
          showQuickJumper: true,
          onChange: (page, pageSize) => {
            setCurrent(page);
            setPageSize(pageSize);
          },
        }}
      />
      {/* 弹出框 */}
      <Modal
        title={'新增' + title}
        open={visible}
        onOk={addOk}
        onCancel={() => setVisible(false)}
      >
        <Form
          form={form}
          layout="horizontal"
          labelCol={{ span: 4 }}
          wrapperCol={{ span: 20 }}
        >
          <Form.Item
            label={`${title}`}
            rules={[
              {
                required: true,
                message: '不能为空！',
              },
            ]}
            name="DictName"
          >
            <Input placeholder="请输入"></Input>
          </Form.Item>
        </Form>
      </Modal>
    </>
  );
};

export default typeManage;
