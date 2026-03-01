import{useState} from 'react';


const demo = () => {
    const [count,setCount] = useState(0);
    const [style,setStyle] = useState({
        color:'black',
    });
    const add = () => {
        setCount(count+1);
        setStyle({
            color:'red',
        })
    }

    return(
        <>
            <div style={style}>
                {count}
            </div>
            <button onClick={add}>点击加1</button>
        </>
    )
}

export default demo;