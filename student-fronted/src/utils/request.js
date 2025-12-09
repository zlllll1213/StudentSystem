import axios from 'axios'
import { ElMessage } from 'element-plus'

// 创建 axios 实例
const request = axios.create({
    baseURL: 'http://localhost:8081', // 后端地址
    timeout: 5000
})

// 响应拦截器：统一处理后端返回的结果
request.interceptors.response.use(
    response => {
        const res = response.data
        // 如果后端返回 code 不是 200，说明报错了
        if (res.code !== 200) {
            ElMessage.error(res.msg || '系统错误')
            return Promise.reject(new Error(res.msg || 'Error'))
        }
        return res
    },
    error => {
        ElMessage.error(error.message)
        return Promise.reject(error)
    }
)

export default request