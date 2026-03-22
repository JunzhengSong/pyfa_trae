<template>
  <div class="login-container">
    <div class="login-card">
      <div class="login-header">
        <h2>个性化培养方案生成系统</h2>
        <p>请登录以访问系统</p>
      </div>
      <el-form 
        class="login-form" 
        :model="form" 
        @submit.prevent="handleLogin"
        :rules="rules"
        ref="loginForm"
      >
        <el-form-item label="用户名" prop="username">
          <el-input
            v-model="form.username"
            placeholder="请输入用户名"
            prefix-icon="el-icon-user"
            required
          />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="form.password"
            type="password"
            placeholder="请输入密码"
            prefix-icon="el-icon-lock"
            :show-password="showPassword"
            required
          />
        </el-form-item>
        <div class="form-options">
          <el-checkbox v-model="form.remember">记住我</el-checkbox>
          <router-link to="/register" class="register-link">注册账号</router-link>
        </div>
        <el-form-item>
          <el-button 
            type="primary" 
            class="login-btn" 
            :loading="isLoading"
            native-type="submit"
          >
            登录
          </el-button>
        </el-form-item>
      </el-form>
      <div class="login-footer">
        <p>© 2026 个性化培养方案生成系统</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../../store/user'
import { login } from '../../api/user'

const router = useRouter()
const userStore = useUserStore()
const loginForm = ref(null)

const form = ref({
  username: '',
  password: '',
  remember: false
})

const showPassword = ref(false)
const isLoading = ref(false)

// 表单验证规则
const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ]
}

// 切换密码可见性
const togglePassword = () => {
  showPassword.value = !showPassword.value
}

// 处理登录
const handleLogin = async () => {
  try {
    // 表单验证
    await loginForm.value.validate()
    
    isLoading.value = true
    console.log('Login form:', form.value)
    const response = await login(form.value)
    console.log('Login response:', response)
    
    if (response.code === 200) {
      userStore.setUserId(response.data.id)
      userStore.setUserInfo(response.data)
      router.push('/dashboard')
    } else {
      alert(response.message || '登录失败')
    }
  } catch (error) {
    if (error.name !== 'Error') {
      // 表单验证错误
      return
    }
    console.error('登录失败:', error)
    alert('登录失败，请检查网络或账号密码')
  } finally {
    isLoading.value = false
  }
}
</script>

<style scoped lang="scss">
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #1890FF 0%, #69c0ff 100%);
  padding: 20px;
}

.login-card {
  width: 100%;
  max-width: 400px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.login-header {
  padding: 32px 24px;
  text-align: center;
  border-bottom: 1px solid #f0f0f0;

  h2 {
    margin: 0 0 8px;
    font-size: 20px;
    font-weight: 600;
    color: #333;
  }

  p {
    margin: 0;
    font-size: 14px;
    color: #999;
  }
}

.login-form {
  padding: 24px;
}

.form-options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;

  .register-link {
    font-size: 14px;
    color: #1890FF;
    text-decoration: none;

    &:hover {
      text-decoration: underline;
    }
  }
}

.login-btn {
  width: 100%;
}

.login-footer {
  padding: 16px 24px;
  text-align: center;
  border-top: 1px solid #f0f0f0;

  p {
    margin: 0;
    font-size: 12px;
    color: #999;
  }
}

/* 响应式设计 */
@media (max-width: 480px) {
  .login-card {
    margin: 0;
  }

  .login-header {
    padding: 24px 16px;

    h2 {
      font-size: 18px;
    }
  }

  .login-form {
    padding: 16px;
  }

  .form-options {
    margin-bottom: 20px;
  }

  .login-footer {
    padding: 12px 16px;
  }
}
</style>