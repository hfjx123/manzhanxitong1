<template>
  <div class="survey-list">
    <div class="header">
      <h1>调查问卷</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入问卷标题"
          style="width: 200px; margin-right: 10px;"
        ></el-input>
        <el-button type="primary" icon="el-icon-search" @click="filterSurveys">
          搜索
        </el-button>
      </div>
    </div>
    <el-row :gutter="20" class="survey-list">
      <el-col :span="24" v-for="survey in filteredSurveys" :key="survey.surveyId" class="survey-card">
        <div class="card-container">
          <div class="info-container">
            <h2 @click="goToDetail(survey.surveyId)" class="survey-title">{{ survey.title }}</h2>
            <p class="meta">创建时间：{{ formatDate(survey.createTime) }}</p>
            <p class="meta">备注：{{ survey.remark || '无' }}</p>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import axios from '../api/api'; // 引入自定义 axios

export default {
  name: 'SurveyList',
  data() {
    return {
      surveys: [], // 存储所有问卷
      filteredSurveys: [], // 存储过滤后的问卷
      searchQuery: '', // 搜索关键词
    };
  },
  mounted() {
    this.fetchSurveys(); // 页面加载时获取所有数据
  },
  methods: {
    // 获取所有状态为0的问卷
    async fetchSurveys() {
      try {
        const response = await axios.get('/api/surveys/status-zero');
        this.surveys = response.data;
        this.filteredSurveys = [...this.surveys];
      } catch (error) {
        console.error('获取问卷失败:', error);
        this.$message.error('获取问卷失败，请重试');
      }
    },

    // 根据标题过滤问卷
    filterSurveys() {
      if (!this.searchQuery.trim()) {
        this.filteredSurveys = [...this.surveys];
      } else {
        const query = this.searchQuery.trim().toLowerCase();
        this.filteredSurveys = this.surveys.filter((survey) =>
          survey.title.toLowerCase().includes(query)
        );
      }
    },

    // 格式化日期
    formatDate(date) {
      if (!date) return '未知';
      const d = new Date(date);
      const pad = num => String(num).padStart(2, '0');
      return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())} ${pad(d.getHours())}:${pad(d.getMinutes())}:${pad(d.getSeconds())}`;
    },

    // 跳转到详情页
    goToDetail(id) {
      this.$router.push({ path: `/surveys/${id}` });
    },
  },
};
</script>

<style scoped>
.survey-list {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #f3e8ff 0%, #e6f0ff 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
  overflow: visible !important;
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

.header h1 {
  font-size: 2.5rem;
  font-weight: 700;
  color: #fff;
  margin: 0;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.2);
}

.search-container {
  display: flex;
  align-items: center;
  gap: 10px;
}

.search-container .el-input {
  width: 250px;
}

.search-container >>> .el-input__inner {
  border-radius: 20px;
  border: none;
  padding: 10px 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.3s;
}

.search-container >>> .el-input__inner:focus {
  box-shadow: 0 0 8px rgba(128, 90, 213, 0.5);
}

.el-button--primary {
  border-radius: 20px;
  padding: 10px 20px;
  background: #805ad5;
  border: none;
  transition: background 0.3s, transform 0.3s;
}

.el-button--primary:hover {
  background: #9f7aea;
  transform: translateY(-2px);
}

.survey-card {
  margin-bottom: 30px;
}

.card-container {
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 20px;
  transition: transform 0.3s, box-shadow 0.3s;
  border: 2px solid transparent;
  background-clip: padding-box;
}

.card-container:hover {
  transform: scale(1.03);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
  border-image: linear-gradient(90deg, #805ad5, #409eff) 1;
}

.info-container {
  text-align: left;
}

.survey-title {
  font-size: 1.5rem;
  font-weight: 600;
  background: linear-gradient(90deg, #805ad5, #409eff);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin: 0 0 10px;
  cursor: pointer;
  transition: transform 0.2s;
}

.survey-title:hover {
  transform: translateX(5px);
}

.meta {
  font-size: 0.95rem;
  color: #666;
  margin: 8px 0;
  line-height: 1.5;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .survey-list {
    padding: 30px 15px;
  }
  .header {
    padding: 15px;
  }
  .header h1 {
    font-size: 2rem;
  }
}

@media (max-width: 900px) {
  .header {
    flex-direction: column;
    gap: 15px;
    align-items: flex-start;
  }
  .search-container {
    width: 100%;
    flex-direction: column;
    align-items: stretch;
  }
  .search-container .el-input {
    width: 100%;
  }
  .survey-title {
    font-size: 1.3rem;
  }
  .meta {
    font-size: 0.9rem;
  }
}

@media (max-width: 600px) {
  .survey-list {
    padding: 20px 10px;
  }
  .header h1 {
    font-size: 1.8rem;
  }
  .card-container {
    padding: 15px;
  }
  .survey-title {
    font-size: 1.2rem;
  }
  .meta {
    font-size: 0.85rem;
  }
}
</style>