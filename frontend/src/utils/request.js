import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from '@/router'
import { getToken, clearAuth } from './auth'

const request = axios.create({
  baseURL: '/api',
  timeout: 15000
})

request.interceptors.request.use(config => {
  const token = getToken()
  if (token) {
    config.headers.Authorization = token
  }
  return config
})

request.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code === 200) {
      return res
    }
    if (res.code === 401) {
      ElMessage.error(res.msg || '请先登录')
      clearAuth()
      const isAdmin = window.location.pathname.startsWith('/admin')
      router.push(isAdmin ? '/admin/login' : '/login')
      return Promise.reject(res)
    }
    ElMessage.error(res.msg || '操作失败')
    return Promise.reject(res)
  },
  error => {
    ElMessage.error('网络异常，请稍后重试')
    return Promise.reject(error)
  }
)

export default request
