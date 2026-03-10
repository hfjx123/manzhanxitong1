<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="ID" prop="responseId">
        <el-input
          v-model="queryParams.responseId"
          placeholder="请输入ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="问卷名称" prop="surveyTitle">
        <el-input
          v-model="queryParams.surveyTitle"
          placeholder="请输入问卷名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="filteredResponses">
      <el-table-column label="ID" align="center" prop="responseId" />
      <el-table-column label="问卷名称" align="center">
        <template slot-scope="scope">
          {{ surveyMap[scope.row.surveyId] ? surveyMap[scope.row.surveyId].title : '未知问卷' }}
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
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="filteredResponses.length > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="handlePagination"
    />

    <!-- 查看用户回复对话框 -->
    <el-dialog title="查看用户回复" :visible.sync="viewDialogVisible" width="600px" append-to-body>
      <div v-if="surveyContent && userResponse">
        <h3>{{ surveyContent.title }}</h3>
        <div v-for="(question, qIndex) in surveyContent.questions" :key="question.id" class="response-item">
          <p class="question-title">{{ qIndex + 1 }}. {{ question.title }}</p>
          <div v-if="question.type === 'single_choice'" class="response-content">
            {{ userResponse[question.id] || '未回答' }}
          </div>
          <div v-else-if="question.type === 'multiple_choice'" class="response-content">
            {{ userResponse[question.id] && userResponse[question.id].length > 0 ? userResponse[question.id].join(', ') : '未回答' }}
          </div>
          <div v-else-if="question.type === 'sorting'" class="response-content">
            <div v-for="(item, index) in userResponse[question.id]" :key="index" class="sorting-item">
              {{ index + 1 }}. {{ item }}
            </div>
          </div>
          <div v-else-if="question.type === 'rating'" class="response-content">
            <div v-for="(option, index) in question.options" :key="index" class="rating-item">
              {{ option }}: {{ userResponse[question.id] ? userResponse[question.id][option] || '未评分' : '未评分' }} 分
            </div>
          </div>
          <div v-else-if="question.type === 'text'" class="response-content">
            {{ userResponse[question.id] || '未回答' }}
          </div>
        </div>
      </div>
      <div v-else>
        <p>加载中或数据不可用...</p>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="viewDialogVisible = false">关闭</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { listResponses } from "@/api/Anime/responses";
import { listSurveys } from "@/api/Anime/surveys";

