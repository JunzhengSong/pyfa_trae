import api from './index'

// 用户登录
export const login = (userData) => {
  return api.post('/user/login', userData)
}

// 用户注册
export const register = (userData) => {
  return api.post('/user/register', userData)
}

// 用户退出
export const logout = () => {
  return api.post('/user/logout')
}

// 获取用户信息
export const getUserInfo = (userId) => {
  return api.get(`/user/info/${userId}`)
}

// 更新用户信息
export const updateUserInfo = (userData) => {
  return api.put('/user/update', userData)
}