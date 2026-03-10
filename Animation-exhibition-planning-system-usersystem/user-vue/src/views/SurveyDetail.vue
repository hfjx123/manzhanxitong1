<template>
  <div class="survey-detail">
    <h1>{{ survey.title }}</h1>
    <div class="content-container">
      <div class="questions">
        <div v-for="(question, qIndex) in questions" :key="question.id" class="question">
          <h3>{{ qIndex + 1 }}. {{ question.title }}</h3>
          <div v-if="question.type === 'single_choice'">
            <div v-for="(option, index) in question.options" :key="option" class="option-item">
              {{ String.fromCharCode(97 + index) }}. {{ option }}
            </div>
          </div>
          <div v-else-if="question.type === 'multiple_choice'">
            <div v-for="(option, index) in question.options" :key="option" class="option-item">
              {{ String.fromCharCode(97 + index) }}. {{ option }}
            </div>
          </div>
          <div v-else-if="question.type === 'sorting'">
            <div v-if="question.options && question.options.length > 0">
              <div v-for="(option, index) in question.options" :key="option" class="option-item">
                {{ index + 1 }}. {{ option }}
              </div>
              <p class="tip">（需要排序的问题）</p>
            </div>
            <div v-else>
              <p class="error">选项加载失败，请联系管理员</p>
            </div>
          </div>
          <div v-else-if="question.type === 'rating'">
            <div v-for="option in question.options" :key="option" class="option-item">
              {{ option }} (1-{{ question.max }}分)
            </div>
          </div>
          <div v-else-if="question.type === 'text'">
            <p class="option-item">开放性问题，请在下方填写您的回答</p>
          </div>
        </div>
      </div>
      <div class="meta">
        <p>创建时间：{{ formatDate(survey.createTime) }}</p>
        <p>备注：{{ survey.remark || '无' }}</p>
      </div>
      <div class="response-section">
        <el-button
          v-if="!hasResponded"
          type="primary"
          @click="openResponseDialog"
        >回复问卷</el-button>
        <el-button
          v-else
          type="info"
          disabled
        >已回复</el-button>
      </div>
    </div>

    <!-- 回复问卷的对话框 -->
    <el-dialog
      title="回复问卷"
      :visible.sync="dialogVisible"
      width="50%"
      :before-close="handleDialogClose"
    >
      <el-form :model="responseForm" ref="responseForm" :rules="responseRules" label-position="top">
        <div v-for="(question, qIndex) in questions" :key="question.id" class="question">
          <el-form-item :label="`${qIndex + 1}. ${question.title}`" :prop="question.id">
            <div v-if="question.type === 'single_choice'">
              <el-radio-group v-model="responseForm[question.id]">
                <el-radio
                  v-for="(option, index) in question.options"
                  :key="`${question.id}-${index}`"
                  :label="option"
                  class="option-item"
                >
                  {{ String.fromCharCode(97 + index) }}. {{ option }}
                </el-radio>
              </el-radio-group>
            </div>
            <div v-else-if="question.type === 'multiple_choice'">
              <el-checkbox-group v-model="responseForm[question.id]">
                <el-checkbox
                  v-for="(option, index) in question.options"
                  :key="`${question.id}-${index}`"
                  :label="option"
                  class="option-item"
                >
                  {{ String.fromCharCode(97 + index) }}. {{ option }}
                </el-checkbox>
              </el-checkbox-group>
            </div>
            <div v-else-if="question.type === 'sorting'">
              <div v-if="responseForm[question.id] && responseForm[question.id].length > 0">
                <draggable v-model="responseForm[question.id]" class="drag-list">
                  <div
                    v-for="(item, index) in responseForm[question.id]"
                    :key="`${question.id}-${item}-${index}`"
                    class="drag-item"
                  >
                    {{ index + 1 }}. {{ item }}
                  </div>
                </draggable>
                <p class="tip">拖动选项调整顺序</p>
              </div>
              <div v-else>
                <p class="error">排序选项加载失败，请联系管理员</p>
              </div>
            </div>
            <div v-else-if="question.type === 'rating'">
              <div v-for="(option, index) in question.options" :key="`${question.id}-${index}`" class="rating-item option-item">
                <span>{{ option }}</span>
                <el-rate v-model="responseForm[question.id][option]" :max="question.max"></el-rate>
              </div>
            </div>
            <div v-else-if="question.type === 'text'">
              <el-input
                type="textarea"
                v-model="responseForm[question.id]"
                placeholder="请输入您的回答"
                :rows="3"
                class="option-item"
              ></el-input>
            </div>
          </el-form-item>
        </div>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="cancelResponse">取消</el-button>
        <el-button type="primary" @click="submitResponse">提交</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import axios from '../api/api';
