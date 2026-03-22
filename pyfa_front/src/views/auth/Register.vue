<template>
  <div class="register-container">
    <div class="register-card">
      <div class="register-header">
        <h2>注册账号</h2>
        <p>创建新账号以访问系统</p>
      </div>
      <form class="register-form" @submit.prevent="handleRegister">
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
              @click="togglePassword('password')"
            >
              <i :class="showPassword ? 'fas fa-eye-slash' : 'fas fa-eye'"></i>
            </button>
          </div>
          <div class="password-strength" v-if="form.password">
            <div class="strength-bar" :class="passwordStrengthClass"></div>
            <span class="strength-text">{{ passwordStrengthText }}</span>
          </div>
        </div>
        <div class="form-item">
          <label for="confirmPassword">确认密码</label>
          <div class="input-wrapper">
            <i class="fas fa-lock"></i>
            <input
              type="password"
              id="confirmPassword"
              v-model="form.confirmPassword"
              placeholder="请确认密码"
              required
            />
            <button
              type="button"
              class="toggle-password"
              @click="togglePassword('confirmPassword')"
            >
              <i :class="showConfirmPassword ? 'fas fa-eye-slash' : 'fas fa-eye'"></i>
            </button>
          </div>
          <div class="error" v-if="form.confirmPassword && form.password !== form.confirmPassword">
            两次输入的密码不一致
          </div>
        </div>
        <div class="form-item">
          <label for="name">姓名</label>
          <div class="input-wrapper">
            <i class="fas fa-user"></i>
            <input
              type="text"
              id="name"
              v-model="form.name"
              placeholder="请输入姓名"
              required
            />
          </div>
        </div>
        <div class="form-item">
          <label for="email">邮箱</label>
          <div class="input-wrapper">
            <i class="fas fa-envelope"></i>
            <input
              type="email"
              id="email"
              v-model="form.email"
              placeholder="请输入邮箱"
              required
            />
          </div>
        </div>
        <div class="form-item">
          <label for="school">学院</label>
          <div class="input-wrapper">
            <i class="fas fa-university"></i>
            <input
              type="text"
              id="school"
              v-model="form.school"
              placeholder="请输入学院"
            />
          </div>
        </div>
        <div class="form-item">
          <label for="team">团队</label>
          <div class="input-wrapper">
            <i class="fas fa-users"></i>
            <input
              type="text"
              id="team"
              v-model="form.team"
              placeholder="请输入团队"
            />
          </div>
        </div>
        <button type="submit" class="register-btn" :disabled="isLoading || !isFormValid">
          <span v-if="!isLoading">注册</span>
          <span v-else class="loading">
            <i class="fas fa-spinner fa-spin"></i> 注册中...
          </span>
        </button>
        <div class="login-link">
          已有账号？ <router-link to="/login">立即登录</router-link>
        </div>
      </form>
      <div class="register-footer">
        <p>© 2026 个性化培养方案生成系统</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { register } from '../../api/user'

const router = useRouter()

const form = ref({
  username: '',
  password: '',
  confirmPassword: '',
  name: '',
  email: '',
  school: '',
  team: ''
})

const showPassword = ref(false)
const showConfirmPassword = ref(false)
const isLoading = ref(false)

// 切换密码可见性
const togglePassword = (type) => {
  if (type === 'password') {
    showPassword.value = !showPassword.value
  } else if (type === 'confirmPassword') {
    showConfirmPassword.value = !showConfirmPassword.value
  }
}

// 计算密码强度
const passwordStrengthClass = computed(() => {
  const password = form.value.password
  if (!password) return ''
  
  if (password.length < 6) return 'weak'
  if (password.length < 10) return 'medium'
  return 'strong'
})

const passwordStrengthText = computed(() => {
  const password = form.value.password
  if (!password) return ''
  
  if (password.length < 6) return '密码强度：弱'
  if (password.length < 10) return '密码强度：中等'
  return '密码强度：强'
})

// 表单验证
const isFormValid = computed(() => {
  return (
    form.value.username &&
    form.value.password &&
    form.value.confirmPassword &&
    form.value.name &&
    form.value.email &&
    form.value.password === form.value.confirmPassword
  )
})

// 处理注册
const handleRegister = async () => {
  if (!isFormValid.value) {
    alert('请检查表单填写是否正确')
    return
  }

  try {
    isLoading.value = true
    const response = await register({
      username: form.value.username,
      password: form.value.password,
      name: form.value.name,
      email: form.value.email,
      school: form.value.school,
      team: form.value.team
    })
    
    if (response.code === 200) {
      alert('注册成功，请登录')
      router.push('/login')
    } else {
      alert(response.message || '注册失败')
    }
  } catch (error) {
    console.error('注册失败:', error)
    alert('注册失败，请检查网络或账号是否已存在')
  } finally {
    isLoading.value = false
  }
}
</script>

<style scoped lang="scss">
.register-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #1890FF 0%, #69c0ff 100%);
  padding: 20px;
}

.register-card {
  width: 100%;
  max-width: 480px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.register-header {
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

.register-form {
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

  .password-strength {
    margin-top: 8px;

    .strength-bar {
      height: 4px;
      border-radius: 2px;
      margin-bottom: 4px;

      &.weak {
        background-color: #ff4d4f;
        width: 33%;
      }

      &.medium {
        background-color: #faad14;
        width: 66%;
      }

      &.strong {
        background-color: #52c41a;
        width: 100%;
      }
    }

    .strength-text {
      font-size: 12px;
      color: #666;
    }
  }

  .error {
    margin-top: 4px;
    font-size: 12px;
    color: #ff4d4f;
  }
}

.register-btn {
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
  margin-bottom: 16px;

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

.login-link {
  text-align: center;
  font-size: 14px;
  color: #666;

  a {
    color: #1890FF;
    text-decoration: none;

    &:hover {
      text-decoration: underline;
    }
  }
}

.register-footer {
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
  .register-card {
    margin: 0;
  }

  .register-header {
    padding: 24px 16px;

    h2 {
      font-size: 18px;
    }
  }

  .register-form {
    padding: 16px;
  }

  .form-item {
    margin-bottom: 16px;
  }

  .register-btn {
    margin-bottom: 12px;
  }

  .register-footer {
    padding: 12px 16px;
  }
}
</style>