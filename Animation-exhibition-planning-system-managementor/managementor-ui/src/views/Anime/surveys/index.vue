<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="ID" prop="surveyId">
        <el-input
          v-model="queryParams.surveyId"
          placeholder="请输入ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="问卷标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入问卷标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.sys_job_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['Anime:surveys:add']"
        >新建</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="surveysList">
      <el-table-column label="ID" align="center" prop="surveyId" />
      <el-table-column label="问卷标题" align="center" prop="title" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_job_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
          >查看</el-button>
          <el-button
            size="mini"
            type="text"
            :icon="scope.row.status === 0 ? 'el-icon-circle-close' : 'el-icon-circle-check'"
            @click="handleToggleStatus(scope.row)"
            v-hasPermi="['Anime:surveys:edit']"
          >{{ scope.row.status === 0 ? '停用' : '启用' }}</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleEditRemark(scope.row)"
            v-hasPermi="['Anime:surveys:edit']"
          >修改备注</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改问卷管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="问卷标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入问卷标题" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.sys_job_status"
              :key="dict.value"
              :label="parseInt(dict.value)"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="问卷内容">
          <div class="questions-container">
            <div v-for="(question, index) in form.questions" :key="index" class="question-item">
              <el-row :gutter="10">
                <el-col :span="4">
                  <el-select v-model="question.type" placeholder="问题类型">
                    <el-option label="单选题" value="single_choice"></el-option>
                    <el-option label="多选题" value="multiple_choice"></el-option>
                    <el-option label="排序题" value="sorting"></el-option>
                    <el-option label="评分题" value="rating"></el-option>
                    <el-option label="开放题" value="text"></el-option>
                  </el-select>
                </el-col>
                <el-col :span="8">
                  <el-input v-model="question.title" placeholder="请输入问题标题"></el-input>
                </el-col>
                <el-col :span="6" v-if="question.type !== 'text'">
                  <el-input v-model="question.optionsInput" placeholder="选项（用逗号分隔）"></el-input>
                </el-col>
                <el-col :span="3" v-if="question.type === 'rating'">
                  <el-input-number v-model="question.max" :min="1" :max="10" placeholder="最大分值" class="input-number"></el-input-number>
                </el-col>
                <el-col :span="question.type === 'rating' ? 3 : (question.type === 'text' ? 6 : 6)">
                  <el-button type="danger" icon="el-icon-delete" @click="removeQuestion(index)" class="delete-button"></el-button>
                </el-col>
              </el-row>
            </div>
            <el-button type="primary" @click="addQuestion">添加问题</el-button>
          </div>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 查看问卷详情对话框 -->
    <el-dialog title="查看问卷详情" :visible.sync="viewDialogVisible" width="800px" append-to-body>
      <div v-if="surveyDetail">
        <h3>{{ surveyDetail.title }}</h3>
        <p><strong>状态：</strong>
          <dict-tag :options="dict.type.sys_job_status" :value="surveyDetail.status"/>
        </p>
        <div v-for="(question, qIndex) in surveyDetail.questions" :key="question.id" class="question-detail-item">
          <p class="question-title">{{ qIndex + 1 }}. {{ question.title }}（{{ getQuestionTypeLabel(question.type) }}）</p>
          <div v-if="question.type !== 'text'" class="question-options">
            <p><strong>选项：</strong>{{ question.options ? question.options.join(', ') : '无' }}</p>
          </div>
          <div v-if="question.type === 'rating'" class="question-max">
            <p><strong>最大分值：</strong>{{ question.max }}</p>
          </div>
        </div>
        <p><strong>备注：</strong>{{ surveyDetail.remark || '无' }}</p>
      </div>
      <div v-else>
        <p>加载中或数据不可用...</p>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="viewDialogVisible = false">关闭</el-button>
      </span>
    </el-dialog>

    <!-- 修改备注对话框 -->
    <el-dialog title="修改备注" :visible.sync="editRemarkDialogVisible" width="500px" append-to-body>
      <el-form ref="remarkForm" :model="remarkForm" :rules="remarkRules" label-width="80px">
        <el-form-item label="备注" prop="remark">
          <el-input v-model="remarkForm.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitRemarkForm">确 定</el-button>
        <el-button @click="cancelEditRemark">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSurveys, getSurveys, addSurveys, updateSurveys } from "@/api/Anime/surveys";

