<template>
  <div class="feedback-home">
    <div class="header">
      <h1 class="welcome-message">我的反馈</h1>
      <div class="button-container">
        <el-button type="primary" class="add-feedback-btn" @click="showFeedbackDialog">
          去反馈
        </el-button>
      </div>
    </div>
    <el-table
      :data="feedbacks"
      style="width: 100%"
      border
      stripe
      :fit="true"
    >
      <el-table-column prop="client" label="客户信息" min-width="250"></el-table-column>
      <el-table-column prop="intro" label="反馈内容" min-width="300"></el-table-column>
      <el-table-column label="回复内容" min-width="300">
        <template slot-scope="scope">
          <span v-if="scope.row.status === 1">{{ scope.row.recover }}</span>
          <span v-else>暂无回复</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" min-width="120">
        <template slot-scope="scope">
          <span>{{ scope.row.status === 0 ? '未回复' : '已回复' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" min-width="150">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.status === 0"
            type="primary"
            size="small"
            @click="handleEdit(scope.row)"
          >修改</el-button>
          <el-button
            v-else
            type="info"
            size="small"
            disabled
          >已回复</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div v-if="!feedbacks.length" class="no-results">
      暂无反馈记录！
    </div>

    <!-- 添加反馈对话框 -->
    <el-dialog title="提交反馈" :visible.sync="feedbackDialogVisible" width="30%" append-to-body>
      <el-form :model="feedbackForm" :rules="feedbackRules" ref="feedbackForm" label-width="100px">
        <el-form-item label="姓名" prop="name">
          <el-input v-model="feedbackForm.name" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="feedbackForm.phone" placeholder="请输入联系电话"></el-input>
        </el-form-item>
        <el-form-item label="反馈内容" prop="intro">
          <el-input
            type="textarea"
            v-model="feedbackForm.intro"
            placeholder="请输入反馈内容（最多100字）"
            maxlength="100"
            show-word-limit
          ></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="feedbackDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitFeedback">提交</el-button>
      </span>
    </el-dialog>

    <!-- 修改反馈对话框 -->
    <el-dialog title="修改反馈" :visible.sync="editDialogVisible" width="30%" append-to-body>
      <el-form :model="editForm" :rules="editRules" ref="editForm" label-width="100px">
        <el-form-item label="姓名" prop="name">
          <el-input v-model="editForm.name" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="editForm.phone" placeholder="请输入联系电话"></el-input>
        </el-form-item>
        <el-form-item label="反馈内容" prop="intro">
          <el-input
            type="textarea"
            v-model="editForm.intro"
            placeholder="请输入反馈内容（最多100字）"
            maxlength="100"
            show-word-limit
          ></el-input>
        </el-form-item>
        <el-form-item label="回复内容">
          <el-input
            type="textarea"
            v-model="editForm.recover"
            placeholder="暂无回复"
            :disabled="true"
          ></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-input
            :value="editForm.status === 0 ? '未回复' : '已回复'"
            :disabled="true"
          ></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitEditForm">提交</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import api from '../api/api'; // 引入自定义 axios

export default {
name: 'FeedbackList',
data() {
  return {
    feedbacks: [], // 用户的反馈数据
    feedbackDialogVisible: false, // 控制添加反馈对话框
    editDialogVisible: false, // 控制修改反馈对话框
    feedbackForm: {
      name: '',
      phone: '',
      intro: '',
    },
    editForm: {
      id: null,
      name: '',
      phone: '',
      intro: '',
      recover: '',
      status: 0,
    },
    feedbackRules: {
      name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
      phone: [
        { required: true, message: '请输入联系电话', trigger: 'blur' },
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' },
      ],
      intro: [{ required: true, message: '请输入反馈内容', trigger: 'blur' }],
    },
    editRules: {
      name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
      phone: [
        { required: true, message: '请输入联系电话', trigger: 'blur' },
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' },
      ],
      intro: [{ required: true, message: '请输入反馈内容', trigger: 'blur' }],
    },
  };
},
created() {
  this.fetchFeedbacks(); // 页面加载时获取反馈
},
methods: {
  // 获取当前用户的反馈
  async fetchFeedbacks() {
    const uId = localStorage.getItem('accountId');
    if (!uId) {
      this.$message.error('请先登录');
      this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
      return;
    }
    try {
      const response = await api.get(`/api/feedback/user/${uId}`);
      this.feedbacks = response.data.map(feedback => {
        const [namePart, phonePart] = feedback.client ? feedback.client.split(', ') : ['', ''];
        const name = namePart ? namePart.replace('姓名: ', '') : '';
        const phone = phonePart ? phonePart.replace('手机号: ', '') : '';
        return {
          ...feedback,
          name,
          phone,
        };
      });
    } catch (error) {
      console.error('获取反馈失败:', error);
      this.$message.error('获取反馈失败，请重试');
    }
  },

  // 显示添加反馈对话框
  showFeedbackDialog() {
    this.feedbackForm.name = '';
    this.feedbackForm.phone = '';
    this.feedbackForm.intro = '';
    this.feedbackDialogVisible = true;
  },

  // 提交反馈
  async submitFeedback() {
    this.$refs.feedbackForm.validate(async (valid) => {
      if (valid) {
        const uId = localStorage.getItem('accountId');
        if (!uId) {
          this.$message.error('请先登录');
          this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
          return;
        }
        try {
          const client = `姓名: ${this.feedbackForm.name}, 手机号: ${this.feedbackForm.phone}`;
          const feedbackData = {
            uId: parseInt(uId),
            client: client,
            intro: this.feedbackForm.intro,
            recover: '',
          };
          const response = await api.post('/api/feedback', feedbackData);
          this.feedbackDialogVisible = false;
          this.$message.success(response.data);
          this.fetchFeedbacks(); // 刷新反馈列表
        } catch (error) {
          console.error('提交反馈失败:', error);
          this.$message.error('提交反馈失败，请重试');
        }
      }
    });
  },

  // 显示修改反馈对话框
  handleEdit(row) {
    this.editForm = {
      id: row.id,
      name: row.name,
      phone: row.phone,
      intro: row.intro,
      recover: row.recover,
      status: row.status,
    };
    this.editDialogVisible = true;
  },

  // 提交修改反馈
  async submitEditForm() {
    this.$refs.editForm.validate(async (valid) => {
      if (valid) {
        try {
          const client = `姓名: ${this.editForm.name}, 手机号: ${this.editForm.phone}`;
          const feedbackData = {
            client: client,
            intro: this.editForm.intro,
            recover: this.editForm.recover,
            status: this.editForm.status,
          };
          const response = await api.put(`/api/feedback/${this.editForm.id}`, feedbackData);
          this.editDialogVisible = false;
          this.$message.success(response.data);
          this.fetchFeedbacks(); // 刷新反馈列表
        } catch (error) {
          console.error('修改反馈失败:', error);
          this.$message.error('修改反馈失败，请重试');
        }
      }
    });
  },
},
};
</script>

<style scoped>
.feedback-home {
max-width: 1600px;
margin: 0 auto;
padding: 40px 20px;
background: linear-gradient(135deg, #f3e8ff 0%, #e6f0ff 100%);
min-height: 100vh;
font-family: 'Poppins', sans-serif;
box-sizing: border-box;
}

.header {
display: flex;
justify-content: space-between;
align-items: center;
margin-bottom: 40px;
padding: 20px;
background: linear-gradient(90deg, #805ad5, #409eff);
border-radius: 12px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
position: relative;
z-index: 10;
}

.welcome-message {
font-size: 2.5rem;
font-weight: 700;
color: #fff;
margin: 0;
text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.2);
}

.button-container {
display: flex;
align-items: center;
gap: 10px;
}

.add-feedback-btn {
border-radius: 20px;
padding: 10px 20px;
background: #805ad5;
border: none;
transition: background 0.3s, transform 0.3s;
}

.add-feedback-btn:hover {
background: #9f7aea;
transform: translateY(-2px);
}

.el-table {
background: #fff;
border-radius: 12px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
border: 1px solid #e6e6e6;
}

.el-table th {
background: linear-gradient(90deg, #805ad5, #409eff);
color: #fff;
font-weight: 600;
border-bottom: 1px solid #e6e6e6;
}

.el-table td {
color: #666;
font-size: 0.95rem;
}

.el-table tr {
transition: background 0.3s;
}

.el-table tr:hover {
background: rgba(128, 90, 213, 0.1);
}

.el-table .el-button--primary {
border-radius: 8px;
padding: 8px 16px;
background: #805ad5;
border: none;
}

.el-table .el-button--primary:hover {
background: #9f7aea;
}

.el-table .el-button--info {
border-radius: 8px;
padding: 8px 16px;
}

.no-results {
text-align: center;
font-size: 1.2rem;
color: #666;
padding: 40px;
background: #fff;
border-radius: 12px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
margin: 30px 20px;
}

/* 对话框样式 */
.el-dialog {
border-radius: 12px;
box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.el-dialog__header {
background: linear-gradient(90deg, #805ad5, #409eff);
border-radius: 12px 12px 0 0;
padding: 20px;
}

.el-dialog__title {
color: #fff;
font-weight: 600;
}

.el-dialog__body {
padding: 20px;
background: #fff;
}

.el-form-item {
margin-bottom: 20px;
}

.el-form-item__label {
font-size: 1rem;
font-weight: 500;
color: #333;
}

.el-input >>> .el-input__inner,
.el-textarea >>> .el-textarea__inner {
border-radius: 8px;
box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
transition: box-shadow 0.3s;
}

.el-input >>> .el-input__inner:focus,
.el-textarea >>> .el-textarea__inner:focus {
box-shadow: 0 0 8px rgba(128, 90, 213, 0.5);
}

.dialog-footer {
display: flex;
justify-content: flex-end;
gap: 12px;
}

.dialog-footer .el-button {
border-radius: 20px;
padding: 10px 20px;
}

.dialog-footer .el-button--primary {
background: #805ad5;
border: none;
}

.dialog-footer .el-button--primary:hover {
background: #9f7aea;
}

/* 响应式设计 */
@media (max-width: 1200px) {
.feedback-home {
  padding: 30px 15px;
}
.header {
  padding: 15px;
}
.welcome-message {
  font-size: 2rem;
}
}

@media (max-width: 900px) {
.header {
  flex-direction: column;
  gap: 15px;
  align-items: flex-start;
}
.button-container {
  width: 100%;
  flex-direction: column;
  align-items: stretch;
}
.add-feedback-btn {
  width: 100%;
}
.el-table {
  font-size: 0.9rem;
}
.no-results {
  margin: 20px 15px;
}
.el-dialog {
  width: 80%;
}
}

@media (max-width: 600px) {
.feedback-home {
  padding: 20px 10px;
}
.welcome-message {
  font-size: 1.8rem;
}
.el-table {
  font-size: 0.85rem;
}
.el-table .el-button--primary,
.el-table .el-button--info {
  padding: 6px 12px;
  font-size: 0.8rem;
}
.no-results {
  padding: 20px;
  font-size: 1rem;
}
.el-dialog {
  width: 90%;
}
.el-form-item__label {
  font-size: 0.9rem;
}
}
</style>