export default {
  name: "Responses",
  data() {
    return {
      loading: true,
      showSearch: true,
      total: 0,
      allResponses: [], // 存储所有用户回复数据
      filteredResponses: [], // 筛选后的用户回复数据（带分页）
      viewDialogVisible: false,
      surveyContent: null,
      userResponse: null,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        responseId: null,
        surveyTitle: null,
      },
      surveyMap: {},
      titleToIdMap: {},
    };
  },
  created() {
    this.fetchAllSurveys();
    this.getList();
  },
  methods: {
    async fetchAllSurveys() {
      try {
        const surveyParams = {
          pageNum: 1,
          pageSize: 1000,
        };
        const surveyResponse = await listSurveys(surveyParams);
        let allSurveys = surveyResponse.rows;

        console.log('All surveys:', allSurveys);

        if (surveyResponse.total > surveyParams.pageSize) {
          const totalPages = Math.ceil(surveyResponse.total / surveyParams.pageSize);
          for (let pageNum = 2; pageNum <= totalPages; pageNum++) {
            const additionalParams = {
              pageNum: pageNum,
              pageSize: surveyParams.pageSize,
            };
            const additionalResponse = await listSurveys(additionalParams);
            allSurveys.push(...additionalResponse.rows);
            console.log(`Page ${pageNum} surveys:`, additionalResponse.rows);
          }
        }

        this.surveyMap = allSurveys.reduce((map, survey) => {
          const surveyId = String(survey.surveyId).trim();
          const content = JSON.parse(survey.content || '{"title": "", "questions": []}');
          const title = content.title || survey.title || '未知问卷';
          map[surveyId] = {
            title: title,
            content: content,
          };
          return map;
        }, {});

        this.titleToIdMap = allSurveys.reduce((map, survey) => {
          const surveyId = String(survey.surveyId).trim();
          const content = JSON.parse(survey.content || '{"title": "", "questions": []}');
          const title = content.title || survey.title || '未知问卷';
          map[title] = surveyId;
          return map;
        }, {});

        console.log('Survey map:', this.surveyMap);
        console.log('Title to ID map:', this.titleToIdMap);
      } catch (error) {
        console.error('获取所有问卷数据失败:', error);
        this.$modal.msgError('获取问卷数据失败，请刷新重试');
      }
    },
    async getList() {
      this.loading = true;
      try {
        const response = await listResponses({ pageNum: 1, pageSize: 1000 });
        this.allResponses = response.rows;
        this.filteredResponses = this.applyPagination(this.allResponses);
        this.total = this.allResponses.length;
      } catch (error) {
        console.error('获取用户回复数据失败:', error);
        this.$modal.msgError('获取用户回复数据失败，请刷新重试');
      } finally {
        this.loading = false;
      }
    },
    handleQuery() {
      this.queryParams.pageNum = 1;

      let filtered = [...this.allResponses];

      // 筛选 responseId
      if (this.queryParams.responseId) {
        filtered = filtered.filter(response =>
          String(response.responseId).includes(this.queryParams.responseId)
        );
      }

      // 模糊搜索问卷名称
      if (this.queryParams.surveyTitle) {
        const searchTerm = this.queryParams.surveyTitle.toLowerCase();
        filtered = filtered.filter(response => {
          const surveyId = String(response.surveyId).trim();
          const surveyTitle = this.surveyMap[surveyId]?.title?.toLowerCase() || '';
          return surveyTitle.includes(searchTerm);
        });
      }

      this.total = filtered.length;
      this.filteredResponses = this.applyPagination(filtered);
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.queryParams.pageNum = 1;
      this.filteredResponses = this.applyPagination(this.allResponses);
      this.total = this.allResponses.length;
    },
    applyPagination(data) {
      const start = (this.queryParams.pageNum - 1) * this.queryParams.pageSize;
      const end = start + this.queryParams.pageSize;
      return data.slice(start, end);
    },
    handlePagination() {
      this.handleQuery(); // 分页变化时重新应用筛选和分页
    },
    async handleView(row) {
      try {
        const surveyId = String(row.surveyId).trim();
        console.log('Viewing surveyId:', surveyId);

        let surveyData = this.surveyMap[surveyId];
        if (!surveyData) {
          console.log('Survey not found in surveyMap, fetching from API...');
          const surveyParams = {
            pageNum: 1,
            pageSize: 1,
            surveyId: surveyId,
          };
          const surveyResponse = await listSurveys(surveyParams);
          const surveys = surveyResponse.rows;

          if (surveys.length === 0) {
            throw new Error('问卷不存在');
          }

          surveyData = surveys[0];
          const content = JSON.parse(surveyData.content || '{"title": "", "questions": []}');
          surveyData = {
            title: content.title || surveyData.title,
            content: content,
          };
          this.surveyMap[surveyId] = surveyData;
        }

        this.surveyContent = surveyData.content;
        this.userResponse = JSON.parse(row.content || '{}');
        this.viewDialogVisible = true;
      } catch (error) {
        console.error('获取问卷内容失败:', error);
        this.$modal.msgError('获取问卷内容失败，请重试');
      }
    },
  },
};
</script>

<style scoped>
.response-item {
  margin-bottom: 20px;
}

.question-title {
  font-weight: bold;
  font-size: 16px;
  color: #333;
  margin-bottom: 8px;
}

.response-content {
  margin-left: 20px;
  color: #666;
}

.sorting-item {
  margin-bottom: 5px;
}

.rating-item {
  margin-bottom: 5px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
}
</style>