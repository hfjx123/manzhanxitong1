<template>
  <div class="login-container">
    <el-card class="login-card">
      <h2>用户登录</h2>
      <el-form ref="loginForm" :model="loginForm" :rules="rules" label-width="80px">
        <el-form-item label="用户名" prop="accountName">
          <el-input v-model="loginForm.accountName" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="accountPassword">
          <el-input v-model="loginForm.accountPassword" type="password" placeholder="请输入密码" show-password></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="login">登录</el-button>
        </el-form-item>
      </el-form>
      <div class="register-link">
        <el-link type="primary" @click="goToRegister">没有账号？去注册</el-link>
      </div>
    </el-card>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'UserLogin',
  data() {
    return {
      loginForm: {
        accountName: '',
        accountPassword: '',
      },
      rules: {
        accountName: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        accountPassword: [{ required: true, message: '请输入密码', trigger: 'blur' }],
      },
    };
  },
  methods: {
    async login() {
      if (!this.loginForm.accountName || !this.loginForm.accountPassword) {
        this.$message.error('请输入用户名和密码');
        return;
      }

      try {
        const response = await axios.post('/api/users/login', {
          accountName: this.loginForm.accountName,
          accountPassword: this.loginForm.accountPassword,
        });

        const data = response.data;
        localStorage.setItem('token', data.token);
        this.$message.success(data.message || '登录成功');

        await this.fetchUserInfo();

        const redirectUrl = this.$route.query.redirect || '/mall';
        this.$router.push(redirectUrl);
      } catch (error) {
        const errorMessage = error.response?.data?.message || '登录失败，请稍后再试';
        this.$message.error(errorMessage);
      }
    },

    async fetchUserInfo() {
      const token = localStorage.getItem('token');
      if (!token) {
        this.$message.error('请先登录');
        return;
      }

      try {
        const response = await axios.get('/api/users/info', {
          headers: { Authorization: `Bearer ${token}` },
        });

        const userData = response.data.data;
        const roles = response.data.roles || [];

        // 存储用户信息
        localStorage.setItem('accountId', userData.accountId);
        localStorage.setItem('accountName', userData.accountName);

        console.log('用户ID:', userData.accountId);

        // 提取 roleId 列表并存储
        const roleIds = roles.map(role => role.roleId);
        localStorage.setItem('roleIds', JSON.stringify(roleIds));

        // 在浏览器控制台打印 roleIds
        console.log('用户角色ID:', roleIds);

        this.$message.success('用户状态正常');
      } catch (error) {
        this.$message.error('获取用户信息失败，请重新登录');
      }
    },

    goToRegister() {
      this.$router.push('/register');
    },
  },
};
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: url('@/assets/logo-background.png') no-repeat center center;
  background-size: cover;
}

.login-card {
  width: 400px;
  padding: 20px;
  border-radius: 10px;
  text-align: center;
  box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
  background: rgba(255, 255, 255, 0.8);
}

.el-form-item {
  margin-bottom: 20px;
}

.register-link {
  margin-top: 15px;
}
</style>