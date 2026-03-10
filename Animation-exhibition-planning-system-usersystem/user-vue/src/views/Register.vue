<template>
  <div class="register-container">
    <el-card class="register-card">
      <h2>用户注册</h2>
      <el-form ref="registerForm" :model="registerForm" :rules="rules" label-width="80px">
        <el-form-item label="用户名" prop="accountName">
          <el-input v-model="registerForm.accountName" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="accountPassword">
          <el-input v-model="registerForm.accountPassword" type="password" placeholder="请输入密码" show-password></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input v-model="registerForm.confirmPassword" type="password" placeholder="请再次输入密码" show-password></el-input>
        </el-form-item>
        <el-form-item label="角色" prop="roleId">
          <el-select v-model="registerForm.roleId" placeholder="请选择角色" style="width: 100%;">
            <el-option label="普通用户" :value="1"></el-option>
            <el-option label="参展商" :value="2"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="register">注册</el-button>
        </el-form-item>
      </el-form>
      <!-- 登录链接 -->
      <div class="login-link">
        <el-link type="primary" @click="goToLogin">已有账号？去登录</el-link>
      </div>
    </el-card>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'UserRegister',
  data() {
    // 自定义校验规则：验证两次密码是否一致
    const validateConfirmPassword = (rule, value, callback) => {
      if (value !== this.registerForm.accountPassword) {
        callback(new Error('两次密码输入不一致'));
      } else {
        callback();
      }
    };

    return {
      registerForm: {
        accountName: '',
        accountPassword: '',
        confirmPassword: '',
        roleId: null, // 新增角色字段
      },
      rules: {
        accountName: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        accountPassword: [{ required: true, message: '请输入密码', trigger: 'blur' }],
        confirmPassword: [
          { required: true, message: '请再次输入密码', trigger: 'blur' },
          { validator: validateConfirmPassword, trigger: 'blur' },
        ],
        roleId: [{ required: true, message: '请选择角色', trigger: 'change' }],
      },
    };
  },
  methods: {
    async register() {
      try {
        // 表单校验
        await this.$refs.registerForm.validate();

        // 提交注册请求
        const response = await axios.post('/api/users/register', {
          accountName: this.registerForm.accountName,
          accountPassword: this.registerForm.accountPassword,
          roleId: this.registerForm.roleId, // 传递角色 ID
        });

        this.$message.success(response.data.message || '注册成功');
        this.$router.push('/login'); // 注册成功后跳转到登录页面
      } catch (error) {
        if (error.name === 'ValidationError') {
          // 表单校验失败，错误已在界面显示，无需额外处理
          return;
        }
        const errorMessage = error.response?.data?.message || '注册失败，请稍后再试';
        this.$message.error(errorMessage);
      }
    },
    goToLogin() {
      this.$router.push('/login');
    },
  },
};
</script>

<style scoped>
/* 注册页面背景图片 */
.register-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: url('@/assets/register-bg.jpg') no-repeat center center;
  background-size: cover;
}

/* 注册表单卡片 */
.register-card {
  width: 400px;
  padding: 20px;
  border-radius: 10px;
  text-align: center;
  box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
  background: rgba(255, 255, 255, 0.8); /* 添加半透明白色背景 */
}

/* 按钮样式 */
.el-form-item {
  margin-bottom: 20px;
}

/* 登录链接 */
.login-link {
  margin-top: 15px;
}
</style>