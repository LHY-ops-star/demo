// 字典界面
import TypeManage from '@/components/dictionaryItem/index';
import { queryDictTypeList } from '@/services/Dictionary/dictionary';
import { Menu, Splitter } from 'antd';
import { useMemo, useState,useEffect } from 'react';

interface MenuItem {
  key: string;
  label: string; 
  [key: string]: any; // 允许其他属性
}
const Dictionary = () => {
  
  // 定义分类列表数据源
  const [dataSource, setDataSource] = useState<MenuItem[]>([]);
  // 设置一个title
  const [title, setTitle] = useState('');
  const [key, setKey] = useState<string>('1');
  // 在渲染前转换数据格式
 // 在组件挂载时获取数据并设置初始值
  useEffect(() => {
    const menuItems = async () => {
        const res = await queryDictTypeList();
        const transformedData = res.data.map((item: any) => ({ 
          key: item.id.toString(),
          label: item.dictName 
        }));
        setDataSource(transformedData);

        // 数据加载完成后，设置第一个项目为默认选中项
        if (transformedData.length > 0) {
          const firstItem = transformedData[0];
          console.log(firstItem.label)
          setKey(firstItem.key);
          setTitle(firstItem.label);
        }
    };

    menuItems();
  }, []);
  // 选中菜单项时，设置title
  const onSelect = (key: string) => {
    // 更安全的查找方式，不依赖数组顺序
    const item = dataSource.find((item) => item.key === key);
    if (item) {
      console.log(item.label);
      setTitle(item.label);
      setKey(key); // 更新选中状态
    }
  };
  // 使用 useMemo 确保每次 title 变化时都重新渲染子组件
  //  只有当 key 或 title 变化时，才重新创建 <TypeManage> 组件
  // 这样可以确保当菜单项变化时，子组件一定会重新渲染
  const typeManageElement = useMemo(
    () => <TypeManage key={key} id={parseInt(key)} label={title} />,
    [key, title],
  );
  return (
    <>
      <Splitter
        style={{ height: 680, boxShadow: '0 0 10px rgba(0, 0, 0, 0.1)' }}
      >
        <Splitter.Panel size="10%">
          <Menu
            selectedKeys={[key]} // 状态管理状态项
            mode="inline" // 菜单模式：inline=垂直内联
            items={dataSource}
            onSelect={(e) => onSelect(e.key)}
          />
        </Splitter.Panel>
        <Splitter.Panel>{typeManageElement}</Splitter.Panel>
      </Splitter>
    </>
  );
};
export default Dictionary;