import draggable from 'vuedraggable';

export default {
  name: 'SurveyDetail',
  components: {
    draggable,
  },
  data() {
    const responseForm = {};
    const responseRules = {};
    return {
      survey: {},
      questions: [],
      hasResponded: false,
      userResponses: [],
      dialogVisible: false,
      responseForm,
      responseRules,
      surveyId: '',
      uId: '',
      createBy: '',
      updateBy: '',
    };
  },
  mounted() {
    this.fetchSurveyDetail();
    this.fetchUserResponses();
  },
  methods: {
    async fetchSurveyDetail() {
      const id = this.$route.params.id;
      try {
        const response = await axios.get(`/api/surveys/${id}`);
        this.survey = response.data;
        const content = JSON.parse(this.survey.content || '{"title": "", "questions": []}');
        console.log('Parsed survey content:', content);
        this.questions = content.questions || [];
        console.log('Questions loaded:', this.questions);
        // 初始化 responseForm 和 responseRules
        this.questions.forEach(q => {
          console.log(`Processing question: ${q.id}, type: ${q.type}, options:`, q.options);
          if (q.type === 'single_choice') {
            this.$set(this.responseForm, q.id, '');
            this.$set(this.responseRules, q.id, [
              { required: true, message: `请选择${q.title}`, trigger: 'change' },
            ]);
          } else if (q.type === 'multiple_choice') {
            this.$set(this.responseForm, q.id, []);
            this.$set(this.responseRules, q.id, [
              { type: 'array', required: true, message: `请至少选择一个${q.title}`, trigger: 'change' },
            ]);
          } else if (q.type === 'sorting') {
            const options = q.options && q.options.length > 0 ? [...q.options] : [];
            this.$set(this.responseForm, q.id, options);
            this.$set(this.responseRules, q.id, [
              { type: 'array', required: true, message: `请完成${q.title}的排序`, trigger: 'change' },
            ]);
          } else if (q.type === 'rating') {
            const ratings = {};
            (q.options || []).forEach(opt => {
              ratings[opt] = 0;
            });
            this.$set(this.responseForm, q.id, ratings);
            this.$set(this.responseRules, q.id, [
              {
                validator: (rule, value, callback) => {
                  const allRated = (q.options || []).every(opt => value[opt] > 0);
                  if (!allRated) {
                    callback(new Error(`请为${q.title}的所有项评分`));
                  } else {
                    callback();
                  }
                },
                trigger: 'change',
              },
            ]);
          } else if (q.type === 'text') {
            this.$set(this.responseForm, q.id, '');
            this.$set(this.responseRules, q.id, [
              { required: true, message: `请输入${q.title}`, trigger: 'blur' },
              { min: 1, max: 500, message: `${q.title}长度在 1 到 500 个字符`, trigger: 'blur' },
            ]);
          }
        });
      } catch (error) {
        console.error('获取问卷详情失败:', error);
        this.$message.error('获取问卷详情失败，请重试');
      }
    },

    async fetchUserResponses() {
      const uId = localStorage.getItem('accountId');
      if (!uId) {
        this.$message.error('请先登录');
        this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
        return;
      }
      try {
        const response = await axios.get(`/api/survey-responses/user/${uId}`);
        this.userResponses = response.data;
        this.checkIfResponded();
      } catch (error) {
        console.error('Error fetching user responses:', error);
        this.$message.error('获取用户回复失败，请重试');
      }
    },

    checkIfResponded() {
      const surveyId = this.$route.params.id;
      this.hasResponded = this.userResponses.some(response => response.surveyId === String(surveyId));
    },

    formatDate(date) {
      if (!date) return '未知';
      const d = new Date(date);
      const pad = num => String(num).padStart(2, '0');
      return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())} ${pad(d.getHours())}:${pad(d.getMinutes())}:${pad(d.getSeconds())}`;
    },

    openResponseDialog() {
      const uId = localStorage.getItem('accountId');
      if (!uId) {
        this.$message.error('请先登录');
        this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
        return;
      }
      this.surveyId = String(this.$route.params.id);
      this.uId = uId;
      this.createBy = `user_${uId}`;
      this.updateBy = `user_${uId}`;
      this.dialogVisible = true;
    },

    handleDialogClose(done) {
      this.$confirm('确定要关闭此对话框吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      })
        .then(() => {
          this.cancelResponse();
          done();
        })
        .catch(() => {});
    },

    cancelResponse() {
      this.dialogVisible = false;
      this.$refs.responseForm.resetFields();
    },

    async submitResponse() {
      this.$refs.responseForm.validate(async (valid) => {
        if (valid) {
          try {
            const content = {};
            this.questions.forEach(q => {
              content[q.id] = this.responseForm[q.id];
            });
            const submission = {
              surveyId: this.surveyId,
              uId: this.uId,
              content: JSON.stringify(content),
              createBy: this.createBy,
              updateBy: this.updateBy,
            };
            const response = await axios.post('/api/survey-responses', submission);
            console.log('Response submitted:', response.data);
            this.$message.success('回复提交成功');
            this.dialogVisible = false;
            this.$refs.responseForm.resetFields();
            this.hasResponded = true;
          } catch (error) {
            console.error('Error submitting response:', error);
            this.$message.error('回复提交失败，请重试');
          }
        } else {
          this.$message.error('请填写完整信息');
        }
      });
    },
  },
};
</script>

<style scoped>
.survey-detail {
  max-width: 1600px;
  margin: 50px auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #f3e8ff 0%, #e6f0ff 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
  border-radius: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.survey-detail h1 {
  font-size: 2.5rem;
  font-weight: 700;
  background: linear-gradient(90deg, #805ad5, #409eff);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  text-align: center;
  margin-bottom: 30px;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.1);
}

.content-container {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.questions {
  margin-bottom: 30px;
}

.question {
  margin-bottom: 25px;
  padding: 15px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 10px;
  border: 1px solid #e6e6e6;
  transition: box-shadow 0.3s;
}

.question:hover {
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.question h3 {
  font-size: 1.3rem;
  font-weight: 600;
  color: #333;
  margin-bottom: 12px;
}

.option-item {
  font-size: 0.95rem;
  color: #666;
  margin-bottom: 10px;
  line-height: 1.5;
  padding-left: 10px;
}

.tip {
  font-size: 0.85rem;
  color: #999;
  margin-top: 8px;
}

.error {
  font-size: 0.85rem;
  color: #f56c6c;
}

.meta {
  font-size: 0.95rem;
  color: #666;
  margin-bottom: 20px;
  padding: 15px;
  background: #f9f9f9;
  border-radius: 8px;
}

.meta p {
  margin: 8px 0;
}

.response-section {
  text-align: center;
  margin-top: 30px;
}

.el-button--primary {
  border-radius: 20px;
  padding: 12px 24px;
  background: #805ad5;
  border: none;
  transition: background 0.3s, transform 0.3s;
}

.el-button--primary:hover {
  background: #9f7aea;
  transform: translateY(-2px);
}

.el-button--info {
  border-radius: 20px;
  padding: 12px 24px;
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
  margin-bottom: 25px;
}

.el-form-item__label {
  font-size: 1.1rem;
  font-weight: 500;
  color: #333;
}

.el-radio-group,
.el-checkbox-group {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.el-radio,
.el-checkbox {
  font-size: 0.95rem;
  color: #666;
  display: block;
  transition: color 0.3s;
}

.el-radio:hover,
.el-checkbox:hover {
  color: #805ad5;
}

.rating-item {
  display: flex;
  align-items: center;
  gap: 20px;
  margin-bottom: 12px;
}

.rating-item span {
  width: 150px;
  font-size: 0.95rem;
  color: #666;
}

.el-rate {
  display: inline-flex;
}

.el-textarea >>> .el-textarea__inner {
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.3s;
}

.el-textarea >>> .el-textarea__inner:focus {
  box-shadow: 0 0 8px rgba(128, 90, 213, 0.5);
}

.drag-list {
  border: 1px solid #e6e6e6;
  padding: 10px;
  background: #f9f9f9;
  border-radius: 8px;
}

.drag-item {
  padding: 8px 12px;
  background: #fff;
  border: 1px solid #ddd;
  margin-bottom: 8px;
  border-radius: 6px;
  cursor: move;
  font-size: 0.95rem;
  transition: transform 0.2s;
}

.drag-item:hover {
  transform: translateX(5px);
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
  .survey-detail {
    padding: 30px 15px;
  }
  .survey-detail h1 {
    font-size: 2rem;
  }
}

@media (max-width: 900px) {
  .survey-detail {
    margin: 30px auto;
  }
  .question h3 {
    font-size: 1.2rem;
  }
  .option-item {
    font-size: 0.9rem;
  }
  .meta {
    font-size: 0.9rem;
  }
  .el-dialog {
    width: 80%;
  }
}

@media (max-width: 600px) {
  .survey-detail {
    padding: 20px 10px;
  }
  .survey-detail h1 {
    font-size: 1.8rem;
  }
  .content-container {
    padding: 15px;
  }
  .question {
    padding: 10px;
  }
  .question h3 {
    font-size: 1.1rem;
  }
  .option-item {
    font-size: 0.85rem;
  }
  .el-form-item__label {
    font-size: 1rem;
  }
  .rating-item span {
    width: 100px;
  }
  .el-dialog {
    width: 90%;
  }
}
</style>