export default {
  name: "Surveys",
  dicts: ['sys_job_status'],
  data() {
    return {
      loading: true,
      showSearch: true,
      total: 0,
      surveysList: [],
      title: "",
      open: false,
      viewDialogVisible: false,
      editRemarkDialogVisible: false,
      surveyDetail: null,
      remarkForm: {
        surveyId: null,
        title: '',
        content: '',
        status: null,
        remark: '',
      },
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        surveyId: null,
        title: null,
        status: null,
      },
      form: {
        title: '',
        questions: [],
        status: 0,
        remark: '',
      },
      rules: {
        title: [{ required: true, message: '请输入问卷标题', trigger: 'blur' }],
        status: [{ required: true, message: '请选择状态', trigger: 'change' }],
      },
      remarkRules: {
        remark: [{ required: false, message: '请输入备注', trigger: 'blur' }],
      },
    };
  },
  created() {
    this.getList();
  },
  methods: {
    getList() {
      this.loading = true;
      listSurveys(this.queryParams).then(response => {
        this.surveysList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    cancel() {
      this.open = false;
      this.reset();
    },
    reset() {
      this.form = {
        surveyId: null,
        title: '',
        questions: [],
        status: 0,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: '',
      };
      this.resetForm("form");
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加问卷管理";
    },
    handleView(row) {
      const surveyId = row.surveyId;
      getSurveys(surveyId).then(response => {
        const data = response.data;
        const content = JSON.parse(data.content || '{"title": "", "questions": []}');
        this.surveyDetail = {
          ...data,
          title: data.title,
          questions: content.questions || [],
          status: data.status,
          remark: data.remark,
        };
        this.viewDialogVisible = true;
      }).catch(error => {
        console.error('获取问卷详情失败:', error);
        this.$modal.msgError('获取问卷详情失败，请重试');
      });
    },
    handleToggleStatus(row) {
      const surveyId = row.surveyId;
      const newStatus = row.status === 0 ? 1 : 0;
      const statusText = newStatus === 0 ? '启用' : '停用';
      this.$modal.confirm(`是否确认将问卷 "${row.title}" 的状态修改为 "${statusText}"？`).then(() => {
        const updatedSurvey = {
          surveyId: surveyId,
          status: newStatus,
          title: row.title,
          content: row.content,
          remark: row.remark,
        };
        return updateSurveys(updatedSurvey);
      }).then(() => {
        this.$modal.msgSuccess(`修改状态为 "${statusText}" 成功`);
        this.getList();
      }).catch(() => {});
    },
    handleEditRemark(row) {
      this.remarkForm = {
        surveyId: row.surveyId,
        title: row.title,
        content: row.content,
        status: row.status,
        remark: row.remark || '',
      };
      this.editRemarkDialogVisible = true;
    },
    submitRemarkForm() {
      this.$refs["remarkForm"].validate(valid => {
        if (valid) {
          const updatedSurvey = {
            surveyId: this.remarkForm.surveyId,
            title: this.remarkForm.title,
            content: this.remarkForm.content,
            status: this.remarkForm.status,
            remark: this.remarkForm.remark,
          };
          updateSurveys(updatedSurvey).then(() => {
            this.$modal.msgSuccess("修改备注成功");
            this.editRemarkDialogVisible = false;
            this.getList();
          }).catch(error => {
            console.error('修改备注失败:', error);
            this.$modal.msgError('修改备注失败，请重试');
          });
        }
      });
    },
    cancelEditRemark() {
      this.editRemarkDialogVisible = false;
      this.resetForm("remarkForm");
    },
    addQuestion() {
      this.form.questions.push({
        id: `q${this.form.questions.length + 1}`,
        type: '',
        title: '',
        optionsInput: '',
        options: [],
        max: 5,
      });
    },
    removeQuestion(index) {
      this.form.questions.splice(index, 1);
      this.form.questions.forEach((q, i) => {
        q.id = `q${i + 1}`;
      });
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.questions.length === 0) {
            this.$modal.msgError("请至少添加一个问题");
            return;
          }
          for (let i = 0; i < this.form.questions.length; i++) {
            const q = this.form.questions[i];
            if (!q.type) {
              this.$modal.msgError(`第${i + 1}个问题未选择类型`);
              return;
            }
            if (!q.title) {
              this.$modal.msgError(`第${i + 1}个问题未填写标题`);
              return;
            }
            if (q.type !== 'text') {
              q.options = q.optionsInput ? q.optionsInput.split(',').map(opt => opt.trim()).filter(opt => opt) : [];
              if (q.options.length === 0) {
                this.$modal.msgError(`第${i + 1}个问题未填写选项`);
                return;
              }
            }
          }
          const content = {
            title: this.form.title,
            questions: this.form.questions.map(q => ({
              id: q.id,
              type: q.type,
              title: q.title,
              options: q.type !== 'text' ? q.options : undefined,
              max: q.type === 'rating' ? q.max : undefined,
            })),
          };
          const submission = {
            ...this.form,
            content: JSON.stringify(content),
          };
          if (this.form.surveyId != null) {
            updateSurveys(submission).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSurveys(submission).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    getQuestionTypeLabel(type) {
      const types = {
        single_choice: '单选题',
        multiple_choice: '多选题',
        sorting: '排序题',
        rating: '评分题',
        text: '开放题',
      };
      return types[type] || '未知类型';
    },
  },
};
</script>

<style scoped>
.questions-container {
  max-height: 400px;
  overflow-y: auto;
  border: 1px solid #ddd;
  padding: 10px;
  border-radius: 5px;
}

.question-item {
  margin-bottom: 10px;
}

.question-item .el-row {
  display: flex;
  align-items: center;
  flex-wrap: nowrap;
}

.input-number {
  width: 100px;
}

.delete-button {
  width: 100%;
  text-align: center;
}

.dialog-footer {
  text-align: right;
  margin-top: 10px;
}

.question-detail-item {
  margin-bottom: 20px;
}

.question-title {
  font-weight: bold;
  font-size: 16px;
  color: #333;
  margin-bottom: 8px;
}

.question-options,
.question-max {
  margin-left: 20px;
  color: #666;
}
</style>