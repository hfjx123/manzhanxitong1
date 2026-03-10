<template>
  <div class="user-profile">
    <el-card class="profile-card">
      <h2>个人信息</h2>
      <el-form ref="userForm" :model="message" :rules="rules" label-width="80px">
        <el-form-item label="用户姓名" prop="messageName">
          <el-input v-model="message.messageName" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="年龄" prop="messageAge">
          <el-input
            v-model.number="message.messageAge"
            type="number"
            placeholder="请输入年龄"
            :min="1"
            :max="100"
            @input="restrictInput"
          ></el-input>
        </el-form-item>
        <el-form-item label="性别" prop="messageSex">
          <div class="custom-radio-group">
            <label>
              <input type="radio" v-model="message.messageSex" value="男" /> 男
            </label>
            <label>
              <input type="radio" v-model="message.messageSex" value="女" /> 女
            </label>
          </div>
        </el-form-item>
        <el-form-item label="地址" prop="messageAddress">
          <el-input v-model="message.messageAddress" placeholder="请输入地址"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">保存修改</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import axios from "../api/api";

export default {
  name: "UserProfile",
  data() {
    // 自定义年龄校验规则
    const validateAge = (rule, value, callback) => {
      if (!value) {
        return callback(new Error("年龄不能为空"));
      }
      const age = Number(value);
      if (!Number.isInteger(age)) {
        callback(new Error("年龄必须是整数"));
      } else if (age <= 0) {
        callback(new Error("年龄必须是正整数"));
      } else if (age > 100) {
        callback(new Error("年龄不能大于 100 岁"));
      } else {
        callback();
      }
    };

    return {
      message: {
        messageName: "",
        messageAge: "",
        messageSex: "",
        messageAddress: "",
      },
      accountId: localStorage.getItem("accountId"),
      rules: {
        messageName: [
          { required: true, message: "请输入姓名", trigger: "blur" },
        ],
        messageAge: [
          { required: true, validator: validateAge, trigger: "blur" },
        ],
        messageSex: [
          { required: true, message: "请选择性别", trigger: "change" },
        ],
        messageAddress: [
          { required: true, message: "请输入地址", trigger: "blur" },
        ],
      },
    };
  },
  methods: {
    // 限制输入，防止输入小数或负数
    restrictInput(value) {
      if (value) {
        let num = Number(value);
        // 移除小数部分
        num = Math.floor(num);
        // 限制最小值为 1
        if (num < 1) {
          num = 1;
        }
        // 限制最大值为 100
        if (num > 100) {
          num = 100;
        }
        this.message.messageAge = num;
      }
    },
    async fetchUserInfo() {
      if (!this.accountId) {
        this.$message.error("未登录，请先登录");
        this.$router.push("/login");
        return;
      }
      try {
        const response = await axios.get(`/api/message/${this.accountId}`, {
          headers: { Authorization: `Bearer ${localStorage.getItem("token")}` },
        });
        if (response.data) {
          this.message = response.data;
        }
      } catch (error) {
        console.error("获取用户信息失败:", error);
      }
    },
    submitForm() {
      this.$refs.userForm.validate(async (valid) => {
        if (valid) {
          await this.updateUserInfo();
        } else {
          this.$message.error("请填写完整信息");
          return false;
        }
      });
    },
    async updateUserInfo() {
      if (!this.accountId) {
        this.$message.error("未登录，请先登录");
        return;
      }
      try {
        const response = await axios.put(
          "/api/message/update",
          {
            ...this.message,
            accountId: this.accountId,
            updateBy: this.accountId,
          },
          {
            headers: { Authorization: `Bearer ${localStorage.getItem("token")}` },
          }
        );
        if (response.data === "更新成功") {
          this.$message.success("个人信息已更新");
        } else {
          this.$message.error("更新失败，请稍后再试");
        }
      } catch (error) {
        console.error("更新个人信息失败:", error);
        this.$message.error("更新失败，请稍后再试");
      }
    },
  },
  mounted() {
    this.fetchUserInfo();
  },
};
</script>

<style scoped>
.user-profile {
  max-width: 600px;
  margin: 40px auto;
  padding: 20px;
  background: linear-gradient(135deg, #e6f7ff 0%, #bee3f8 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.profile-card {
  background: #fff;
  border-radius: 12px;
  padding: 30px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
}

.profile-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.profile-card h2 {
  font-size: 2rem;
  font-weight: 600;
  background: linear-gradient(90deg, #4299e1, #2b6cb0);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin-bottom: 30px;
  text-align: center;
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
  box-shadow: 0 0 8px rgba(66, 153, 225, 0.5);
}

.custom-radio-group {
  display: flex;
  gap: 20px;
  align-items: center;
}

.custom-radio-group label {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 0.95rem;
  color: #666;
  cursor: pointer;
  transition: color 0.3s;
}

.custom-radio-group label:hover {
  color: #4299e1;
}

.custom-radio-group input[type="radio"] {
  appearance: none;
  width: 16px;
  height: 16px;
  border: 2px solid #4299e1;
  border-radius: 50%;
  position: relative;
  cursor: pointer;
  transition: border-color 0.3s;
}

.custom-radio-group input[type="radio"]:checked {
  border-color: #2b6cb0;
  background: #2b6cb0;
}

.custom-radio-group input[type="radio"]:checked::after {
  content: '';
  width: 8px;
  height: 8px;
  background: #fff;
  border-radius: 50%;
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

.el-button--primary {
  border-radius: 20px;
  padding: 12px 24px;
  background: #4299e1;
  border: none;
  transition: background 0.3s, transform 0.3s;
}

.el-button--primary:hover {
  background: #63b3ed;
  transform: translateY(-2px);
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .user-profile {
    padding: 15px;
  }
}

@media (max-width: 900px) {
  .user-profile {
    max-width: 500px;
  }
  .profile-card h2 {
    font-size: 1.8rem;
  }
  .el-form-item__label {
    font-size: 0.95rem;
  }
}

@media (max-width: 600px) {
  .user-profile {
    padding: 10px;
    max-width: 100%;
  }
  .profile-card {
    padding: 20px;
  }
  .profile-card h2 {
    font-size: 1.5rem;
  }
  .el-form-item__label {
    font-size: 0.9rem;
  }
  .custom-radio-group {
    gap: 15px;
  }
  .custom-radio-group label {
    font-size: 0.9rem;
  }
  .el-button--primary {
    padding: 10px 20px;
  }
}
</style>