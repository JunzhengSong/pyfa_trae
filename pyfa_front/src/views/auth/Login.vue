<template>
  <div class="login-container">
    <div class="login-card">
      <div class="login-header">
        <h2>个性化培养方案生成系统</h2>
        <p>请登录以访问系统</p>
      </div>
      <form class="login-form" @submit.prevent="handleLogin">
        <div class="form-item">
          <label for="username">用户名</label>
          <div class="input-wrapper">
            <i class="fas fa-user"></i>
            <input
              type="text"
              id="username"
              v-model="form.username"
              placeholder="请输入用户名"
              required
            />
          </div>
        </div>
        <div class="form-item">
          <label for="password">密码</label>
          <div class="input-wrapper">
            <i class="fas fa-lock"></i>
            <input
              type="password"
              id="password"
              v-model="form.password"
              placeholder="请输入密码"
              required
            />
            <button
              type="button"
              class="toggle-password"
              @click="togglePassword"
            >
              <i :class="showPassword ? 'fas fa-eye-slash' : 'fas fa-eye'"></i>
            </button>
          </div>
        </div>
        <div class="form-options">
          <label class="checkbox">
            <input type="checkbox" v-model="form.remember" />
            <span>记住我</span>
          </label>
          <router-link to="/register" class="register-link">注册账号</router-link>
        </div>
        <button type="submit" class="login-btn" :disabled="isLoading">
          <span v-if="!isLoading">登录</span>
          <span v-else class="loading">
            <i class="fas fa-spinner fa-spin"></i> 登录中...
          </span>
        </button>
      </form>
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

const form = ref({
  username: '',
  password: '',
  remember: false
})

const showPassword = ref(false)
const isLoading = ref(false)

// 切换密码可见性
const togglePassword = () => {
  showPassword.value = !showPassword.value
}

// 处理登录
const handleLogin = async () => {
  try {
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

.form-item {
  margin-bottom: 20px;

  label {
    display: block;
    margin-bottom: 8px;
    font-size: 14px;
    font-weight: 500;
    color: #333;
  }

  .input-wrapper {
    position: relative;
    display: flex;
    align-items: center;

    i {
      position: absolute;
      left: 12px;
      color: #999;
      font-size: 16px;
    }

    input {
      width: 100%;
      padding: 12px 12px 12px 40px;
      border: 1px solid #e8e8e8;
      border-radius: 4px;
      font-size: 14px;
      transition: all 0.3s ease;

      &:focus {
        outline: none;
        border-color: #1890FF;
        box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
      }
    }

    .toggle-password {
      position: absolute;
      right: 12px;
      background: none;
      border: none;
      color: #999;
      cursor: pointer;
      font-size: 14px;

      &:hover {
        color: #1890FF;
      }
    }
  }
}

.form-options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;

  .checkbox {
    display: flex;
    align-items: center;
    cursor: pointer;

    input {
      margin-right: 8px;
    }

    span {
      font-size: 14px;
      color: #666;
    }
  }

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
  padding: 12px;
  background-color: #1890FF;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;

  &:hover {
    background-color: #40a9ff;
  }

  &:disabled {
    background-color: #e6f7ff;
    color: #1890FF;
    cursor: not-allowed;
  }

  .loading {
    display: flex;
    align-items: center;
    justify-content: center;

    i {
      margin-right: 8px;
      font-size: 14px;
    }
  }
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

  .form-item {
    margin-bottom: 16px;
  }

  .form-options {
    margin-bottom: 20px;
  }

  .login-footer {
    padding: 12px 16px;
  }
}
</style>