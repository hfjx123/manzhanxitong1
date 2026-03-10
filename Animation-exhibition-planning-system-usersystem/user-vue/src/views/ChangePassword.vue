<template>
  <div class="change-password">
    <h2>修改密码</h2>
    <el-form :model="form" ref="form" label-width="100px" class="change-password-form">
      <el-form-item label="旧密码" :rules="[{ required: true, message: '请输入旧密码', trigger: 'blur' }]">
        <el-input type="password" v-model="form.oldPassword" placeholder="请输入旧密码" />
      </el-form-item>
      <el-form-item label="新密码" :rules="[{ required: true, message: '请输入新密码', trigger: 'blur' }]">
        <el-input type="password" v-model="form.newPassword" placeholder="请输入新密码" />
      </el-form-item>
      <el-form-item label="确认新密码" :rules="[{ required: true, message: '请确认新密码', trigger: 'blur' }, { validator: checkPassword, trigger: 'blur' }]">
        <el-input type="password" v-model="form.confirmPassword" placeholder="请确认新密码" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submitForm">提交</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import axios from '../api/api';

export default {
  name: 'ChangePassword',
  data() {
    return {
      form: {
        oldPassword: '',
        newPassword: '',
        confirmPassword: '',
      },
    };
  },
  methods: {
    checkPassword(rule, value, callback) {
      if (value !== this.form.newPassword) {
        callback(new Error('两次输入的密码不一致'));
      } else {
        callback();
      }
    },
    async submitForm() {
      if (this.form.newPassword !== this.form.confirmPassword) {
        this.$message.error('新密码与确认密码不一致');
        return;
      }

      const accountName = localStorage.getItem('accountName'); // 统一使用 accountName
      if (!accountName) {
        this.$message.error('未找到用户信息，请重新登录');
        return;
      }

      try {
        const response = await axios.put('/api/users/updatePassword', {
          accountName: accountName,
          oldPassword: this.form.oldPassword,
          newPassword: this.form.newPassword,
        });

        if (response.data.message === '密码更新成功') {
          this.$message.success('密码更新成功，正在跳转到登录界面...');
          setTimeout(() => {
            this.$router.push('/login');
          }, 2000);
        } else {
          this.$message.error(response.data.message);
        }
      } catch (error) {
        const errorMessage = error.response?.data?.message || '密码更新失败，请稍后再试';
        this.$message.error(errorMessage);
        console.error('修改密码失败:', error);
      }
    },
  },
};
</script>

<style scoped>
.change-password {
  max-width: 500px;
  margin: 50px auto;
  padding: 20px;
  background: linear-gradient(135deg, #f3e8ff 0%, #e9d8fd 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.change-password h2 {
  font-size: 2rem;
  font-weight: 600;
  background: linear-gradient(90deg, #9f7aea, #6b46c1);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin-bottom: 30px;
  text-align: center;
}

.change-password-form {
  max-width: 400px;
  margin: 0 auto;
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.el-form-item {
  margin-bottom: 25px;
}

.el-form-item__label {
  font-size: 1rem;
  font-weight: 500;
  color: #2d3748;
}

.el-input >>> .el-input__inner {
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.3s;
}

.el-input >>> .el-input__inner:focus {
  box-shadow: 0 0 8px rgba(159, 122, 234, 0.5);
}

.el-button--primary {
  border-radius: 20px;
  padding: 12px 24px;
  background: #9f7aea;
  border: none;
  transition: background 0.3s, transform 0.3s;
}

.el-button--primary:hover {
  background: #b794f4;
  transform: translateY(-2px);
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .change-password {
    padding: 15px;
  }
}

@media (max-width: 900px) {
  .change-password {
    max-width: 450px;
  }
  .change-password h2 {
    font-size: 1.8rem;
  }
  .change-password-form {
    max-width: 350px;
  }
}

@media (max-width: 600px) {
  .change-password {
    padding: 10px;
    max-width: 100%;
  }
  .change-password h2 {
    font-size: 1.5rem;
  }
  .change-password-form {
    padding: 15px;
  }
  .el-form-item__label {
    font-size: 0.9rem;
  }
  .el-button--primary {
    padding: 10px 20px;
  }
}
</style>