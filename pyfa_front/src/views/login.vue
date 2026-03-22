<template>
<div class="root">
    <div class="login-container">
      <h1>个性化培养方案生成系统</h1>
      <form @submit.prevent="handleLogin">
        <input type="text" v-model="User.username" placeholder="用户名" required>
        <input type="password" v-model="User.password" placeholder="密码" required>
        <button type="submit">登录</button>
      </form>
      <div class="register-button">
        还没有账号？<el-button type="primary" @click="registerDialog">注册</el-button>
      </div>
    </div>
    <div class="register">
        <el-dialog :visible.sync="registerDialogVisible" title="用户注册" width="30%" center>
    <el-form :model="registerForm" ref="registerForm" label-width="80px" :rules="registerRules" @submit.native.prevent>
      <el-form-item label="用户名" prop="username">
        <el-input v-model="registerForm.username"></el-input>
      </el-form-item>
      <el-form-item label="密码" prop="password">
        <el-input type="password" v-model="registerForm.password"></el-input>
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-input v-model="registerForm.name"></el-input>
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input v-model="registerForm.email"></el-input>
      </el-form-item>
      <el-form-item label="学院" prop="college">
        <el-input v-model="registerForm.college"></el-input>
      </el-form-item>
      <el-form-item label="团队" prop="team">
        <el-input v-model="registerForm.team"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="register">注册</el-button>
        <el-button @click="cancelRegister">取消</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
    </div>
</div>
  </template>
  
  <script>
  export default {
    data() {
      return {
        registerDialogVisible: false,
      registerForm: {
        username: '',
        password: '',
        name: '',
        email: '',
        school: '',
        team: ''
      },
      registerRules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ],
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' }
         ],
        // college: [
        //   { required: true, message: '请输入学院', trigger: 'blur' }
        // ],
        // team: [
        //   { required: true, message: '请输入团队', trigger: 'blur' }
        // ]
        },
        User : {
          username: '',
          password: ''
        }
      };
    },
    methods: {
        registerDialog(){
            this.registerDialogVisible=true;
        },
        register() {
      this.$refs.registerForm.validate(valid => {
        if (valid) {
            const user=this.registerForm
            console.log("获取到注册信息了吗？",user)//这里有
            this.$http.post('/api/user/register', user
      ).then(response => {
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      }); 
          // 发送注册请求到后端
          // 在此处编写注册请求的代码，可以使用axios或其他HTTP库
          // 注册成功后的处理逻辑
          // 如果用户名已存在，提示用户修改用户名
          // 注册成功后的处理逻辑，例如关闭对话框、跳转页面等
        } else {
          // 提示字段不能为空
          this.$message.error('请填写所有必填字段');
        }
      });
      //注册成功，隐藏dialog
      this.registerDialogVisible=false;
    },cancelRegister() {
      // 取消注册，关闭对话框
      this.registerDialogVisible = false;},

      handleLogin() {
        // 在这里编写登录逻辑
        // 您可以使用 this.loginForm.username 和 this.loginForm.password 获取用户输入的用户名和密码
  
        // 示例：使用axios发送登录请求
        this.$http.post('/api/user/login', this.User)
        .then(response => {
            console.log(response.data)
          // 登录成功，执行相应的操作
          // 示例：将用户信息保存到本地存储或Vuex中
        //   localStorage.setItem('token', response.data.token) 没有生成tocken
        // 登录成功后获取用户ID

const userId = response.data.data.id; // 假设登录接口返回的响应中包含用户ID信息
console.log("userId为",userId)
// 将用户ID存储在localStorage中
localStorage.setItem('userId', userId);
  
          // 示例：跳转到主页
          this.$router.push('/');
        })
        .catch(error => {
          // 登录失败，显示错误信息
          console.error(error);
        });
      }
    }
  };
  </script>
  
  <style>
  .login-container {
    width: 300px;
    margin: 0 auto;
    padding: 20px;
    border: 1px solid #ccc;
    border-radius: 5px;
    text-align: center;
  }
  
  .login-container h1 {
    margin-bottom: 20px;
  }
  
  .login-container input {
    width: 100%;
    margin-bottom: 10px;
    padding: 10px;
    border: 1px solid #ccc;
    border-radius: 5px;
  }
  
  .login-container button {
    width: 100%;
    padding: 10px;
    background-color: #3498db;
    color: #fff;
    border: none;
    border-radius: 5px;
    cursor: pointer;
  }
  
  .register-link {
    margin-top: 10px;
  }
  
  .register-link a {
    color: #3498db;
    text-decoration: none;
  }
  </style>
  