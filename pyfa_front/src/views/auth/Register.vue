<template>
  <div class="register-container">
    <div class="register-card">
      <div class="register-header">
        <h2>注册账号</h2>
        <p>创建新账号以访问系统</p>
      </div>
      <el-form 
        class="register-form" 
        :model="form" 
        @submit.prevent="handleRegister"
        :rules="rules"
        ref="registerForm"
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
          <div class="password-strength" v-if="form.password">
            <div class="strength-bar" :class="passwordStrengthClass"></div>
            <span class="strength-text">{{ passwordStrengthText }}</span>
          </div>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input
            v-model="form.confirmPassword"
            type="password"
            placeholder="请确认密码"
            prefix-icon="el-icon-lock"
            :show-password="showConfirmPassword"
            required
          />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input
            v-model="form.name"
            placeholder="请输入姓名"
            prefix-icon="el-icon-user"
            required
          />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input
            v-model="form.email"
            type="email"
            placeholder="请输入邮箱"
            prefix-icon="el-icon-message"
            required
          />
        </el-form-item>
        <el-form-item label="学院" prop="school">
          <el-input
            v-model="form.school"
            placeholder="请输入学院"
            prefix-icon="el-icon-office-building"
          />
        </el-form-item>
        <el-form-item label="团队" prop="team">
          <el-input
            v-model="form.team"
            placeholder="请输入团队"
            prefix-icon="el-icon-s-grid"
          />
        </el-form-item>
        <el-form-item>
          <el-button 
            type="primary" 
            class="register-btn" 
            :loading="isLoading"
            native-type="submit"
          >
            注册
          </el-button>
        </el-form-item>
        <div class="login-link">
          已有账号？ <router-link to="/login">立即登录</router-link>
        </div>
      </el-form>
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
const registerForm = ref(null)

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

// 表单验证规则
const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== form.value.password) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ]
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

// 处理注册
const handleRegister = async () => {
  try {
    // 表单验证
    await registerForm.value.validate()
    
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
    if (error.name !== 'Error') {
      // 表单验证错误
      return
    }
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

.register-btn {
  width: 100%;
  margin-bottom: 16px;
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

  .register-btn {
    margin-bottom: 12px;
  }

  .register-footer {
    padding: 12px 16px;
  }
}
</style>